package com.example.data

import androidx.compose.ui.graphics.Color
import com.example.model.BladeFuseSpec
import com.example.model.RelayTerminalInfo
import com.example.model.WireColorSpec
import com.example.model.WireGaugeSpec
import com.example.model.WireStandard

object WiringStandardsData {

  val wireStandards: List<WireStandard> =
    listOf(
      WireStandard(
        id = "term_30",
        terminalCode = "30 (B+)",
        titleAr = "موجب بطارية مباشر (دائم)",
        commonColorsAr = "أحمر أو أحمر بخط أبيض",
        wireColor = WireColorSpec(Color(0xFFDC2626), Color(0xFFFFFFFF), "أحمر / أبيض"),
        voltageStateAr = "12.4V - 12.8V دائم (حتى عند إطفاء السويتش)",
        usageAr = "يغذي صندوق الفيوزات الرئيسي، ذاكرة الكمبيوتر ECU، أنوار الطوارئ، والكتاوت الرئيسية.",
        safetyNoteAr = "افصل قطب البطارية السالب دائماً قبل قص أو لحام أسلاك الطرف 30 لتجنب الشرر والالتماس.",
      ),
      WireStandard(
        id = "term_15",
        terminalCode = "15 (IGN+)",
        titleAr = "موجب سويتش (بعد فتح الكونتاكت)",
        commonColorsAr = "أسود بخط أصفر أو وردي أو برتقالي",
        wireColor = WireColorSpec(Color(0xFF1E293B), Color(0xFFFACC15), "أسود بخط أصفر"),
        voltageStateAr = "0V عند الإغلاق / 12V-14.2V عند فتح السويتش ON والتشغيل",
        usageAr = "يغذي الكويلات، البخاخات، طرمبة البنزين (عبر الكتاوت)، ولوحة العدادات.",
        safetyNoteAr = "لا تسحب منه أحمالاً عالية مباشرة (مثل المراوح)؛ استخدمه لتشغيل ملف الكتاوت (86) فقط.",
      ),
      WireStandard(
        id = "term_31",
        terminalCode = "31 (GND)",
        titleAr = "الأرضي / الشاصيه السالب",
        commonColorsAr = "بني أو أسود",
        wireColor = WireColorSpec(Color(0xFF78350F), null, "بني (DIN) / أسود"),
        voltageStateAr = "0.0V (مقاومة < 0.2 أوم مع القطب السالب للبطارية)",
        usageAr = "إغلاق الدائرة الكهربائية لجميع الأحمال والكتاوت والأحمال القوية إلى هيكل السيارة والمحرك.",
        safetyNoteAr = "تآكل أو ارتخاء سلك الأرضي يسبب ضعف الإضاءة، تقطيع المحرك، وأخطاء قراءة الحساسات.",
      ),
      WireStandard(
        id = "term_50",
        terminalCode = "50 (ST)",
        titleAr = "موجب التشغيل (السلف / المارش)",
        commonColorsAr = "أحمر بخط أسود أو أبيض بخط أسود",
        wireColor = WireColorSpec(Color(0xFFEF4444), Color(0xFF0F172A), "أحمر بخط أسود"),
        voltageStateAr = "12V فقط أثناء تدوير المفتاح لوضع START",
        usageAr = "يرسل إشارة تفعيل أوتوماتيك السلف (Solenoid) وإشارة بدء التشغيل لكمبيوتر المحرك.",
        safetyNoteAr = "يمر عبر حساس أمان الجير (Neutral Safety Switch) لمنع التشغيل على وضع D أو R.",
      ),
      WireStandard(
        id = "term_5v_ref",
        terminalCode = "5V REF",
        titleAr = "تغذية الحساسات المرجعية (5 فولت)",
        commonColorsAr = "رمادي، برتقالي، أو أزرق فاتح (حسب الشركة)",
        wireColor = WireColorSpec(Color(0xFFF97316), Color(0xFF94A3B8), "برتقالي / رمادي"),
        voltageStateAr = "5.00V ± 0.1V ثابتة ومستقرة من منظم الجهد داخل ECU",
        usageAr = "تغذي حساسات الكرنك Hall، الكام، الـ MAP، الـ TPS، وحساس ضغط الوقود.",
        safetyNoteAr = "حدوث تماس أرضي في هذا السلك في حساس واحد قد يطفئ جميع الحساسات المشتركة ويسقط السيارة عن العمل!",
      ),
      WireStandard(
        id = "term_sig_gnd",
        terminalCode = "SGND",
        titleAr = "أرضي الحساسات المنخفض (أرضي كمبيوتر)",
        commonColorsAr = "بني بخط أخضر أو أسود بخط أبيض",
        wireColor = WireColorSpec(Color(0xFF475569), Color(0xFF10B981), "رمادي داكن بخط أخضر"),
        voltageStateAr = "أقل من 0.05V (معزول عن ضوضاء الشاصيه)",
        usageAr = "يوفر مرجعاً أرضياً نقياً داخل كمبيوتر المحرك لحماية دقة إشارات الحساسات التناظرية.",
        safetyNoteAr = "يُمنع وصل أرضي الحساسات بجسم المحرك أو القطب السالب مباشرة إلا إذا نص المخطط؛ لأنه يسبب تشويش القراءة.",
      ),
      WireStandard(
        id = "term_can_h",
        terminalCode = "CAN-H",
        titleAr = "شبكة الاتصال عالية الجهد (CAN High)",
        commonColorsAr = "أصفر، أزرق، أو برتقالي بخط أسود (مجدول مع CAN-L)",
        wireColor = WireColorSpec(Color(0xFFEAB308), Color(0xFF0F172A), "أصفر مجدول"),
        voltageStateAr = "2.5V في السكون / يرتفع إلى 3.5V أثناء نقل البيانات",
        usageAr = "ناقل البيانات السريع بين كمبيوتر المحرك ECM والجير TCM ومانع الانغلاق ABS والعدادات.",
        safetyNoteAr = "الجدل (Twisted Pair) ضروري لمنع التداخل المغناطيسي. مقاومة الشبكة الكلية بين CAN-H و CAN-L هي 60 أوم.",
      ),
      WireStandard(
        id = "term_can_l",
        terminalCode = "CAN-L",
        titleAr = "شبكة الاتصال منخفضة الجهد (CAN Low)",
        commonColorsAr = "أخضر، أبيض، أو بني (مجدول مع CAN-H)",
        wireColor = WireColorSpec(Color(0xFF10B981), Color(0xFFFFFFFF), "أخضر مجدول"),
        voltageStateAr = "2.5V في السكون / ينخفض إلى 1.5V أثناء نقل البيانات",
        usageAr = "الطرف التفاضلي المكمل لخط CAN-H لضمان سلامة نقل حزم البيانات دون أخطاء.",
        safetyNoteAr = "لا تفحص أسلاك CAN بمصباح الفحص التقليدي أبداً؛ استخدم الأفوميتر أو جهاز الأوسيلوسكوب فقط.",
      ),
      WireStandard(
        id = "term_58",
        terminalCode = "58 (ILL)",
        titleAr = "إضاءة الوقوف والطبلون",
        commonColorsAr = "رمادي بخط أخضر أو أخضر",
        wireColor = WireColorSpec(Color(0xFF64748B), Color(0xFF22C55E), "رمادي بخط أخضر"),
        voltageStateAr = "12V عند تشغيل أنوار السكن / الوقوف",
        usageAr = "تغذية الأنوار الخلفية، أنوار اللوحة، وإضاءة أزرار المقصورة.",
        safetyNoteAr = "تنتقل الإشارة غالباً عبر وحدة التحكم بالهيكل BCM في السيارات الحديثة.",
      ),
    )

  val wireGauges: List<WireGaugeSpec> =
    listOf(
      WireGaugeSpec("22 AWG", 0.35, 5, 5, "إشارات الحساسات، شبكة CAN-Bus، أزرار التحكم"),
      WireGaugeSpec("20 AWG", 0.50, 7, 7, "تغذية 5V، لمبات الإشارة LED، كتاوت التحكم"),
      WireGaugeSpec("18 AWG", 0.75, 11, 10, "البخاخات، طرمبة المساحات، حساسات الأكسجين (سخان)"),
      WireGaugeSpec("16 AWG", 1.50, 17, 15, "طرمبة البنزين، الكويلات، الأنوار الأمامية، البوق"),
      WireGaugeSpec("14 AWG", 2.50, 24, 20, "مراوح التبريد المتوسطة، محرك نوافذ، ولاعة 12V"),
      WireGaugeSpec("12 AWG", 4.00, 33, 30, "مروحة التبريد الرئيسية، سخان الزجاج الخلفي، مضخة ABS"),
      WireGaugeSpec("10 AWG", 6.00, 44, 40, "خطوط تغذية صندوق الفيوزات، الدينمو للبطارية (صغير)"),
      WireGaugeSpec("8 AWG", 10.0, 62, 60, "تغذية مضخمات الصوت، موتورات السحب الإضافية، تأريض المحرك"),
      WireGaugeSpec("4 AWG", 25.0, 125, 120, "كيبل البطارية الرئيسي للسلف والمحرك"),
    )

  val bladeFuses: List<BladeFuseSpec> =
    listOf(
      BladeFuseSpec(5, "برتقالي فاتح / بيج", Color(0xFFD97706), "حساسات، ذاكرة ECU، شبكة OBD-II"),
      BladeFuseSpec(7, "بني", Color(0xFF92400E), "مرايا كهربائية، إضاءة داخلية، إشارات"),
      BladeFuseSpec(10, "أحمر", Color(0xFFEF4444), "أنوار الوقوف، كويلات، كمبيوتر القير، حساس أكسجين"),
      BladeFuseSpec(15, "أزرق", Color(0xFF3B82F6), "طرمبة البنزين، ولاعة السجائر، البخاخات، المساحات"),
      BladeFuseSpec(20, "أصفر", Color(0xFFEAB308), "أنوار الضباب، فتحة السقف، قفل مركزي، أنوار أمامية"),
      BladeFuseSpec(25, "أبيض / شفاف", Color(0xFFE2E8F0), "مكيف الهواء، مراوح إضافية، مقاعد كهربائية"),
      BladeFuseSpec(30, "أخضر", Color(0xFF10B981), "مروحة الرديتر، سخان الزجاج، محرك النوافذ الرئيسي"),
      BladeFuseSpec(40, "برتقالي (Maxi)", Color(0xFFF97316), "وحدة ABS، مروحة التبريد المزدوجة، منفاخ المكيف"),
    )

  val relayTerminals: List<RelayTerminalInfo> =
    listOf(
      RelayTerminalInfo(
        pinLabel = "30",
        titleAr = "مدخل التيار الرئيسي (Common)",
        descriptionAr = "يتصل بموجب البطارية عبر فيوز رئيسي لتحمل التيار العالي الخاص بالحمل.",
        testExpectationAr = "12.6V دائم أو حسب التغذية الرئيسية",
      ),
      RelayTerminalInfo(
        pinLabel = "85",
        titleAr = "طرف ملف التشغيل (سالب / تحكم ECU)",
        descriptionAr = "أحد طرفي الملف المغناطيسي الداخلي، غالباً يوصله كمبيوتر السيارة بالأرضي لتفعيل الكتاوت.",
        testExpectationAr = "مقاومة الملف بين 85 و 86 تتراوح بين 60 إلى 100 أوم",
      ),
      RelayTerminalInfo(
        pinLabel = "86",
        titleAr = "طرف ملف التشغيل (موجب سويتش 15)",
        descriptionAr = "الطرف الثاني للملف الداخلي؛ عند وصول 12V بين 86 و 85 ينجذب الملامس الداخلي.",
        testExpectationAr = "12V عند فتح السويتش ON",
      ),
      RelayTerminalInfo(
        pinLabel = "87",
        titleAr = "مخرج الحمل (Normally Open - NO)",
        descriptionAr = "ينقطع عند إطفاء الكتاوت، ويخرج 12V قوي للحمل (طرمبة/مروحة/كشافات) بمجرد تفعيل الملف.",
        testExpectationAr = "0V عند السكون / 12V عند التفعيل",
      ),
      RelayTerminalInfo(
        pinLabel = "87a",
        titleAr = "مخرج مغلق طبيعياً (Normally Closed - NC)",
        descriptionAr = "موجود في كتاوت 5 خطوط فقط؛ يكون متصلاً بالطرف 30 أثناء الراحة ويفصل عند التفعيل.",
        testExpectationAr = "12V عند السكون / 0V عند التفعيل",
      ),
    )
}
