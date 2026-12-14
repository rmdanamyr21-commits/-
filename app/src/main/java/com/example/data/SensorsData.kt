package com.example.data

import androidx.compose.ui.graphics.Color
import com.example.model.CarSensor
import com.example.model.PinRole
import com.example.model.SensorCategory
import com.example.model.SensorPin
import com.example.model.WireColorSpec

object SensorsData {

  val sensors: List<CarSensor> =
    listOf(
      CarSensor(
        id = "ckp_hall",
        nameAr = "حساس عمود المرفق (الكرنك) - هول إيفكت",
        nameEn = "Crankshaft Position Sensor (CKP - Hall)",
        codeShort = "CKP",
        category = SensorCategory.ENGINE_IGNITION,
        wireCount = 3,
        signalTypeAr = "موجة مربعة رقمية (0V - 5V Square Wave)",
        locationAr = "أسفل البلوك قرب حدافة المحرك (Flywheel) أو بكرة الكرنك الأمامية",
        functionAr = "يقيس سرعة دوران المحرك (RPM) وموضع البستم رقم 1 لتحديد توقيت الشرارة وبخ الوقود بدقة.",
        pins =
          listOf(
            SensorPin(
              1,
              PinRole.REF_5V,
              WireColorSpec(Color(0xFFEF4444), Color(0xFFFFFFFF), "أحمر / أبيض"),
              "5.0V (أو 12V حسب السيارة)",
              "تغذية الحساس الموجبة من كمبيوتر المحرك عند فتح السويتش",
            ),
            SensorPin(
              2,
              PinRole.SIGNAL,
              WireColorSpec(Color(0xFF06B6D4), null, "سماوي / أخضر"),
              "نبضات 0V ↔ 5V أثناء الدوران",
              "سلك الإشارة المتجه لمدخل ECU لقراءة أسنان ترس الكرنك",
            ),
            SensorPin(
              3,
              PinRole.GROUND,
              WireColorSpec(Color(0xFF1E293B), Color(0xFFEAB308), "أسود / أصفر"),
              "< 0.05V (أرضي كمبيوتر)",
              "خط الأرضي المرجعي الراجع لكمبيوتر المحرك",
            ),
          ),
        multimeterTestStepsAr =
          listOf(
            "افتح السويتش على وضع ON وافحص الطرف رقم 1 مع الأرضي للتأكد من وجود 5V أو 12V.",
            "افحص الطرف رقم 3 مع سالب البطارية في وضع الجرس/الأوم للتأكد من سلامة الأرضي.",
            "وصل الطرف الموجب للأفوميتر (فولت DC) بسلك الإشارة (2) وأدر المحرك يدوياً: يجب أن يتذبذب الجهد بين 0.2V و 4.8V.",
          ),
        symptomsAr =
          listOf(
            "السيارة تدور سلف ولا تشتغل نهائياً (انقطاع شرارة وبخ).",
            "توقف المحرك فجأة أثناء السير مع سخونة المحرك.",
            "سقوط عداد الـ RPM للصفر أثناء التقطيع.",
          ),
        relatedFaultCodes = listOf("P0335", "P0336"),
      ),
      CarSensor(
        id = "ckp_inductive",
        nameAr = "حساس الكرنك المغناطيسي (سلكين)",
        nameEn = "Crankshaft Position Sensor (Inductive 2-Wire)",
        codeShort = "CKP-2W",
        category = SensorCategory.ENGINE_IGNITION,
        wireCount = 2,
        signalTypeAr = "موجة جيبية مترددة (AC Sine Wave 0.5V - 8V)",
        locationAr = "جانب كتلة المحرك مواجهاً لترس الحذافة المسنن",
        functionAr = "يولد تياراً متردداً ذاتياً عند مرور أسنان الترس أمام ملفه المغناطيسي بدون تغذية خارجية.",
        pins =
          listOf(
            SensorPin(
              1,
              PinRole.AC_POS,
              WireColorSpec(Color(0xFFFACC15), null, "أصفر"),
              "AC 0.5V+ عند التدوير",
              "طرف ملف الإشارة الموجب المتجه إلى كمبيوتر المحرك (مغلف بعازل شيلد)",
            ),
            SensorPin(
              2,
              PinRole.AC_NEG,
              WireColorSpec(Color(0xFF3B82F6), null, "أزرق / بني"),
              "AC مرجع للكمبيوتر",
              "طرف الملف السالب؛ عكسهما يقلب طور الإشارة ويمنع التشغيل",
            ),
          ),
        multimeterTestStepsAr =
          listOf(
            "افصل فيشة الحساس وقس المقاومة (Ω) بين الطرفين 1 و 2: القيمة السليمة غالباً بين 450Ω و 1200Ω.",
            "تحقق من عدم وجود تماس بين أي طرف وجسم المحرك (يجب أن يقرأ OL).",
            "اضبط الأفوميتر على AC Volts وقم بتدوير السلف: يجب أن يولد جهداً متردداً يتجاوز 0.4V AC.",
          ),
        symptomsAr =
          listOf(
            "تأخير طويل في التشغيل صباحاً أو بعد التوقف.",
            "انطفاء مفاجئ عند ارتفاع الحرارة ثم يعمل بعد أن يبرد.",
          ),
        relatedFaultCodes = listOf("P0335", "P0336"),
      ),
      CarSensor(
        id = "cmp_sensor",
        nameAr = "حساس عمود الكامات (التيمن)",
        nameEn = "Camshaft Position Sensor (CMP)",
        codeShort = "CMP",
        category = SensorCategory.ENGINE_IGNITION,
        wireCount = 3,
        signalTypeAr = "موجة مربعة رقمية (0V - 5V Digital)",
        locationAr = "أعلى رأس المحرك (غطاء البلوف) بجانب عمود الكامات",
        functionAr = "يحدد توقيت شوط الضغط لكل أسطوانة لمزامنة البخاخات وتوقيت نظام VVT.",
        pins =
          listOf(
            SensorPin(
              1,
              PinRole.POWER_12V,
              WireColorSpec(Color(0xFFF97316), null, "برتقالي / أحمر"),
              "5V أو 12V (سويتش ON)",
              "تغذية الحساس من الكمبيوتر أو فيوز الإشعال",
            ),
            SensorPin(
              2,
              PinRole.SIGNAL,
              WireColorSpec(Color(0xFF10B981), null, "أخضر"),
              "0V ↔ 5V نبضات متقطعة",
              "سلك إشارة موقع الكام شفت لـ ECU",
            ),
            SensorPin(
              3,
              PinRole.GROUND,
              WireColorSpec(Color(0xFF334155), null, "أسود"),
              "< 0.05V",
              "أرضي مشترك للحساسات",
            ),
          ),
        multimeterTestStepsAr =
          listOf(
            "تأكد من وصول التغذية على الطرف 1 والأرضي السليم على الطرف 3.",
            "بواسطة إبرة فحص خلفية على سلك الإشارة (2) وأثناء التشغيل تتغير القراءة بنبضات سريعة بمتوسط 2.5V DC.",
          ),
        symptomsAr =
          listOf(
            "طول مدة دوران السلف قبل اشتغال المحرك.",
            "ضعف عزم المحرك وتوقف نظام VVT وتغير توقيت الصمامات.",
          ),
        relatedFaultCodes = listOf("P0340", "P0341"),
      ),
      CarSensor(
        id = "maf_sensor",
        nameAr = "حساس تدفق الهواء (الماس / الإيرماس)",
        nameEn = "Mass Air Flow Sensor (MAF + IAT)",
        codeShort = "MAF",
        category = SensorCategory.AIR_FUEL,
        wireCount = 5,
        signalTypeAr = "جهد تناظري (0.8V - 4.5V) أو تردد رقمي + NTC حرارة",
        locationAr = "بعد علبة فلتر الهواء مباشرة وقبل بوابة الثروتل",
        functionAr = "يقيس كتلة الهواء الداخلة للمحرك ودرجة حرارتها لحساب كمية البنزين المثالية.",
        pins =
          listOf(
            SensorPin(
              1,
              PinRole.POWER_12V,
              WireColorSpec(Color(0xFFEF4444), Color(0xFFFACC15), "أحمر بخط أصفر"),
              "12V (سويتش ON)",
              "تغذية سخان السلك الحار داخل الـ MAF",
            ),
            SensorPin(
              2,
              PinRole.GROUND,
              WireColorSpec(Color(0xFF78350F), null, "بني / أسود"),
              "< 0.05V",
              "أرضي الطاقة والتسخين",
            ),
            SensorPin(
              3,
              PinRole.SIGNAL,
              WireColorSpec(Color(0xFFEAB308), null, "أصفر / سماوي"),
              "0.8V (سلانسيه) ← 4.2V (دعس كامل)",
              "إشارة تدفق الهواء للكمبيوتر",
            ),
            SensorPin(
              4,
              PinRole.GROUND,
              WireColorSpec(Color(0xFF64748B), Color(0xFF10B981), "رمادي / أخضر"),
              "< 0.03V",
              "أرضي الإشارة وحساس حرارة الهواء المدمج",
            ),
            SensorPin(
              5,
              PinRole.SIGNAL,
              WireColorSpec(Color(0xFFA855F7), null, "بنفسجي"),
              "1.5V - 3.5V (حسب الحرارة)",
              "إشارة حساس حرارة الهواء الداخلي (IAT)",
            ),
          ),
        multimeterTestStepsAr =
          listOf(
            "افحص وجود 12V على سلك التغذية (1) عند فتح السويتش.",
            "على وضع السلانسيه (Idle)، قس فولت سلك إشارة الـ MAF (3): عادة 0.8V - 1.2V.",
            "عند الضغط المفاجئ على الوقود يجب أن يقفز الجهد بسلاسة فوق 3.5V دون تقطع.",
          ),
        symptomsAr =
          listOf(
            "استهلاك وقود مرتفع وخروج دخان أسود.",
            "تقطيع عند التسارع وضعف سحب السيارة.",
            "خشونة في السلانسيه أو انطفاء المحرك عند التوقف.",
          ),
        relatedFaultCodes = listOf("P0100", "P0101", "P0102", "P0112", "P0113", "P0171"),
      ),
      CarSensor(
        id = "map_sensor",
        nameAr = "حساس ضغط الثلاجة (المانيفولد)",
        nameEn = "Manifold Absolute Pressure Sensor (MAP)",
        codeShort = "MAP",
        category = SensorCategory.AIR_FUEL,
        wireCount = 3,
        signalTypeAr = "جهد تناظري خطي (0.5V - 4.8V)",
        locationAr = "مثبت مباشرة على مجمع السحب (الثلاجة) بعد بوابة الهواء",
        functionAr = "يقيس درجة التخلخل (الفاكيوم) أو ضغط التيربو داخل الثلاجة لتحديد حمل المحرك.",
        pins =
          listOf(
            SensorPin(
              1,
              PinRole.REF_5V,
              WireColorSpec(Color(0xFFF97316), null, "برتقالي"),
              "5.00V ثابتة",
              "تغذية مرجعية 5 فولت من كمبيوتر المحرك",
            ),
            SensorPin(
              2,
              PinRole.SIGNAL,
              WireColorSpec(Color(0xFF22C55E), null, "أخضر فاتح"),
              "~4.0V (سويتش) / ~1.1V (سلانسيه)",
              "إشارة ضغط الثلاجة المتغيرة للكمبيوتر",
            ),
            SensorPin(
              3,
              PinRole.GROUND,
              WireColorSpec(Color(0xFF334155), Color(0xFFFFFFFF), "أسود / أبيض"),
              "< 0.04V",
              "أرضي الحساس من الكمبيوتر",
            ),
          ),
        multimeterTestStepsAr =
          listOf(
            "سويتش ON والمحرك مطفأ: يجب أن يقرأ سلك الإشارة حوالي 3.8V - 4.5V (الضغط الجوي).",
            "شغّل المحرك على السلانسيه: يجب أن ينخفض الجهد إلى 0.9V - 1.5V بسبب الفاكيوم.",
            "عند الدعس المفاجئ يرتفع الجهد لحظياً ثم يعود عند ثبات السرعة.",
          ),
        symptomsAr =
          listOf(
            "اهتزاز المحرك، رائحة بنزين قوية، وأكواد خليط فقير أو غني.",
            "تأخر استجابة القير الأوتوماتيك في التبديل.",
          ),
        relatedFaultCodes = listOf("P0106", "P0107", "P0171", "P0172"),
      ),
      CarSensor(
        id = "tps_etc",
        nameAr = "حساس بوابة الهواء (ثروتل إلكتروني 6 أسلاك)",
        nameEn = "Electronic Throttle Control & TPS (6-Wire)",
        codeShort = "ETC/TPS",
        category = SensorCategory.AIR_FUEL,
        wireCount = 6,
        signalTypeAr = "إشارتان متعاكستان (TPS1 يرتفع + TPS2 ينخفض) + محرك DC PWM",
        locationAr = "مدخل مجمع السحب (بوابة الثروتل)",
        functionAr = "يحرك بوابة الهواء كهربائياً ويرسل إشارتين متطابقتين عكسياً لضمان أمان الدعسة.",
        pins =
          listOf(
            SensorPin(
              1,
              PinRole.PWM,
              WireColorSpec(Color(0xFFEF4444), null, "أحمر سميك"),
              "PWM 12V نبضي",
              "تغذية موتور فتح وإغلاق البوابة (+)",
            ),
            SensorPin(
              2,
              PinRole.PWM,
              WireColorSpec(Color(0xFF1E293B), null, "أسود سميك"),
              "PWM 12V عكسي",
              "الطرف الثاني لموتور البوابة (-)",
            ),
            SensorPin(
              3,
              PinRole.REF_5V,
              WireColorSpec(Color(0xFFF97316), null, "برتقالي"),
              "5.00V",
              "تغذية 5 فولت لحساسي موضع البوابة الداخليين",
            ),
            SensorPin(
              4,
              PinRole.SIGNAL,
              WireColorSpec(Color(0xFF06B6D4), null, "سماوي"),
              "0.6V (مغلق) ← 4.5V (مفتوح)",
              "إشارة الموضع الرئيسية TPS1",
            ),
            SensorPin(
              5,
              PinRole.SIGNAL,
              WireColorSpec(Color(0xFFEAB308), null, "أصفر"),
              "4.4V (مغلق) ← 0.5V (مفتوح)",
              "إشارة الموضع العكسية TPS2 (مجموع TPS1+TPS2 ≈ 5V)",
            ),
            SensorPin(
              6,
              PinRole.GROUND,
              WireColorSpec(Color(0xFF78350F), null, "بني / أسود"),
              "< 0.04V",
              "أرضي حساس البوابة",
            ),
          ),
        multimeterTestStepsAr =
          listOf(
            "افحص وجود 5V على الطرف 3 والأرضي على الطرف 6.",
            "راقب جهد TPS1 و TPS2 عند تحريك البوابة ببطء (سويتش ON): يجب أن يتغيرا بنعومة دون أي قفزات، ويكون مجموعهما قريباً من 5.0V دائماً.",
          ),
        symptomsAr =
          listOf(
            "دخول السيارة وضع الأمان (Limp Mode) وعدم استجابة دعسة البنزين.",
            "تذبذب عداد الـ RPM على الوقوف.",
          ),
        relatedFaultCodes = listOf("P0120", "P0122", "P0123"),
      ),
      CarSensor(
        id = "o2_zirconia",
        nameAr = "حساس الأكسجين / الشكمان (4 أسلاك)",
        nameEn = "Heated Oxygen Sensor (HO2S 4-Wire)",
        codeShort = "O2",
        category = SensorCategory.EXHAUST,
        wireCount = 4,
        signalTypeAr = "جهد متذبذب (0.1V فقير ↔ 0.9V غني)",
        locationAr = "في ماسورة العادم قبل دبة التلوث (Bank 1 Sensor 1) وبعدها (Sensor 2)",
        functionAr = "يقيس نسبة الأكسجين في العادم لضبط نسبة الهواء للوقود (14.7:1) وكفاءة دبة التلوث.",
        pins =
          listOf(
            SensorPin(
              1,
              PinRole.HEATER_POS,
              WireColorSpec(Color(0xFFFFFFFF), null, "أبيض (أو أحمر)"),
              "12V (سويتش ON)",
              "تغذية سخان الحساس الداخلي لتسريعه عند التشغيل البارد",
            ),
            SensorPin(
              2,
              PinRole.HEATER_NEG,
              WireColorSpec(Color(0xFFFFFFFF), Color(0xFF0F172A), "أبيض (أو برتقالي)"),
              "تحكم PWM من ECU",
              "خط تحكم السخان السالب نحو كمبيوتر المحرك",
            ),
            SensorPin(
              3,
              PinRole.SIGNAL,
              WireColorSpec(Color(0xFF1E293B), null, "أسود (أو أزرق)"),
              "0.1V ↔ 0.9V متذبذب",
              "إشارة الأكسجين الموجبة للكمبيوتر",
            ),
            SensorPin(
              4,
              PinRole.GROUND,
              WireColorSpec(Color(0xFF94A3B8), null, "رمادي"),
              "< 0.05V",
              "أرضي إشارة الحساس المعزول",
            ),
          ),
        multimeterTestStepsAr =
          listOf(
            "افحص مقاومة سلكي السخان (غالباً السلكين المتشابهين مثل الأبيضين): السليمة بين 4Ω و 16Ω في درجة حرارة الغرفة.",
            "افحص وجود 12V على أحد طرفي السخان في الضفيرة عند تشغيل المحرك.",
            "عند سخونة المحرك، قس إشارة الحساس الأمامي: يجب أن تتأرجح باستمرار بين 0.15V و 0.85V كل ثانية.",
          ),
        symptomsAr =
          listOf(
            "ارتفاع صرفية البنزين بشكل ملحوظ.",
            "إضاءة لمبة Check Engine بأكواد السخان أو ضعف الاستجابة.",
          ),
        relatedFaultCodes = listOf("P0130", "P0131", "P0134", "P0135", "P0141", "P0420"),
      ),
      CarSensor(
        id = "ect_sensor",
        nameAr = "حساس حرارة ماء المحرك (الرديتر)",
        nameEn = "Engine Coolant Temperature Sensor (ECT)",
        codeShort = "ECT",
        category = SensorCategory.TEMP_PRESSURE,
        wireCount = 2,
        signalTypeAr = "مقاومة حرارية سالبة NTC (تنخفض المقاومة مع الحرارة)",
        locationAr = "في كوع الماء أو رأس المحرك قرب بلف الحرارة",
        functionAr = "يخبر الكمبيوتر بدرجة حرارة المحرك لضبط كمية الوقود وتشغيل مراوح التبريد.",
        pins =
          listOf(
            SensorPin(
              1,
              PinRole.SIGNAL,
              WireColorSpec(Color(0xFF22C55E), null, "أخضر / أصفر"),
              "5V عبر مقاومة داخلية ← ينخفض مع الحرارة",
              "خط التغذية والإشارة المشترك مع ECU (3.5V بارد ← 0.5V ساخن)",
            ),
            SensorPin(
              2,
              PinRole.GROUND,
              WireColorSpec(Color(0xFF78350F), null, "بني / أسود"),
              "< 0.04V",
              "أرضي الحساس الراجع للكمبيوتر",
            ),
          ),
        multimeterTestStepsAr =
          listOf(
            "افصل الفيشة وقس الجهد على سلك الإشارة بالضفيرة (سويتش ON): يجب أن تجد 5.0V ثابتة.",
            "قس مقاومة الحساس نفسه: بارداً (20°C) تكون ~2.5 kΩ، وعند التشغيل الساخن (90°C) تنخفض إلى ~220Ω - 300Ω.",
          ),
        symptomsAr =
          listOf(
            "صعوبة التشغيل في الصباح أو عمل المراوح باستمرار بأقصى سرعة.",
            "ارتفاع صرفية البنزين أو عدم اشتغال المراوح عند السخونة.",
          ),
        relatedFaultCodes = listOf("P0117", "P0118"),
      ),
      CarSensor(
        id = "iat_sensor",
        nameAr = "حساس حرارة الهواء الداخل",
        nameEn = "Intake Air Temperature Sensor (IAT)",
        codeShort = "IAT",
        category = SensorCategory.TEMP_PRESSURE,
        wireCount = 2,
        signalTypeAr = "مقاومة حرارية NTC (0.3V - 4.8V)",
        locationAr = "داخل خرطوم الهواء أو مدمج داخل حساس الـ MAF أو الـ MAP",
        functionAr = "يقيس حرارة الهواء الداخل لتعديل كثافة الوقود وتوقيت الشرارة ومنع الصفع.",
        pins =
          listOf(
            SensorPin(
              1,
              PinRole.SIGNAL,
              WireColorSpec(Color(0xFFA855F7), null, "بنفسجي / وردي"),
              "1.5V - 3.5V حسب حرارة الجو",
              "سلك إشارة 5V مقسومة عبر مقاومة حرارية",
            ),
            SensorPin(
              2,
              PinRole.GROUND,
              WireColorSpec(Color(0xFF475569), null, "رمادي / أسود"),
              "< 0.04V",
              "أرضي كمبيوتر المحرك",
            ),
          ),
        multimeterTestStepsAr =
          listOf(
            "افصل الفيشة وقس 5V على طرف الضفيرة الموجب.",
            "قس مقاومة الحساس: عند 25°C تكون ~2000Ω وتقل عند تسخينه بمجفف هواء.",
          ),
        symptomsAr =
          listOf(
            "أداء غير مستقر في الجو البارد أو الحار جداً.",
            "ظهور قراءة حرارة هواء -40°C في جهاز الفحص (دليل قطع السلك).",
          ),
        relatedFaultCodes = listOf("P0112", "P0113"),
      ),
      CarSensor(
        id = "knock_sensor",
        nameAr = "حساس الصفع / الطرق (النوك)",
        nameEn = "Knock Sensor (KS)",
        codeShort = "KS",
        category = SensorCategory.ENGINE_IGNITION,
        wireCount = 2,
        signalTypeAr = "بيزو كهربائي (يولد ملي فولت متردد عند الاهتزاز)",
        locationAr = "مثبت بمسامير على جانب أو منتصف كتلة المحرك (البلوك)",
        functionAr = "يلتقط اهتزازات الصفع (الأدفانس) ليؤخر الكمبيوتر توقيت الشرارة لحماية البساتم.",
        pins =
          listOf(
            SensorPin(
              1,
              PinRole.AC_POS,
              WireColorSpec(Color(0xFF06B6D4), null, "أزرق / أبيض"),
              "AC ملم فولت + تحيز 2.5V",
              "سلك إشارة الاهتزاز (مغطى بغلاف مانع للتشويش Shield)",
            ),
            SensorPin(
              2,
              PinRole.AC_NEG,
              WireColorSpec(Color(0xFF1E293B), null, "أسود / بني"),
              "أرضي محمي",
              "الطرف الثاني الراجع لوحدة التحكم",
            ),
          ),
        multimeterTestStepsAr =
          listOf(
            "قس المقاومة بين طرفي الحساس (للحساسات الحديثة ذات المقاومة المدمجة): غالباً ~560 kΩ (أو OL في البيزو الصافي).",
            "على وضع AC mV اطرق برفق قرب الحساس بمفتاح: يجب أن تقفز قراءة الفولت لحظياً.",
            "تأكد من شد مسمار الحساس بالعزم الصحيح (Torque) لأن الشد الزائد يتلفه.",
          ),
        symptomsAr =
          listOf(
            "سماع صوت طقطقة / صفع (لقلقة) عند التسارع.",
            "ثقل شديد في عزم السيارة لأن الكمبيوتر يؤخر الشرارة احتياطياً.",
          ),
        relatedFaultCodes = listOf("P0325", "P0327"),
      ),
      CarSensor(
        id = "frp_sensor",
        nameAr = "حساس ضغط مسطرة الوقود",
        nameEn = "Fuel Rail Pressure Sensor (FRP)",
        codeShort = "FRP",
        category = SensorCategory.AIR_FUEL,
        wireCount = 3,
        signalTypeAr = "جهد تناظري (0.5V - 4.5V)",
        locationAr = "مثبت على طرف مسطرة البخاخات (Fuel Rail)",
        functionAr = "يقيس ضغط البنزين الفعلي في المسطرة لتعديل نبضة طرمبة البنزين والضغط العالي GDI.",
        pins =
          listOf(
            SensorPin(
              1,
              PinRole.REF_5V,
              WireColorSpec(Color(0xFFF97316), null, "برتقالي / أحمر"),
              "5.00V",
              "تغذية مرجعية من الكمبيوتر",
            ),
            SensorPin(
              2,
              PinRole.SIGNAL,
              WireColorSpec(Color(0xFF22C55E), null, "أخضر"),
              "1.2V - 3.8V حسب الضغط",
              "إشارة ضغط الوقود نحو الكمبيوتر",
            ),
            SensorPin(
              3,
              PinRole.GROUND,
              WireColorSpec(Color(0xFF334155), null, "أسود / رمادي"),
              "< 0.04V",
              "أرضي الحساس",
            ),
          ),
        multimeterTestStepsAr =
          listOf(
            "تأكد من 5V على الطرف 1 والأرضي على الطرف 3.",
            "عند فتح السويتش ON وتشغيل الطرمبة الأولي يجب أن يرتفع جهد الإشارة من ~0.5V إلى ~2.0V.",
          ),
        symptomsAr =
          listOf(
            "تقطيع عند السرعات العالية أو صعوبة التشغيل.",
            "دخان أسود أو دخول المحرك وضع الحماية في محركات GDI.",
          ),
        relatedFaultCodes = listOf("P0190", "P0193"),
      ),
      CarSensor(
        id = "eop_sensor",
        nameAr = "حساس ضغط زيت المحرك (3 أسلاك)",
        nameEn = "Engine Oil Pressure Sensor (EOP)",
        codeShort = "EOP",
        category = SensorCategory.TEMP_PRESSURE,
        wireCount = 3,
        signalTypeAr = "جهد تناظري (0.5V - 4.5V)",
        locationAr = "أسفل كتلة المحرك قرب فلتر الزيت",
        functionAr = "يرسل قراءة ضغط الزيت الفعلية للكمبيوتر ولوحة العدادات للتحذير قبل تلف المحرك.",
        pins =
          listOf(
            SensorPin(
              1,
              PinRole.REF_5V,
              WireColorSpec(Color(0xFFF97316), null, "برتقالي / أصفر"),
              "5.00V",
              "تغذية 5 فولت مرجعية",
            ),
            SensorPin(
              2,
              PinRole.SIGNAL,
              WireColorSpec(Color(0xFF3B82F6), null, "أزرق"),
              "0.5V (مطفأ) ← 2.0V-4.0V (شغال)",
              "إشارة ضغط الزيت المتغيرة",
            ),
            SensorPin(
              3,
              PinRole.GROUND,
              WireColorSpec(Color(0xFF1E293B), null, "أسود"),
              "< 0.04V",
              "أرضي الحساس",
            ),
          ),
        multimeterTestStepsAr =
          listOf(
            "تأكد من وصول 5V على الطرف 1 والأرضي السليم على الطرف 3.",
            "المفروض أن يقرأ سلك الإشارة ~0.5V والمحرك متوقف ويرتفع فوق 1.8V فور دوران المحرك.",
          ),
        symptomsAr =
          listOf(
            "إضاءة لمبة الزيت الحمراء رغم امتلاء الزيت وسلامة الطرمبة.",
            "ظهور كود P0522 أو توقف نظام VVT عن العمل.",
          ),
        relatedFaultCodes = listOf("P0522"),
      ),
      CarSensor(
        id = "abs_wss",
        nameAr = "حساس سرعة العجلات (ABS نشط سلكين)",
        nameEn = "ABS Wheel Speed Sensor (Active Hall)",
        codeShort = "WSS",
        category = SensorCategory.CHASSIS_SPEED,
        wireCount = 2,
        signalTypeAr = "موجة تيار مربعة (7mA ↔ 14mA)",
        locationAr = "خلف هوب كل عجلة مواجهاً لرمان البلي الممغنط",
        functionAr = "يقيس سرعة دوران كل إطار على حدة لتشغيل مانع الانغلاق ABS والثبات الإلكتروني ESP.",
        pins =
          listOf(
            SensorPin(
              1,
              PinRole.POWER_12V,
              WireColorSpec(Color(0xFFEF4444), null, "أحمر / بني"),
              "10V - 12V (من وحدة ABS)",
              "تغذية الحساس النشط من كمبيوتر الـ ABS",
            ),
            SensorPin(
              2,
              PinRole.SIGNAL,
              WireColorSpec(Color(0xFF3B82F6), null, "أزرق / أسود"),
              "تيار نبضي راجع لوحدة ABS",
              "سلك الإشارة العائد لوحدة التحكم (لا يُفحص بالأوم كالحثّي)",
            ),
          ),
        multimeterTestStepsAr =
          listOf(
            "مهم: لا تفحص الحساس النشط (Active) بوضع الأوم لأن ذلك قد يتلفه؛ افحص الجهد على الضفيرة أولاً (يجب وجود ~11V-12V).",
            "في الحساسات الحثية القديمة (Inductive)، المقاومة السليمة بين الطرفين 800Ω إلى 2000Ω.",
          ),
        symptomsAr =
          listOf(
            "إضاءة لمبة ABS ومانع الانزلاق.",
            "توقف عداد السرعة في بعض السيارات أو اهتزاز دواسة الفرامل بلا داعٍ.",
          ),
        relatedFaultCodes = listOf("C0035", "P0500"),
      ),
      CarSensor(
        id = "vss_sensor",
        nameAr = "حساس سرعة السيارة (القير)",
        nameEn = "Vehicle Speed Sensor (VSS)",
        codeShort = "VSS",
        category = SensorCategory.CHASSIS_SPEED,
        wireCount = 3,
        signalTypeAr = "موجة مربعة متناسبة مع السرعة (0V - 5V/12V)",
        locationAr = "مثبت على جسم ناقل الحركة (القير) قرب عمود الخرج",
        functionAr = "يحسب سرعة السيارة الفعلية لتغذية عداد السرعة وتوقيت تبديلات القير.",
        pins =
          listOf(
            SensorPin(
              1,
              PinRole.POWER_12V,
              WireColorSpec(Color(0xFFEF4444), Color(0xFFFFFFFF), "أحمر / أبيض"),
              "12V (سويتش ON)",
              "تغذية موجبة من فيوز العدادات",
            ),
            SensorPin(
              2,
              PinRole.GROUND,
              WireColorSpec(Color(0xFF1E293B), null, "أسود"),
              "< 0.05V",
              "أرضي الهيكل / الكمبيوتر",
            ),
            SensorPin(
              3,
              PinRole.SIGNAL,
              WireColorSpec(Color(0xFFA855F7), Color(0xFFFFFFFF), "بنفسجي / أبيض"),
              "نبضات 0V ↔ 5V تتسارع مع العجلات",
              "خط إشارة السرعة إلى ECU والعدادات",
            ),
          ),
        multimeterTestStepsAr =
          listOf(
            "تأكد من وصول 12V على الطرف 1 والأرضي على الطرف 2.",
            "ارفع العجلات الأمامية ودور العجلة: قس تردد Hz أو الفولت على سلك الإشارة (3) للتأكد من تولد النبضات.",
          ),
        symptomsAr =
          listOf(
            "توقف عداد السرعة والكيلومترات عن العمل.",
            "تخبط أو تأخر في تبديلات الجير الأوتوماتيك.",
          ),
        relatedFaultCodes = listOf("P0500"),
      ),
    )
}
