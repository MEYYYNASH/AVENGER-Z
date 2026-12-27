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
            id = "ash-grey-hoodie",
            sku = "KRM-HD-001",
            name = "Ash Grey Core Hoodie",
            nameKm = "អាវរងាមួកពណ៌ប្រផេះ",
            category = ProductCategory.HOODIES,
            priceUsd = 64.0,
            compareAtUsd = 78.0,
            badge = "Bestseller",
            badgeKm = "លក់ដាច់បំផុត",
            gsm = "480 GSM",
            fit = "Boxy Dropped Shoulder",
            fitKm = "រាងទូលាយស្មាទម្លាក់",
            imageRes = R.drawable.img_hoodie_obsidian,
            description = "Heavyweight loopback French terry cut in a clean boxy silhouette with a structured double-layer hood and zero-shrink garment finish.",
            descriptionKm = "អាវរងាមួកក្រណាត់កប្បាស French terry ក្រាស់ 480 GSM រាងទូលាយស្មាទម្លាក់ និងមួកពីរជាន់រក្សារាងស្អាត មិនរួមសាច់ក្រោយបោកគក់។",
            details = listOf(
                "480 GSM combed cotton French terry",
                "Double-layer architectural hood",
                "Heavy 2x2 ribbed cuffs and waist hem",
                "Pre-shrunk and enzyme washed"
            ),
            colors = listOf(
                ProductColor("Heather Grey", 0xFF9EA2A6),
                ProductColor("Obsidian", 0xFF18181A)
            ),
            rating = 4.9,
            reviews = 128
        ),
        Product(
            id = "bone-white-crewneck",
            sku = "KRM-HD-002",
            name = "Bone White Crewneck",
            nameKm = "អាវរងាពណ៌សស្រាល",
            category = ProductCategory.HOODIES,
            priceUsd = 58.0,
            badge = "Drop 04",
            badgeKm = "ស៊េរី 04",
            gsm = "460 GSM",
            fit = "Relaxed Studio Fit",
            fitKm = "រាងទូលាយសាមញ្ញ",
            imageRes = R.drawable.img_hoodie_oatmeal,
            description = "Crisp off-white heavyweight fleece crewneck built for clean daily layering. Dense ribbed neckline keeps its shape wear after wear.",
            descriptionKm = "អាវរងាពណ៌សស្រាលគ្មានឡូហ្គោ កាត់ដេរពីក្រណាត់កប្បាសក្រាស់ទន់ 460 GSM កអាវយឺតរឹងមាំ មិនងាយយារ។",
            details = listOf(
                "460 GSM brushed organic fleece",
                "Reinforced twin-needle shoulder seams",
                "Clean minimalist zero-logo exterior",
                "Unisex relaxed proportions"
            ),
            colors = listOf(
                ProductColor("Bone White", 0xFFF3F2EE),
                ProductColor("Oatmeal", 0xFFD8CFC2)
            ),
            rating = 4.9,
            reviews = 94
        ),
        Product(
            id = "terracotta-heavy-hoodie",
            sku = "KRM-HD-003",
            name = "Terracotta Clay Hoodie",
            nameKm = "អាវរងាមួកពណ៌ដីឥដ្ឋ",
            category = ProductCategory.HOODIES,
            priceUsd = 68.0,
            badge = "New",
            badgeKm = "ថ្មី",
            gsm = "480 GSM",
            fit = "Oversized Boxy",
            fitKm = "រាងធំទូលាយ",
            imageRes = R.drawable.img_hoodie_sage,
            description = "Warm sun-baked clay pullover hoodie with contrast black cotton drawcords and a deep reinforced kangaroo pocket.",
            descriptionKm = "អាវរងាមួកពណ៌ដីឥដ្ឋកក់ក្ដៅ មានខ្សែចងពណ៌ខ្មៅ និងហោប៉ៅមុខធំរឹងមាំ ស័ក្ដិសមសម្រាប់ស្ទីលដ៏ទាក់ទាញ។",
            details = listOf(
                "480 GSM pigment-dyed cotton fleece",
                "Matte black dipped drawstring tips",
                "Deep structured front pouch pocket",
                "Warm brushed interior lining"
            ),
            colors = listOf(
                ProductColor("Terracotta", 0xFFB98365),
                ProductColor("Obsidian", 0xFF1B1B1D)
            ),
            rating = 4.8,
            reviews = 71
        ),
        Product(
            id = "dusty-rose-hoodie",
            sku = "KRM-HD-004",
            name = "Dusty Rose Studio Hoodie",
            nameKm = "អាវរងាមួកពណ៌ផ្កាឈូកស្រទន់",
            category = ProductCategory.HOODIES,
            priceUsd = 66.0,
            badge = "Limited",
            badgeKm = "មានកំណត់",
            gsm = "460 GSM",
            fit = "Relaxed Cropped",
            fitKm = "រាងខ្លីទូលាយ",
            imageRes = R.drawable.img_hoodie_espresso,
            description = "Editorial muted rose hoodie featuring tonal chest embroidery and a sculptural oversized hood tailored for effortless street styling.",
            descriptionKm = "អាវរងាមួកពណ៌ផ្កាឈូកស្រទន់ មានអក្សរប៉ាក់ស្អាតនៅលើទ្រូង និងមួកធំរក្សារាងស្អាត។",
            details = listOf(
                "460 GSM combed cotton terry",
                "Subtle tonal front embroidery",
                "Sculpted high-neck crossover hood",
                "Soft peach-skin exterior finish"
            ),
            colors = listOf(
                ProductColor("Dusty Rose", 0xFFC99BA6),
                ProductColor("Bone White", 0xFFEFECE6)
            ),
            rating = 4.9,
            reviews = 82
        ),
        Product(
            id = "pure-white-tee",
            sku = "KRM-SH-001",
            name = "Pure White Everyday Tee",
            nameKm = "អាវយឺតពណ៌សប្រចាំថ្ងៃ",
            category = ProductCategory.SHIRTS,
            priceUsd = 29.0,
            compareAtUsd = 35.0,
            badge = "Essential",
            badgeKm = "ម៉ូដសំខាន់",
            gsm = "290 GSM",
            fit = "Tailored Boxy",
            fitKm = "រាងស្អាតសមល្មម",
            imageRes = R.drawable.img_shirt_white,
            description = "The staple white tee perfected. Knitted opaque at 290gsm with a crisp high-tension ribbed collar that never curls.",
            descriptionKm = "អាវយឺតពណ៌សក្រណាត់កប្បាសក្រាស់ 290 GSM មិនស្ដើង កអាវតឹងស្អាត ងាយស្រួលពាក់រៀងរាល់ថ្ងៃ។",
            details = listOf(
                "290 GSM dense-knit combed cotton",
                "High-tension 2.6cm ribbed collar",
                "Zero show-through opaque weave",
                "Soft breathable everyday drape"
            ),
            colors = listOf(
                ProductColor("Pure White", 0xFFF6F6F4),
                ProductColor("Obsidian", 0xFF18181A)
            ),
            rating = 5.0,
            reviews = 215
        ),
        Product(
            id = "obsidian-graphic-tee",
            sku = "KRM-SH-002",
            name = "Obsidian Minimal Tee",
            nameKm = "អាវយឺតពណ៌ខ្មៅម៉ូដអក្សរ",
            category = ProductCategory.SHIRTS,
            priceUsd = 34.0,
            badge = "Bestseller",
            badgeKm = "លក់ដាច់បំផុត",
            gsm = "290 GSM",
            fit = "Oversized Straight",
            fitKm = "រាងធំត្រង់",
            imageRes = R.drawable.img_shirt_charcoal,
            description = "Pitch-black heavyweight jersey tee featuring crisp typographic chest print and dropped shoulders for clean everyday wear.",
            descriptionKm = "អាវយឺតពណ៌ខ្មៅសាច់ក្រាស់ 290 GSM បោះពុម្ពអក្សរទ្រូងយ៉ាងស្អាត មិនហើរពណ៌ក្រោយបោកគក់។",
            details = listOf(
                "290 GSM enzyme-washed black cotton",
                "High-durability soft-hand screen print",
                "Blind-stitched sleeves & straight hem",
                "Fade-resistant reactive black dye"
            ),
            colors = listOf(
                ProductColor("Obsidian Black", 0xFF19191B),
                ProductColor("Pure White", 0xFFF3F2EE)
            ),
            rating = 4.9,
            reviews = 152
        ),
        Product(
            id = "studio-705-tee",
            sku = "KRM-SH-003",
            name = "705 Studio Black Tee",
            nameKm = "អាវយឺតខ្មៅ 705 Studio",
            category = ProductCategory.SHIRTS,
            priceUsd = 32.0,
            gsm = "285 GSM",
            fit = "Relaxed Boxy",
            fitKm = "រាងទូលាយសមល្មម",
            imageRes = R.drawable.img_shirt_navy,
            description = "Minimal left-chest emblem tee cut from compact ring-spun cotton jersey. Easy to style under open shirts or heavyweight hoodies.",
            descriptionKm = "អាវយឺតពណ៌ខ្មៅមានស្លាកសញ្ញាតូចស្អាតលើទ្រូងឆ្វេង កាត់ដេរពីកប្បាសទន់មានខ្យល់ចេញចូលល្អ។",
            details = listOf(
                "285 GSM ring-spun cotton jersey",
                "Subtle monochrome left-chest mark",
                "Double-needle collar tape reinforcement",
                "True-to-size relaxed cut"
            ),
            colors = listOf(
                ProductColor("Jet Black", 0xFF161618),
                ProductColor("Heather Grey", 0xFF9EA2A6)
            ),
            rating = 4.8,
            reviews = 84
        ),
        Product(
            id = "indigo-chambray-shirt",
            sku = "KRM-SH-004",
            name = "Indigo Chambray Shirt",
            nameKm = "អាវក្រណាត់ដៃវែងពណ៌ខៀវ",
            category = ProductCategory.SHIRTS,
            priceUsd = 46.0,
            badge = "Limited",
            badgeKm = "មានកំណត់",
            gsm = "185 GSM",
            fit = "Relaxed Button-Up",
            fitKm = "អាវឡេវរាងទូលាយ",
            imageRes = R.drawable.img_shirt_camp,
            description = "Airy indigo-washed chambray button-up woven for tropical heat, accented with crisp micro-motif weave and matte pearl buttons.",
            descriptionKm = "អាវឡេវសាច់ក្រណាត់ chambray ពណ៌ខៀវស្រាល 185 GSM ត្រជាក់ស្រួលពាក់ក្នុងអាកាសធាតុក្ដៅ។",
            details = listOf(
                "185 GSM breathable cotton chambray",
                "Single mitered chest pocket",
                "Pearlized buttons with cross-stitching",
                "Curved hem works tucked or untucked"
            ),
            colors = listOf(
                ProductColor("Indigo Chambray", 0xFF506B87),
                ProductColor("Pure White", 0xFFF2F0EC)
            ),
            rating = 4.9,
            reviews = 69
        ),
        Product(
            id = "skeleton-peace-tee",
            sku = "AVG-SH-005",
            name = "Skeleton Peace Graphic Tee",
            nameKm = "អាវយឺតខ្មៅរូបដៃ Peace",
            category = ProductCategory.SHIRTS,
            priceUsd = 36.0,
            badge = "Street",
            badgeKm = "ស្ទីលស្ទ្រីត",
            gsm = "280 GSM",
            fit = "Relaxed Street Fit",
            fitKm = "រាងទូលាយស្ទីលស្ទ្រីត",
            imageRes = R.drawable.img_shirt_05,
            description = "Jet-black heavyweight jersey tee featuring crisp hand-illustrated bone peace graphic print on a structured dropped-shoulder cut.",
            descriptionKm = "អាវយឺតពណ៌ខ្មៅក្រណាត់ក្រាស់ 280 GSM បោះពុម្ពរូបដៃ Peace យ៉ាងច្បាស់ស្អាត និងសាច់ក្រណាត់ទន់ស្រួលពាក់។",
            details = listOf(
                "280 GSM ring-spun black cotton",
                "Crack-resistant soft screen print",
                "Reinforced ribbed crewneck collar",
                "Pre-shrunk enzyme finish"
            ),
            colors = listOf(
                ProductColor("Jet Black", 0xFF141416),
                ProductColor("Charcoal", 0xFF343538)
            ),
            rating = 4.9,
            reviews = 112
        ),
        Product(
            id = "lucky-cat-sand-tee",
            sku = "AVG-SH-006",
            name = "Lucky Cat Sand Tee",
            nameKm = "អាវយឺតពណ៌ខ្សាច់ Lucky Cat",
            category = ProductCategory.SHIRTS,
            priceUsd = 38.0,
            compareAtUsd = 44.0,
            badge = "Drop 04",
            badgeKm = "ស៊េរី 04",
            gsm = "285 GSM",
            fit = "Boxy Graphic Cut",
            fitKm = "រាងប្រអប់ទាន់សម័យ",
            imageRes = R.drawable.img_shirt_06,
            description = "Warm sand cotton tee printed in vivid cobalt blue Maneki-neko artwork, complete with woven hem label and crisp collar tension.",
            descriptionKm = "អាវយឺតពណ៌ខ្សាច់បោះពុម្ពរូប Lucky Cat ពណ៌ខៀវដិតស្អាត កាត់ដេរពីកប្បាសក្រាស់ 285 GSM។",
            details = listOf(
                "285 GSM warm sand organic jersey",
                "High-density cobalt graphic print",
                "Signature woven hem detail",
                "Structured everyday drape"
            ),
            colors = listOf(
                ProductColor("Warm Sand", 0xFFDDD4C5),
                ProductColor("Chalk White", 0xFFF3F2EE)
            ),
            rating = 4.9,
            reviews = 97
        ),
        Product(
            id = "cloud-oversized-white-tee",
            sku = "AVG-SH-007",
            name = "Cloud Oversized White Tee",
            nameKm = "អាវយឺតសរលុងធំ",
            category = ProductCategory.SHIRTS,
            priceUsd = 31.0,
            badge = "Bestseller",
            badgeKm = "លក់ដាច់បំផុត",
            gsm = "300 GSM",
            fit = "Oversized Drop Shoulder",
            fitKm = "រាងធំស្មាទម្លាក់",
            imageRes = R.drawable.img_shirt_07,
            description = "Ultra-clean 300gsm oversized white tee built with wide boxy sleeves and a breathable dense cotton weave that holds its silhouette.",
            descriptionKm = "អាវយឺតពណ៌សរាងធំស្មាទម្លាក់ ក្រណាត់ក្រាស់ 300 GSM មិនស្ដើង និងរក្សារាងស្អាតពេញមួយថ្ងៃ។",
            details = listOf(
                "300 GSM extra-heavyweight cotton",
                "Dropped mid-bicep sleeve length",
                "Thick 2.8cm ribbed collar",
                "Opaque bright white finish"
            ),
            colors = listOf(
                ProductColor("Cloud White", 0xFFF7F7F5),
                ProductColor("Slate", 0xFF2E3A4A)
            ),
            rating = 5.0,
            reviews = 184
        ),
        Product(
            id = "concrete-studio-tee",
            sku = "AVG-SH-008",
            name = "Concrete Studio Tee",
            nameKm = "អាវយឺតសស្ទូឌីយោ",
            category = ProductCategory.SHIRTS,
            priceUsd = 30.0,
            gsm = "290 GSM",
            fit = "Classic Studio Fit",
            fitKm = "រាងស្ទូឌីយោសាមញ្ញ",
            imageRes = R.drawable.img_shirt_08,
            description = "Minimalist studio-washed optic white tee with clean single-stitch aesthetic and zero outer branding for effortless pairing.",
            descriptionKm = "អាវយឺតពណ៌សបែបស្ទូឌីយោសាមញ្ញ គ្មានឡូហ្គោ ងាយស្រួលផ្គូផ្គងជាមួយខោខូវប៊យ ឬខោជើងវែង។",
            details = listOf(
                "290 GSM combed cotton jersey",
                "Soft pre-washed studio finish",
                "Zero-twist anti-curl neckline",
                "Breathable all-season weight"
            ),
            colors = listOf(
                ProductColor("Optic White", 0xFFF5F6F8),
                ProductColor("Obsidian", 0xFF18181A)
            ),
            rating = 4.8,
            reviews = 73
        ),
        Product(
            id = "essential-6pack-tees",
            sku = "AVG-SH-009",
            name = "Essential 6-Pack Cotton Tees",
            nameKm = "ឈុតអាវយឺត 6 ពណ៌",
            category = ProductCategory.SHIRTS,
            priceUsd = 96.0,
            compareAtUsd = 120.0,
            badge = "Value Pack",
            badgeKm = "ឈុតសន្សំសំចៃ",
            gsm = "260 GSM",
            fit = "Tailored Crewneck",
            fitKm = "រាងស្អាតទាន់សម័យ",
            imageRes = R.drawable.img_shirt_09,
            description = "Six core daily tees bundled together: Crimson, Obsidian, Optic White, Midnight Navy, Burgundy, and Mustard Gold in 260gsm cotton.",
            descriptionKm = "ឈុតអាវយឺតប្រចាំថ្ងៃ 6 ពណ៌ពេញនិយម (ក្រហម ខ្មៅ ស ខៀវចាស់ ត្នោតក្រហម និងលឿង) ក្រណាត់កប្បាស 260 GSM។",
            details = listOf(
                "Includes all 6 curated colorways",
                "260 GSM combed ring-spun cotton",
                "Consistent fit across every piece",
                "Save $24 vs single-piece pricing"
            ),
            colors = listOf(
                ProductColor("6-Color Bundle", 0xFF1E293B)
            ),
            rating = 5.0,
            reviews = 246
        ),
        Product(
            id = "tailored-micro-dress-shirt",
            sku = "AVG-SH-010",
            name = "Micro-Weave Dress Shirt",
            nameKm = "អាវសាច់ក្រណាត់ប្រណិត",
            category = ProductCategory.SHIRTS,
            priceUsd = 54.0,
            badge = "Atelier",
            badgeKm = "កាត់ដេរពិសេស",
            gsm = "175 GSM",
            fit = "Slim Architectural Cut",
            fitKm = "រាងសមល្មមប្រណិត",
            imageRes = R.drawable.img_shirt_10,
            description = "Crisp single-needle tailored button-down crafted from smooth micro-weave cotton with structured spread collar and pearl buttons.",
            descriptionKm = "អាវដៃវែងសាច់ក្រណាត់ល្អប្រណិត កាត់ដេរយ៉ាងផ្ចិតផ្ចង់ កអាវរឹងមាំ ស័ក្ដិសមសម្រាប់ការងារ និងកម្មវិធីផ្លូវការ។",
            details = listOf(
                "175 GSM fine-yarn woven cotton",
                "Structured spread collar with stays",
                "Convertible barrel cuffs",
                "Wrinkle-resistant easy-care finish"
            ),
            colors = listOf(
                ProductColor("Navy Micro-Dot", 0xFF28364A),
                ProductColor("Ivory White", 0xFFF3F1EC),
                ProductColor("Wine Plum", 0xFF5D2434)
            ),
            rating = 4.9,
            reviews = 88
        ),
        Product(
            id = "supima-cream-crew-tee",
            sku = "AVG-SH-011",
            name = "Supima Cream Crew Tee",
            nameKm = "អាវយឺតកប្បាស Supima",
            category = ProductCategory.SHIRTS,
            priceUsd = 33.0,
            gsm = "295 GSM",
            fit = "Structured Everyday Fit",
            fitKm = "រាងស្អាតពាក់រាល់ថ្ងៃ",
            imageRes = R.drawable.img_shirt_11,
            description = "Silky long-staple Supima cotton tee with extra-fine yarn smoothness and cool breathable touch designed for tropical cities.",
            descriptionKm = "អាវយឺតផលិតពីកប្បាស Supima ទន់រលោង 295 GSM ត្រជាក់ស្រួលពាក់ក្នុងអាកាសធាតុក្ដៅ។",
            details = listOf(
                "100% long-staple Supima cotton",
                "295 GSM silky matte jersey",
                "Side-seamed for zero twisting",
                "Double-stitched sleeve cuffs"
            ),
            colors = listOf(
                ProductColor("Pure Cream", 0xFFF4F3EE),
                ProductColor("Jet Black", 0xFF161618)
            ),
            rating = 4.9,
            reviews = 119
        ),
        Product(
            id = "crisp-poplin-formal-shirt",
            sku = "AVG-SH-012",
            name = "Crisp Poplin Formal Shirt",
            nameKm = "អាវសដៃវែងផ្លូវការ",
            category = ProductCategory.SHIRTS,
            priceUsd = 56.0,
            badge = "New",
            badgeKm = "ថ្មី",
            gsm = "165 GSM",
            fit = "Tailored Dress Fit",
            fitKm = "រាងស្អាតបែបផ្លូវការ",
            imageRes = R.drawable.img_shirt_12,
            description = "Clean high-density cotton poplin dress shirt in bright white—tailored cleanly across the chest and shoulders for sharp evening or office wear.",
            descriptionKm = "អាវសដៃវែងសាច់ក្រណាត់ Poplin ក្រាស់ល្មម 165 GSM រាងស្អាតប្រណិត សម្រាប់ការិយាល័យ ឬពិធីជប់លៀង។",
            details = listOf(
                "165 GSM two-ply cotton poplin",
                "Crisp semi-spread collar",
                "Smooth French placket front",
                "Breathable natural cotton sheen"
            ),
            colors = listOf(
                ProductColor("Crisp White", 0xFFFAFAFA)
            ),
            rating = 4.9,
            reviews = 64
        ),
        Product(
            id = "vneck-resort-white-tee",
            sku = "AVG-SH-013",
            name = "V-Neck Resort White Tee",
            nameKm = "អាវយឺតក-V ពណ៌ស",
            category = ProductCategory.SHIRTS,
            priceUsd = 32.0,
            gsm = "240 GSM",
            fit = "Relaxed V-Neck",
            fitKm = "អាវក-V រាងស្រាល",
            imageRes = R.drawable.img_shirt_13,
            description = "Lightweight 240gsm mitered V-neck tee cut for airy weekend wear, beach escapes, and effortless monochrome outfits.",
            descriptionKm = "អាវយឺតក-V ពណ៌សសាច់ក្រណាត់ស្រាលត្រជាក់ 240 GSM ងាយស្រួលពាក់ចុងសប្ដាហ៍ និងដំណើរកម្សាន្ត។",
            details = listOf(
                "240 GSM airy combed cotton",
                "Clean mitered V-neck trim",
                "Contrast interior neck tape",
                "Soft pre-washed handfeel"
            ),
            colors = listOf(
                ProductColor("White", 0xFFF6F6F6)
            ),
            rating = 4.8,
            reviews = 57
        ),
        Product(
            id = "hotel-editorial-heavy-tee",
            sku = "AVG-SH-014",
            name = "(HOTEL) Editorial Heavy Tee",
            nameKm = "អាវយឺតស (HOTEL)",
            category = ProductCategory.SHIRTS,
            priceUsd = 39.0,
            badge = "Limited",
            badgeKm = "មានកំណត់",
            gsm = "310 GSM",
            fit = "Boxy Heavyweight",
            fitKm = "រាងប្រអប់សាច់ក្រាស់ 310 GSM",
            imageRes = R.drawable.img_shirt_14,
            description = "Our heaviest 310gsm cotton jersey tee featuring minimalist (HOTEL) center chest typography and an elevated resort-capsule aesthetic.",
            descriptionKm = "អាវយឺតកប្បាសក្រាស់ពិសេស 310 GSM បោះពុម្ពអក្សរ (HOTEL) តូចស្អាតនៅចំកណ្ដាលទ្រូង ម៉ូដកំណត់។",
            details = listOf(
                "310 GSM ultra-heavyweight jersey",
                "Crisp (HOTEL) chest print",
                "Thick structured collar rib",
                "Limited capsule release"
            ),
            colors = listOf(
                ProductColor("Chalk White", 0xFFF4F4F1)
            ),
            rating = 5.0,
            reviews = 109
        )
    )
}
