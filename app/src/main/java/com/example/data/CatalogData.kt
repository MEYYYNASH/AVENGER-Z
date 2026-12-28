package com.example.data

import com.example.R
import com.example.model.Product
import com.example.model.ProductCategory
import com.example.model.ProductColor
import com.example.model.PromoCode

object CatalogData {

    val promoCodes: Map<String, PromoCode> = mapOf(
        "AVENGER10" to PromoCode(
            code = "AVENGER10",
            percent = 10,
            labelEn = "AVENGER10 · 10% Off",
            labelKm = "AVENGER10 · បញ្ចុះតម្លៃ 10%"
        ),
        "BENZY10" to PromoCode(
            code = "BENZY10",
            percent = 10,
            labelEn = "BENZY10 · 10% Off",
            labelKm = "BENZY10 · បញ្ចុះតម្លៃ 10%"
        ),
        "KROMA10" to PromoCode(
            code = "KROMA10",
            percent = 10,
            labelEn = "KROMA10 · 10% Off",
            labelKm = "KROMA10 · បញ្ចុះតម្លៃ 10%"
        ),
        "KHQR5" to PromoCode(
            code = "KHQR5",
            percent = 5,
            labelEn = "KHQR5 · 5% Instant Perk",
            labelKm = "KHQR5 · បញ្ចុះតម្លៃ 5% KHQR"
        )
    )

    val cambodiaCities = listOf(
        "Phnom Penh",
        "Siem Reap",
        "Sihanoukville",
        "Battambang",
        "Kampot",
        "Kampong Cham"
    )

    val products: List<Product> = listOf(
        Product(
            id = "avenger-pullover-hoodie",
            sku = "AVG-HD-001",
            name = "Avenger Pullover Hoodie",
            nameKm = "អាវរងាមួក AVENGER ពណ៌ខ្មៅ",
            category = ProductCategory.HOODIES,
            priceUsd = 20.0,
            compareAtUsd = 26.0,
            badge = "Bestseller",
            badgeKm = "លក់ដាច់បំផុត",
            gsm = "480 GSM",
            fit = "Boxy Dropped Shoulder",
            fitKm = "រាងទូលាយស្មាទម្លាក់",
            imageRes = R.drawable.img_avenger_hoodie_black,
            description = "Heavyweight obsidian black pullover hoodie finished with crisp white Avenger chest crest, double-layer hood, matte tonal drawcords, and deep kangaroo pocket.",
            descriptionKm = "អាវរងាមួកពណ៌ខ្មៅក្រណាត់កប្បាសក្រាស់ 480 GSM មានស្លាកសញ្ញា AVENGER ពណ៌សលើទ្រូង មួកពីរជាន់ និងហោប៉ៅមុខធំរឹងមាំ។",
            details = listOf(
                "480 GSM combed cotton French terry",
                "Crisp white Avenger chest emblem",
                "Double-layer structured hood & matte drawcords",
                "Heavy 2x2 ribbed cuffs and waist hem"
            ),
            colors = listOf(
                ProductColor("Obsidian Black", 0xFF141416)
            ),
            rating = 5.0,
            reviews = 164
        ),
        Product(
            id = "avenger-black-classic-tee",
            sku = "AVG-SH-001",
            name = "Avenger Classic Black Tee",
            nameKm = "អាវយឺតដៃខ្លី AVENGER ពណ៌ខ្មៅ",
            category = ProductCategory.SHIRTS,
            priceUsd = 5.0,
            compareAtUsd = 8.0,
            badge = "Essential",
            badgeKm = "ម៉ូដសំខាន់",
            gsm = "280 GSM",
            fit = "Tailored Crewneck",
            fitKm = "រាងស្អាតសមល្មម",
            imageRes = R.drawable.img_avenger_tee_black,
            description = "Signature obsidian short-sleeve crewneck t-shirt crafted from dense 280gsm combed cotton with a sharp white Avenger emblem at the left chest.",
            descriptionKm = "អាវយឺតដៃខ្លីពណ៌ខ្មៅក្រណាត់កប្បាសក្រាស់ 280 GSM មានស្លាកសញ្ញា AVENGER ពណ៌សលើទ្រូងឆ្វេង ស្រួលពាក់រាល់ថ្ងៃ។",
            details = listOf(
                "280 GSM ring-spun combed cotton",
                "Sharp white Avenger chest print",
                "High-tension anti-curl ribbed collar",
                "Pre-shrunk reactive black dye"
            ),
            colors = listOf(
                ProductColor("Obsidian Black", 0xFF141416),
                ProductColor("Pure White", 0xFFF6F6F4)
            ),
            rating = 4.9,
            reviews = 142
        ),
        Product(
            id = "avenger-white-classic-tee",
            sku = "AVG-SH-002",
            name = "Avenger Classic White Tee",
            nameKm = "អាវយឺតដៃខ្លី AVENGER ពណ៌ស",
            category = ProductCategory.SHIRTS,
            priceUsd = 5.0,
            compareAtUsd = 8.0,
            badge = "Essential",
            badgeKm = "ម៉ូដសំខាន់",
            gsm = "280 GSM",
            fit = "Tailored Crewneck",
            fitKm = "រាងស្អាតសមល្មម",
            imageRes = R.drawable.img_avenger_tee_white,
            description = "Opaque pure white 280gsm everyday crewneck tee accented with a bold jet-black Avenger emblem on the chest for clean monochrome styling.",
            descriptionKm = "អាវយឺតដៃខ្លីពណ៌សក្រណាត់ក្រាស់ 280 GSM មិនស្ដើង មានស្លាកសញ្ញា AVENGER ពណ៌ខ្មៅលើទ្រូង។",
            details = listOf(
                "280 GSM opaque dense-knit cotton",
                "Crisp jet-black Avenger chest emblem",
                "Zero show-through heavyweight weave",
                "Soft breathable all-day drape"
            ),
            colors = listOf(
                ProductColor("Pure White", 0xFFF6F6F4),
                ProductColor("Obsidian Black", 0xFF141416)
            ),
            rating = 5.0,
            reviews = 128
        ),
        Product(
            id = "avenger-oversized-black-tee",
            sku = "AVG-SH-003",
            name = "Avenger Oversized Boxy Tee",
            nameKm = "អាវយឺតរលុងធំ AVENGER ពណ៌ខ្មៅ",
            category = ProductCategory.SHIRTS,
            priceUsd = 8.0,
            badge = "Bestseller",
            badgeKm = "លក់ដាច់បំផុត",
            gsm = "310 GSM",
            fit = "Oversized Drop Shoulder",
            fitKm = "រាងធំស្មាទម្លាក់",
            imageRes = R.drawable.img_avenger_oversized_black,
            description = "Architectural 310gsm drop-shoulder oversized tee in jet black featuring wide half-length sleeves and our iconic white Avenger chest emblem.",
            descriptionKm = "អាវយឺតរាងធំស្មាទម្លាក់ពណ៌ខ្មៅ ក្រណាត់ក្រាស់ពិសេស 310 GSM រក្សារាងប្រអប់ស្អាត និងស្លាកសញ្ញា AVENGER ពណ៌ស។",
            details = listOf(
                "310 GSM ultra-heavyweight jersey",
                "Dropped shoulder & wide boxy sleeves",
                "Thick 2.8cm structured ribbed collar",
                "Signature white Avenger left-chest emblem"
            ),
            colors = listOf(
                ProductColor("Jet Black", 0xFF121214)
            ),
            rating = 5.0,
            reviews = 189
        ),
        Product(
            id = "avenger-longsleeve-black-tee",
            sku = "AVG-SH-004",
            name = "Avenger Long-Sleeve Black Tee",
            nameKm = "អាវយឺតដៃវែង AVENGER ពណ៌ខ្មៅ",
            category = ProductCategory.SHIRTS,
            priceUsd = 10.0,
            badge = "New",
            badgeKm = "ថ្មី",
            gsm = "290 GSM",
            fit = "Relaxed Long-Sleeve",
            fitKm = "ដៃវែងរាងទូលាយ",
            imageRes = R.drawable.img_avenger_longsleeve_black,
            description = "Heavyweight carbon-black long-sleeve crewneck with structured ribbed wrist cuffs and crisp white Avenger chest crest—built for crisp evenings.",
            descriptionKm = "អាវយឺតដៃវែងពណ៌ខ្មៅក្រណាត់កប្បាសក្រាស់ 290 GSM កដៃយឺតរឹងមាំ មានស្លាកសញ្ញា AVENGER ពណ៌ស។",
            details = listOf(
                "290 GSM heavy combed cotton jersey",
                "Snug 2x2 ribbed wrist cuffs",
                "Clean white Avenger chest emblem",
                "Enzyme washed for zero shrinkage"
            ),
            colors = listOf(
                ProductColor("Carbon Black", 0xFF171719),
                ProductColor("Pure White", 0xFFF6F6F4)
            ),
            rating = 4.9,
            reviews = 96
        ),
        Product(
            id = "avenger-longsleeve-white-tee",
            sku = "AVG-SH-005",
            name = "Avenger Long-Sleeve White Tee",
            nameKm = "អាវយឺតដៃវែង AVENGER ពណ៌ស",
            category = ProductCategory.SHIRTS,
            priceUsd = 10.0,
            badge = "New",
            badgeKm = "ថ្មី",
            gsm = "290 GSM",
            fit = "Relaxed Long-Sleeve",
            fitKm = "ដៃវែងរាងទូលាយ",
            imageRes = R.drawable.img_avenger_longsleeve_white,
            description = "Crisp optic-white long-sleeve cotton tee finished with contrasting black Avenger chest insignia and structured ribbed cuffs.",
            descriptionKm = "អាវយឺតដៃវែងពណ៌សក្រណាត់ក្រាស់ 290 GSM មិនស្ដើង កដៃយឺតស្អាត និងមានស្លាកសញ្ញា AVENGER ពណ៌ខ្មៅ។",
            details = listOf(
                "290 GSM opaque combed cotton",
                "High-contrast black Avenger emblem",
                "Reinforced ribbed collar & cuffs",
                "Clean single-needle straight hem"
            ),
            colors = listOf(
                ProductColor("Pure White", 0xFFF6F6F4),
                ProductColor("Carbon Black", 0xFF171719)
            ),
            rating = 4.9,
            reviews = 84
        ),
        Product(
            id = "avenger-black-polo",
            sku = "AVG-SH-006",
            name = "Avenger Piqué Polo Shirt",
            nameKm = "អាវកបើក AVENGER ពណ៌ខ្មៅ",
            category = ProductCategory.SHIRTS,
            priceUsd = 12.0,
            badge = "Signature",
            badgeKm = "ម៉ូដពិសេស",
            gsm = "260 GSM",
            fit = "Tailored Polo Fit",
            fitKm = "រាងស្អាតទាន់សម័យ",
            imageRes = R.drawable.img_avenger_polo_black,
            description = "Refined matte-black cotton piqué polo featuring a two-button tonal placket, structured flat-knit collar, and crisp white Avenger crest.",
            descriptionKm = "អាវកបើកពណ៌ខ្មៅសាច់ក្រណាត់ Piqué 260 GSM កអាវរឹងមាំ ឡេវ 2 គ្រាប់ និងស្លាកសញ្ញា AVENGER ពណ៌សយ៉ាងប្រណិត។",
            details = listOf(
                "260 GSM breathable cotton piqué",
                "Two-button matte tonal placket",
                "Structured collar & ribbed sleeve bands",
                "Crisp white Avenger left-chest emblem"
            ),
            colors = listOf(
                ProductColor("Matte Black", 0xFF161618)
            ),
            rating = 4.9,
            reviews = 113
        ),
        Product(
            id = "avenger-black-buttonup",
            sku = "AVG-SH-007",
            name = "Avenger Tailored Button-Up Black",
            nameKm = "អាវសាច់ក្រណាត់ដៃវែង AVENGER ពណ៌ខ្មៅ",
            category = ProductCategory.SHIRTS,
            priceUsd = 15.0,
            badge = "Atelier",
            badgeKm = "កាត់ដេរពិសេស",
            gsm = "195 GSM",
            fit = "Tailored Dress Fit",
            fitKm = "រាងសមល្មមប្រណិត",
            imageRes = R.drawable.img_avenger_buttonup_black,
            description = "Sharp onyx-black long-sleeve cotton Oxford button-up with tonal matte buttons, structured spread collar, and bold white Avenger emblem.",
            descriptionKm = "អាវដៃវែងឡេវសាច់ក្រណាត់ Oxford ពណ៌ខ្មៅ 195 GSM កាត់ដេរប្រណិត កអាវស្អាត ស័ក្ដិសមសម្រាប់ការងារ និងកម្មវិធីផ្លូវការ។",
            details = listOf(
                "195 GSM heavyweight cotton Oxford",
                "Matte black tonal buttons & barrel cuffs",
                "Structured spread collar",
                "Crisp white Avenger chest emblem"
            ),
            colors = listOf(
                ProductColor("Onyx Black", 0xFF151517),
                ProductColor("Pure White", 0xFFF6F6F4)
            ),
            rating = 5.0,
            reviews = 91
        ),
        Product(
            id = "avenger-white-buttonup",
            sku = "AVG-SH-008",
            name = "Avenger Tailored Button-Up White",
            nameKm = "អាវសាច់ក្រណាត់ដៃវែង AVENGER ពណ៌ស",
            category = ProductCategory.SHIRTS,
            priceUsd = 15.0,
            badge = "Limited",
            badgeKm = "មានកំណត់",
            gsm = "195 GSM",
            fit = "Tailored Dress Fit",
            fitKm = "រាងសមល្មមប្រណិត",
            imageRes = R.drawable.img_avenger_buttonup_white,
            description = "Crisp pure-white long-sleeve Oxford button-up tailored with pearlized buttons, structured cuffs, and contrasting black Avenger chest crest.",
            descriptionKm = "អាវដៃវែងឡេវសាច់ក្រណាត់ Oxford ពណ៌ស 195 GSM កអាវរឹងមាំ ឡេវសប្រណិត និងស្លាកសញ្ញា AVENGER ពណ៌ខ្មៅ។",
            details = listOf(
                "195 GSM crisp cotton Oxford weave",
                "Pearlized buttons & tailored barrel cuffs",
                "Curved hem works tucked or untucked",
                "Bold black Avenger left-chest emblem"
            ),
            colors = listOf(
                ProductColor("Pure White", 0xFFFAFAFA),
                ProductColor("Onyx Black", 0xFF151517)
            ),
            rating = 5.0,
            reviews = 104
        )
    )
}
