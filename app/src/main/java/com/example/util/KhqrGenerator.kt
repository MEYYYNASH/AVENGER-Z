package com.example.util

import android.content.ContentValues
import android.content.Context
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.os.Build
import android.os.Environment
import android.provider.MediaStore
import com.example.model.CurrencyCode
import com.example.model.MoneyFormatter
import java.io.File
import java.io.FileOutputStream
import java.util.Locale
import kotlin.math.abs
import kotlin.math.floor

object KhqrGenerator {

    private fun tlv(id: String, value: String): String {
        val len = value.length.toString().padStart(2, '0')
        return "$id$len$value"
    }

    fun crc16Ccitt(payload: String): String {
        var crc = 0xFFFF
        for (ch in payload) {
            crc = crc xor (ch.code shl 8)
            for (bit in 0 until 8) {
                crc = if ((crc and 0x8000) != 0) {
                    ((crc shl 1) xor 0x1021) and 0xFFFF
                } else {
                    (crc shl 1) and 0xFFFF
                }
            }
        }
        return crc.toString(16).uppercase(Locale.US).padStart(4, '0')
    }

    fun buildKhqrPayload(amountUsd: Double, currency: CurrencyCode, billNumber: String): String {
        val numericCurr = if (currency == CurrencyCode.KHR) "116" else "840"
        val amtStr = if (currency == CurrencyCode.KHR) {
            MoneyFormatter.khrIntegerString(amountUsd)
        } else {
            String.format(Locale.US, "%.2f", amountUsd)
        }

        val body = tlv("00", "01") +
            tlv("01", "12") +
            tlv("29", tlv("00", "avenger_shop@bkrt")) +
            tlv("52", "5651") +
            tlv("53", numericCurr) +
            tlv("54", amtStr) +
            tlv("58", "KH") +
            tlv("59", "AVENGER SHOP") +
            tlv("60", "Phnom Penh") +
            tlv("62", tlv("01", billNumber.take(25))) +
            "6304"

        return body + crc16Ccitt(body)
    }

    fun saveQrPngToGallery(context: Context, payload: String, billNo: String): Boolean {
        return try {
            val matrix = QrEncoder.encode(payload)
            val count = matrix.size
            val margin = 4
            val cellSize = 14
            val px = (count + margin * 2) * cellSize
            val bitmap = Bitmap.createBitmap(px, px, Bitmap.Config.ARGB_8888)
            val canvas = Canvas(bitmap)
            canvas.drawColor(Color.WHITE)
            val paint = Paint().apply {
                color = Color.parseColor("#111111")
                style = Paint.Style.FILL
            }
            for (r in 0 until count) {
                for (c in 0 until count) {
                    if (matrix[r][c]) {
                        val left = ((c + margin) * cellSize).toFloat()
                        val top = ((r + margin) * cellSize).toFloat()
                        canvas.drawRect(left, top, left + cellSize, top + cellSize, paint)
                    }
                }
            }

            val fileName = "AVENGER-KHQR-${billNo.ifBlank { "ORDER" }}.png"
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                val values = ContentValues().apply {
                    put(MediaStore.Images.Media.DISPLAY_NAME, fileName)
                    put(MediaStore.Images.Media.MIME_TYPE, "image/png")
                    put(MediaStore.Images.Media.RELATIVE_PATH, "${Environment.DIRECTORY_PICTURES}/AVENGER_SHOP")
                    put(MediaStore.Images.Media.IS_PENDING, 1)
                }
                val resolver = context.contentResolver
                val uri = resolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, values) ?: return false
                resolver.openOutputStream(uri)?.use { out ->
                    bitmap.compress(Bitmap.CompressFormat.PNG, 100, out)
                } ?: return false
                values.clear()
                values.put(MediaStore.Images.Media.IS_PENDING, 0)
                resolver.update(uri, values, null, null)
                true
            } else {
                val dir = File(context.getExternalFilesDir(Environment.DIRECTORY_PICTURES), "AVENGER_SHOP")
                if (!dir.exists()) dir.mkdirs()
                val file = File(dir, fileName)
                FileOutputStream(file).use { out ->
                    bitmap.compress(Bitmap.CompressFormat.PNG, 100, out)
                }
                true
            }
        } catch (_: Exception) {
            false
        }
    }
}

/**
 * Pure Kotlin QR Code generator (ISO/IEC 18004, Byte Mode UTF-8, ECC Level M, Versions 1..15)
 * Ported directly from Kazuhiko Arase's QR algorithm used in the storefront.
 */
object QrEncoder {

    private const val ECC_M = 0 // Table value for M (L=1, M=0, Q=3, H=2)

    private val EXP_TABLE = IntArray(256).also { exp ->
        for (i in 0 until 8) exp[i] = 1 shl i
        for (i in 8 until 256) {
            exp[i] = exp[i - 4] xor exp[i - 5] xor exp[i - 6] xor exp[i - 8]
        }
    }

    private val LOG_TABLE = IntArray(256).also { log ->
        for (i in 0 until 255) log[EXP_TABLE[i]] = i
    }

    // [count, totalCount, dataCount, ...] for ECC Level M, Versions 1..15
    private val RS_BLOCKS_M = arrayOf(
        intArrayOf(1, 26, 16),
        intArrayOf(1, 44, 28),
        intArrayOf(1, 70, 44),
        intArrayOf(2, 50, 32),
        intArrayOf(2, 67, 43),
        intArrayOf(4, 43, 27),
        intArrayOf(4, 49, 31),
        intArrayOf(2, 60, 38, 2, 61, 39),
        intArrayOf(3, 58, 36, 2, 59, 37),
        intArrayOf(4, 69, 43, 1, 70, 44),
        intArrayOf(1, 80, 50, 4, 81, 51),
        intArrayOf(6, 58, 36, 2, 59, 37),
        intArrayOf(8, 59, 37, 1, 60, 38),
        intArrayOf(4, 64, 40, 5, 65, 41),
        intArrayOf(5, 65, 41, 5, 66, 42)
    )

    private val ALIGNMENT_POSITIONS = arrayOf(
        intArrayOf(),
        intArrayOf(6, 18),
        intArrayOf(6, 22),
        intArrayOf(6, 26),
        intArrayOf(6, 30),
        intArrayOf(6, 34),
        intArrayOf(6, 22, 38),
        intArrayOf(6, 24, 42),
        intArrayOf(6, 26, 46),
        intArrayOf(6, 28, 50),
        intArrayOf(6, 30, 54),
        intArrayOf(6, 32, 58),
        intArrayOf(6, 34, 62),
        intArrayOf(6, 26, 46, 66),
        intArrayOf(6, 26, 48, 70)
    )

    fun encode(text: String): Array<BooleanArray> {
        val bytes = text.toByteArray(Charsets.UTF_8)
        var typeNumber = 1
        while (typeNumber <= RS_BLOCKS_M.size) {
            val rs = getRsBlocks(typeNumber)
            val totalDataBytes = rs.sumOf { it.second }
            val lenBits = if (typeNumber < 10) 8 else 16
            val neededBits = 4 + lenBits + bytes.size * 8
            if (neededBits <= totalDataBytes * 8) break
            typeNumber++
        }
        if (typeNumber > RS_BLOCKS_M.size) typeNumber = RS_BLOCKS_M.size

        val data = createData(typeNumber, bytes)
        var bestPattern = 0
        var minLost = Int.MAX_VALUE
        for (pattern in 0 until 8) {
            val testGrid = buildMatrix(typeNumber, data, pattern, testOnly = true)
            val lost = calcLostPoint(testGrid)
            if (lost < minLost) {
                minLost = lost
                bestPattern = pattern
            }
        }
        val finalGrid = buildMatrix(typeNumber, data, bestPattern, testOnly = false)
        return Array(finalGrid.size) { r ->
            BooleanArray(finalGrid.size) { c -> finalGrid[r][c] == true }
        }
    }

    private fun getRsBlocks(typeNumber: Int): List<Pair<Int, Int>> {
        val spec = RS_BLOCKS_M[typeNumber - 1]
        val out = mutableListOf<Pair<Int, Int>>()
        var i = 0
        while (i < spec.size) {
            val count = spec[i]
            val total = spec[i + 1]
            val data = spec[i + 2]
            repeat(count) { out.add(total to data) }
            i += 3
        }
        return out
    }

    private class BitBuf {
        private val bytes = mutableListOf<Int>()
        var bitLength = 0
            private set

        fun put(num: Int, length: Int) {
            for (i in 0 until length) {
                putBit(((num ushr (length - i - 1)) and 1) == 1)
            }
        }

        fun putBit(bit: Boolean) {
            val idx = bitLength / 8
            if (bytes.size <= idx) bytes.add(0)
            if (bit) bytes[idx] = bytes[idx] or (0x80 ushr (bitLength % 8))
            bitLength++
        }

        fun toIntArray(): IntArray = bytes.toIntArray()
    }

    private fun createData(typeNumber: Int, inputBytes: ByteArray): IntArray {
        val rsBlocks = getRsBlocks(typeNumber)
        val totalDataCount = rsBlocks.sumOf { it.second }
        val buf = BitBuf()
        buf.put(4, 4) // 8-bit byte mode
        buf.put(inputBytes.size, if (typeNumber < 10) 8 else 16)
        for (b in inputBytes) buf.put(b.toInt() and 0xFF, 8)
        if (buf.bitLength + 4 <= totalDataCount * 8) buf.put(0, 4)
        while (buf.bitLength % 8 != 0) buf.putBit(false)
        while (buf.bitLength < totalDataCount * 8) {
            buf.put(0xEC, 8)
            if (buf.bitLength >= totalDataCount * 8) break
            buf.put(0x11, 8)
        }
        return createBytes(buf.toIntArray(), rsBlocks)
    }

    private fun createBytes(raw: IntArray, rsBlocks: List<Pair<Int, Int>>): IntArray {
        var offset = 0
        var maxDc = 0
        var maxEc = 0
        val dcData = Array(rsBlocks.size) { IntArray(0) }
        val ecData = Array(rsBlocks.size) { IntArray(0) }

        for (r in rsBlocks.indices) {
            val dcCount = rsBlocks[r].second
            val ecCount = rsBlocks[r].first - dcCount
            maxDc = maxOf(maxDc, dcCount)
            maxEc = maxOf(maxEc, ecCount)

            val dc = IntArray(dcCount) { i -> 0xFF and raw[i + offset] }
            dcData[r] = dc
            offset += dcCount

            val rsPoly = errorCorrectPoly(ecCount)
            val rawPoly = polyNorm(dc, rsPoly.size - 1)
            val modPoly = polyMod(rawPoly, rsPoly)
            val ec = IntArray(rsPoly.size - 1)
            for (i in ec.indices) {
                val modIdx = i + modPoly.size - ec.size
                ec[i] = if (modIdx >= 0) modPoly[modIdx] else 0
            }
            ecData[r] = ec
        }

        val totalCodeCount = rsBlocks.sumOf { it.first }
        val out = IntArray(totalCodeCount)
        var idx = 0
        for (i in 0 until maxDc) {
            for (r in rsBlocks.indices) {
                if (i < dcData[r].size) out[idx++] = dcData[r][i]
            }
        }
        for (i in 0 until maxEc) {
            for (r in rsBlocks.indices) {
                if (i < ecData[r].size) out[idx++] = ecData[r][i]
            }
        }
        return out
    }

    private fun gexp(n: Int): Int {
        var x = n
        while (x < 0) x += 255
        while (x >= 256) x -= 255
        return EXP_TABLE[x]
    }

    private fun glog(n: Int): Int = LOG_TABLE[n]

    private fun polyNorm(num: IntArray, shift: Int): IntArray {
        var off = 0
        while (off < num.size && num[off] == 0) off++
        val out = IntArray(num.size - off + shift)
        for (i in 0 until num.size - off) out[i] = num[i + off]
        return out
    }

    private fun polyMult(a: IntArray, b: IntArray): IntArray {
        val out = IntArray(a.size + b.size - 1)
        for (i in a.indices) {
            for (j in b.indices) {
                if (a[i] != 0 && b[j] != 0) {
                    out[i + j] = out[i + j] xor gexp(glog(a[i]) + glog(b[j]))
                }
            }
        }
        return polyNorm(out, 0)
    }

    private fun polyMod(a: IntArray, b: IntArray): IntArray {
        if (a.size - b.size < 0) return a
        val ratio = glog(a[0]) - glog(b[0])
        val num = a.copyOf()
        for (i in b.indices) {
            num[i] = num[i] xor gexp(glog(b[i]) + ratio)
        }
        return polyMod(polyNorm(num, 0), b)
    }

    private fun errorCorrectPoly(ecLen: Int): IntArray {
        var a = intArrayOf(1)
        for (i in 0 until ecLen) {
            a = polyMult(a, intArrayOf(1, gexp(i)))
        }
        return a
    }

    private fun bchDigit(data: Int): Int {
        var d = data
        var digit = 0
        while (d != 0) {
            digit++
            d = d ushr 1
        }
        return digit
    }

    private fun bchTypeInfo(data: Int): Int {
        val g15 = (1 shl 10) or (1 shl 8) or (1 shl 5) or (1 shl 4) or (1 shl 2) or (1 shl 1) or 1
        val g15Mask = (1 shl 14) or (1 shl 12) or (1 shl 10) or (1 shl 4) or (1 shl 1)
        var d = data shl 10
        while (bchDigit(d) - bchDigit(g15) >= 0) {
            d = d xor (g15 shl (bchDigit(d) - bchDigit(g15)))
        }
        return ((data shl 10) or d) xor g15Mask
    }

    private fun bchTypeNumber(data: Int): Int {
        val g18 = (1 shl 12) or (1 shl 11) or (1 shl 10) or (1 shl 9) or (1 shl 8) or (1 shl 5) or (1 shl 2) or 1
        var d = data shl 12
        while (bchDigit(d) - bchDigit(g18) >= 0) {
            d = d xor (g18 shl (bchDigit(d) - bchDigit(g18)))
        }
        return (data shl 12) or d
    }

    private fun buildMatrix(
        typeNumber: Int,
        data: IntArray,
        maskPattern: Int,
        testOnly: Boolean
    ): Array<Array<Boolean?>> {
        val moduleCount = typeNumber * 4 + 17
        val modules = Array(moduleCount) { arrayOfNulls<Boolean>(moduleCount) }

        fun setupProbe(row: Int, col: Int) {
            for (r in -1..7) {
                if (row + r < 0 || row + r >= moduleCount) continue
                for (c in -1..7) {
                    if (col + c < 0 || col + c >= moduleCount) continue
                    modules[row + r][col + c] =
                        (r in 0..6 && (c == 0 || c == 6)) ||
                            (c in 0..6 && (r == 0 || r == 6)) ||
                            (r in 2..4 && c in 2..4)
                }
            }
        }

        setupProbe(0, 0)
        setupProbe(moduleCount - 7, 0)
        setupProbe(0, moduleCount - 7)

        val pos = ALIGNMENT_POSITIONS[typeNumber - 1]
        for (row in pos) {
            for (col in pos) {
                if (modules[row][col] != null) continue
                for (r in -2..2) {
                    for (c in -2..2) {
                        modules[row + r][col + c] = (r == -2 || r == 2 || c == -2 || c == 2 || (r == 0 && c == 0))
                    }
                }
            }
        }

        for (r in 8 until moduleCount - 8) {
            if (modules[r][6] == null) modules[r][6] = (r % 2 == 0)
        }
        for (c in 8 until moduleCount - 8) {
            if (modules[6][c] == null) modules[6][c] = (c % 2 == 0)
        }

        val infoBits = bchTypeInfo((ECC_M shl 3) or maskPattern)
        for (i in 0 until 15) {
            val mod = !testOnly && (((infoBits shr i) and 1) == 1)
            when {
                i < 6 -> modules[i][8] = mod
                i < 8 -> modules[i + 1][8] = mod
                else -> modules[moduleCount - 15 + i][8] = mod
            }
            when {
                i < 8 -> modules[8][moduleCount - i - 1] = mod
                i < 9 -> modules[8][15 - i] = mod
                else -> modules[8][15 - i - 1] = mod
            }
        }
        modules[moduleCount - 8][8] = !testOnly

        if (typeNumber >= 7) {
            val typeBits = bchTypeNumber(typeNumber)
            for (i in 0 until 18) {
                val mod = !testOnly && (((typeBits shr i) and 1) == 1)
                modules[i / 3][i % 3 + moduleCount - 11] = mod
                modules[i % 3 + moduleCount - 11][i / 3] = mod
            }
        }

        var inc = -1
        var row = moduleCount - 1
        var bitIndex = 7
        var byteIndex = 0
        var col = moduleCount - 1
        while (col > 0) {
            if (col == 6) col--
            while (true) {
                for (c in 0 until 2) {
                    if (modules[row][col - c] == null) {
                        var dark = false
                        if (byteIndex < data.size) {
                            dark = ((data[byteIndex] ushr bitIndex) and 1) == 1
                        }
                        if (maskApplies(maskPattern, row, col - c)) dark = !dark
                        modules[row][col - c] = dark
                        bitIndex--
                        if (bitIndex == -1) {
                            byteIndex++
                            bitIndex = 7
                        }
                    }
                }
                row += inc
                if (row < 0 || row >= moduleCount) {
                    row -= inc
                    inc = -inc
                    break
                }
            }
            col -= 2
        }

        return modules
    }

    private fun maskApplies(pattern: Int, i: Int, j: Int): Boolean = when (pattern) {
        0 -> (i + j) % 2 == 0
        1 -> i % 2 == 0
        2 -> j % 3 == 0
        3 -> (i + j) % 3 == 0
        4 -> (floor(i / 2.0).toInt() + floor(j / 3.0).toInt()) % 2 == 0
        5 -> (i * j) % 2 + (i * j) % 3 == 0
        6 -> ((i * j) % 2 + (i * j) % 3) % 2 == 0
        else -> ((i * j) % 3 + (i + j) % 2) % 2 == 0
    }

    private fun calcLostPoint(modules: Array<Array<Boolean?>>): Int {
        val count = modules.size
        var lost = 0
        fun isDark(r: Int, c: Int) = modules[r][c] == true

        for (r in 0 until count) {
            for (c in 0 until count) {
                var same = 0
                val dark = isDark(r, c)
                for (dr in -1..1) {
                    if (r + dr !in 0 until count) continue
                    for (dc in -1..1) {
                        if (c + dc !in 0 until count || (dr == 0 && dc == 0)) continue
                        if (dark == isDark(r + dr, c + dc)) same++
                    }
                }
                if (same > 5) lost += 3 + same - 5
            }
        }
        for (r in 0 until count - 1) {
            for (c in 0 until count - 1) {
                var sum = 0
                if (isDark(r, c)) sum++
                if (isDark(r + 1, c)) sum++
                if (isDark(r, c + 1)) sum++
                if (isDark(r + 1, c + 1)) sum++
                if (sum == 0 || sum == 4) lost += 3
            }
        }
        for (r in 0 until count) {
            for (c in 0 until count - 6) {
                if (isDark(r, c) && !isDark(r, c + 1) && isDark(r, c + 2) &&
                    isDark(r, c + 3) && isDark(r, c + 4) && !isDark(r, c + 5) && isDark(r, c + 6)
                ) lost += 40
            }
        }
        for (c in 0 until count) {
            for (r in 0 until count - 6) {
                if (isDark(r, c) && !isDark(r + 1, c) && isDark(r + 2, c) &&
                    isDark(r + 3, c) && isDark(r + 4, c) && !isDark(r + 5, c) && isDark(r + 6, c)
                ) lost += 40
            }
        }
        var darkCount = 0
        for (r in 0 until count) {
            for (c in 0 until count) if (isDark(r, c)) darkCount++
        }
        val ratio = abs(100.0 * darkCount / count / count - 50.0) / 5.0
        lost += (ratio * 10).toInt()
        return lost
    }
}
