package com.example.data.curriculum

import com.example.data.model.*
import com.example.ui.theme.*

internal val prospect2Lessons1To4Units: List<CurriculumUnit> = listOf(
    CurriculumUnit(
        id = 1,
        type = UnitType.LESSON,
        numberLabel = "درس ۱",
        titleEn = "My Nationality",
        titleFa = "ملیت من",
        themeFa = "معرفی کشورها و ملیت‌ها",
        functionEn = "Talking about Nationalities",
        functionFa = "معرفی افراد، پرسیدن و گفتن کشور و ملیت",
        pageRange = "صفحات ۱۲ تا ۱۷",
        accentColor = Lesson1Accent,
        subject = SubjectBook.ENGLISH_8,
        keyExpressions = listOf(
            ExpressionPair("Are you from Iran?", "آیا اهل ایران هستید؟"),
            ExpressionPair("Are you Iranian?", "آیا ایرانی هستید؟"),
            ExpressionPair("Yes, I am. / No, I’m not.", "بله، هستم. / نه، نیستم."),
            ExpressionPair("Where are you from? I’m from Iran.", "اهل کجایید؟ اهل ایران هستم.")
        ),
        conversations = listOf(
            ConversationSection(
                id = "en_c1",
                titleEn = "Introducing Sam",
                titleFa = "مکالمه درس ۱: معرفی سام به آقای چایچی",
                contextFa = "شایان پسرعموی خود «سام» را در کلاس درس معرفی می‌کند.",
                bookPage = 12,
                lines = listOf(
                    ConversationLine("Shayan", "Mr. Chaychi, this is my cousin Sam. He speaks French, English, and a little Persian.", "آقای چایچی، این پسرعموی من سام است. او فرانسوی، انگلیسی و کمی فارسی صحبت می‌کند."),
                    ConversationLine("Teacher", "Oh, nice to meet you, Sam.", "اوه، از آشنایی با شما خوشوقتم سام."),
                    ConversationLine("Sam", "Nice to meet you, too.", "من هم از آشنایی با شما خوشوقتم."),
                    ConversationLine("Teacher", "Are you from Iran?", "آیا اهل ایران هستید؟"),
                    ConversationLine("Sam", "Yes, I’m originally Iranian, but I live in France.", "بله، من اصالتاً ایرانی هستم، اما در فرانسه زندگی می‌کنم."),
                    ConversationLine("Teacher", "Welcome to our class. How do you like it in Iran?", "به کلاس ما خوش آمدی. ایران را چطور می‌بینی؟"),
                    ConversationLine("Sam", "Iran is great! I love it. It’s a beautiful country.", "ایران عالی است! دوستش دارم. کشور زیبایی است.")
                )
            )
        ),
        phonicsSpotlights = listOf(
            PhonicsSpotlight(
                id = "en_p1",
                lessonId = 1,
                pattern = "ch / sh / fr / sp / br",
                ipaHint = "/tʃ/ · /ʃ/ · خوشه‌های هم‌خوان",
                explanationFa = "ترکیب ch صدای «چ» (/tʃ/) و sh صدای «ش» (/ʃ/) می‌دهد. در خوشه‌های fr، sp، br بین دو حرف اول مصوت اضافه تلفظ نکنید.",
                mistakeWarningFa = "در تلفظ Spanish یا French صدای /e/ اضافه در اول یا بین حروف نگویید.",
                sampleWords = listOf(
                    PhonicsWord("chair", "صندلی", "/tʃeər/"),
                    PhonicsWord("peach", "هلو", "/piːtʃ/"),
                    PhonicsWord("shoes", "کفش‌ها", "/ʃuːz/"),
                    PhonicsWord("Spanish", "اسپانیایی", "/ˈspænɪʃ/")
                )
            )
        ),
        grammarTopics = listOf(
            GrammarTopic(
                id = "en_g1",
                lessonId = 1,
                titleFa = "تفاوت نام کشور (from + Country) و ملیت (Nationality)",
                titleEn = "Countries vs. Nationalities with am / is / are",
                stepByStepExplanationFa = listOf(
                    "گام ۱: برای فاعل فعل مناسب بگذارید (I am / He-She is / You-We-They are).",
                    "گام ۲: قبل از نام کشور حتماً from بیاورید: I am from Iran.",
                    "گام ۳: برای صفت ملیت هیچ‌وقت from نیاورید: I am Iranian.",
                    "گام ۴: برای پرسش «اهل کجاست؟» بگویید: Where is he from?"
                ),
                formulaEn = "Subject + am/is/are + from + Country  |  Subject + am/is/are + Nationality",
                bookExamples = listOf(
                    ExpressionPair("Are you from Iran? Yes, I am.", "آیا اهل ایران هستید؟ بله، هستم."),
                    ExpressionPair("She is British. / She is from England.", "او بریتانیایی است. / او اهل انگلستان است.")
                ),
                extraExamples = listOf(
                    ExpressionPair("Ali and Reza are from Iran. They are Iranian.", "علی و رضا اهل ایران هستند. آن‌ها ایرانی‌اند."),
                    ExpressionPair("Is Yuki from Japan? Yes, she is Japanese.", "آیا یوکی اهل ژاپن است؟ بله، او ژاپنی است.")
                ),
                miniChecks = listOf(
                    GrammarMiniCheck(
                        id = "en_g1_mc1",
                        questionFa = "کدام جمله از نظر گرامری کاملاً درست است؟",
                        promptEn = "Choose the grammatically correct sentence:",
                        options = listOf("She is from Spanish.", "She is from Spain."),
                        correctIndex = 1,
                        explanationRightFa = "آفرین! بعد از from نام کشور (Spain) آمده است.",
                        explanationWrongFa = "بعد از from باید نام کشور بیاید (Spain)، نه صفت ملیت (Spanish)."
                    )
                )
            )
        ),
        exercises = listOf(
            BookExercise(
                id = "en_ex1_1",
                lessonId = 1,
                category = ExerciseCategory.CROSSWORD,
                titleFa = "جدول کلمات متقاطع درس ۱",
                bookPage = 16,
                instructionFa = "کلمه انگلیسی مناسب برای «اهل کشور اسپانیا» را انتخاب کنید:",
                questionEn = "3. Down (p.16): From Spain → _ _ _ _ _ _ _",
                options = listOf("Spanish", "Spain", "French", "Chinese"),
                correctAnswer = "Spanish",
                stepHintsFa = listOf(
                    "وقتی کسی اهل Spain است، ملیت او چیست؟",
                    "با sp شروع و با sh تمام می‌شود."
                ),
                ruleTrickFa = "حرف i که در Spain هست در Spanish حذف می‌شود.",
                fullExplanationFa = "پاسخ Spanish (اسپانیایی) به معنی اهل کشور اسپانیاست."
            ),
            BookExercise(
                id = "en_ex1_2",
                lessonId = 1,
                category = ExerciseCategory.TABLE_FILL,
                titleFa = "تمرین شنیداری درس ۱ (فرانکو)",
                bookPage = 16,
                instructionFa = "بر اساس جمله Franco is from Spain ملیت او چیست؟",
                questionEn = "I am from Spain. I am ___.",
                options = listOf("Iranian", "Spanish", "British", "Brazilian"),
                correctAnswer = "Spanish",
                stepHintsFa = listOf("نام کشور در جمله Spain است.", "صفت ملیت بدون from می‌آید."),
                ruleTrickFa = "after from -> کشور؛ بدون from -> ملیت.",
                fullExplanationFa = "چون فرانکو اهل Spain است، ملیت او Spanish می‌شود."
            )
        ),
        quizQuestions = listOf(
            QuizQuestion("en_q1_1", 1, "واژگان", "معادل صحیح «اهل اسپانیا / اسپانیایی» کدام است؟", "Spain vs. Spanish", listOf("France / French", "Spain / Spanish", "China / Chinese", "Brazil / Brazilian"), 1, "Spain نام کشور اسپانیا و Spanish ملیت آن است."),
            QuizQuestion("en_q1_2", 1, "گرامر", "جای خالی را کامل کنید:", "Where ___ Mary from? — ___ from England.", listOf("are / She’s", "is / She’s", "is / He’s", "am / I’m"), 1, "برای Mary از is و ضمیر مؤنث She’s استفاده می‌کنیم."),
            QuizQuestion("en_q1_3", 1, "املا", "املای صحیح کلمه «کفش‌ها» کدام است؟", "How do you spell shoes?", listOf("S-H-O-O-S", "S-H-O-E-S", "C-H-O-E-S", "S-H-U-S"), 1, "املای صحیح S-H-O-E-S است.")
        )
    ),

    CurriculumUnit(
        id = 2,
        type = UnitType.LESSON,
        numberLabel = "درس ۲",
        titleEn = "My Week",
        titleFa = "هفته من",
        themeFa = "برنامه‌های روزانه و هفتگی",
        functionEn = "Talking about Daily Activities",
        functionFa = "صحبت درباره فعالیت‌های روزانه و روزهای هفته",
        pageRange = "صفحات ۱۸ تا ۲۳",
        accentColor = Lesson2Accent,
        subject = SubjectBook.ENGLISH_8,
        keyExpressions = listOf(
            ExpressionPair("What do you do in the mornings?", "صبح‌ها چه کار می‌کنی؟"),
            ExpressionPair("When do you study English? On Monday mornings.", "کی انگلیسی می‌خوانی؟ صبح‌های دوشنبه."),
            ExpressionPair("What days do you go shopping? Every Wednesday afternoon.", "چه روزهایی خرید می‌روی؟ هر چهارشنبه بعدازظهر.")
        ),
        conversations = listOf(
            ConversationSection(
                id = "en_c2",
                titleEn = "Reihaneh’s Weekly Schedule",
                titleFa = "مکالمه درس ۲: گفتگوی معلم و ریحانه",
                contextFa = "معلم از برنامه هفتگی ریحانه می‌پرسد تا به همکلاسی‌اش شیوا کمک کند.",
                bookPage = 18,
                lines = listOf(
                    ConversationLine("Teacher", "What do you do in the afternoons, Reihaneh?", "ریحانه، بعدازظهرها چه کار می‌کنی؟"),
                    ConversationLine("Reihaneh", "Well, I go to the gym on Sundays and Tuesdays.", "خب، یک‌شنبه‌ها و سه‌شنبه‌ها به باشگاه می‌روم."),
                    ConversationLine("Teacher", "How about Friday mornings?", "صبح‌های جمعه چطور؟"),
                    ConversationLine("Reihaneh", "I stay at home and relax. Why?", "در خانه می‌مانم و استراحت می‌کنم. چطور مگر؟"),
                    ConversationLine("Teacher", "She is not very good at English. Can you help her?", "او در انگلیسی خیلی خوب نیست. می‌توانی کمکش کنی؟"),
                    ConversationLine("Reihaneh", "Oh, sure. This Wednesday afternoon.", "اوه، حتماً. همین چهارشنبه بعدازظهر.")
                )
            )
        ),
        phonicsSpotlights = listOf(
            PhonicsSpotlight(
                id = "en_p2",
                lessonId = 2,
                pattern = "st / ee / ay",
                ipaHint = "بدون /e/ پیش از st",
                explanationFa = "پیش از st در اول کلماتی مثل study و start صدای /e/ اضافه نگویید. همچنین ee صدای کشیده /iː/ و ay صدای /eɪ/ دارد.",
                mistakeWarningFa = "نگویید «اِستادی»؛ مستقیماً با صدای «س» شروع کنید: study.",
                sampleWords = listOf(
                    PhonicsWord("study", "مطالعه کردن", "/ˈstʌdi/"),
                    PhonicsWord("week", "هفته", "/wiːk/"),
                    PhonicsWord("day", "روز", "/deɪ/"),
                    PhonicsWord("stay", "ماندن", "/steɪ/")
                )
            )
        ),
        grammarTopics = listOf(
            GrammarTopic(
                id = "en_g2",
                lessonId = 2,
                titleFa = "حروف اضافه زمان (in و on) برای روزها و بخش‌های روز",
                titleEn = "Time Prepositions (in vs. on) & Simple Present",
                stepByStepExplanationFa = listOf(
                    "گام ۱: برای بخش‌های شبانه‌روز به تنهایی از in the استفاده کنید: in the morning.",
                    "گام ۲: به محض آمدن نام روز هفته، حرف اضافه on می‌شود: on Monday mornings.",
                    "گام ۳: قبل از every (مثل Every weekday) هیچ حرف اضافه‌ای نیاورید."
                ),
                formulaEn = "in the morning / afternoon / evening  |  on + Day / on Friday mornings",
                bookExamples = listOf(
                    ExpressionPair("What do you do in the evenings? I study my lessons.", "عصرها چه کار می‌کنی؟ درس‌هایم را می‌خوانم."),
                    ExpressionPair("I go to the gym on Sundays and Tuesdays.", "یک‌شنبه‌ها و سه‌شنبه‌ها به باشگاه می‌روم.")
                ),
                extraExamples = listOf(
                    ExpressionPair("We climb a mountain on Friday mornings.", "ما صبح‌های جمعه کوهنوردی می‌کنیم."),
                    ExpressionPair("I go shopping every Wednesday afternoon.", "هر چهارشنبه بعدازظهر به خرید می‌روم.")
                ),
                miniChecks = listOf(
                    GrammarMiniCheck(
                        id = "en_g2_mc1",
                        questionFa = "حرف اضافه صحیح کدام است؟",
                        promptEn = "We visit our relatives ___ Thursday evenings.",
                        options = listOf("in", "on"),
                        correctIndex = 1,
                        explanationRightFa = "آفرین! چون نام روز (Thursday) آمده، حتی کنار evenings هم on می‌آید.",
                        explanationWrongFa = "وقتی نام روز هفته بیاید، همیشه از on استفاده می‌کنیم."
                    )
                )
            )
        ),
        exercises = listOf(
            BookExercise(
                id = "en_ex2_1",
                lessonId = 2,
                category = ExerciseCategory.TABLE_FILL,
                titleFa = "برنامه هفتگی و ساعت شبانه‌روز",
                bookPage = 20,
                instructionFa = "واژه انگلیسی مناسب برای «ساعت ۱۲ ظهر» را انتخاب کنید:",
                questionEn = "12:00 p.m. (middle of the day) is called ___.",
                options = listOf("midnight", "midday", "evening", "weekend"),
                correctAnswer = "midday",
                stepHintsFa = listOf("پیشوند mid- یعنی میانه.", "mid + day = میانه روز."),
                ruleTrickFa = "midday = ۱۲ ظهر و midnight = ۱۲ نیمه‌شب.",
                fullExplanationFa = "در نمودار صفحه ۲۰، ساعت ۱۲ ظهر midday / noon نام دارد."
            )
        ),
        quizQuestions = listOf(
            QuizQuestion("en_q2_1", 2, "واژگان", "روزهای پنج‌شنبه و جمعه در ایران چه نام دارند؟", "Thursday and Friday in Iran", listOf("weekdays", "weekend", "midday", "every day"), 1, "شنبه تا چهارشنبه weekdays و پنج‌شنبه و جمعه weekend است."),
            QuizQuestion("en_q2_2", 2, "گرامر", "کدام عبارت زمان درست نوشته شده است؟", "Choose the correct time phrase:", listOf("in Monday", "on the morning", "in the afternoon", "at Fridays"), 2, "برای بخش‌های روز بدون نام روز از in the استفاده می‌کنیم.")
        )
    ),

    CurriculumUnit(
        id = 101,
        type = UnitType.REVIEW,
        numberLabel = "مرور ۱",
        titleEn = "Lessons 1–2 Review",
        titleFa = "جمع‌بندی درس‌های ۱ و ۲",
        themeFa = "مرور ملیت‌ها و فعالیت‌های هفتگی",
        functionEn = "Review: Nationalities & Weekly Routines",
        functionFa = "خودارزیابی Check If صفحات ۲۴ و ۲۵ کتاب",
        pageRange = "صفحات ۲۴ و ۲۵",
        accentColor = ReviewAccent,
        subject = SubjectBook.ENGLISH_8,
        keyExpressions = listOf(
            ExpressionPair("I’m from Iran. / I am Iranian.", "اهل ایرانم. / ایرانی هستم."),
            ExpressionPair("I go to school in the morning. / on Tuesdays.", "صبح‌ها مدرسه می‌روم. / سه‌شنبه‌ها.")
        ),
        conversations = listOf(
            ConversationSection(
                id = "en_r1",
                titleEn = "Check If Checklist (Lessons 1–2)",
                titleFa = "مرور مهارت‌های درس ۱ و ۲",
                contextFa = "مرور سریع مکالمات و ساختارهای دو درس نخست",
                bookPage = 24,
                lines = listOf(
                    ConversationLine("Check 1", "I am from Iran. I am Iranian. Where are you from?", "می‌توانم ملیت خود و دیگران را بپرسم و بگویم."),
                    ConversationLine("Check 2", "I study in the evening and play sports on Tuesdays.", "می‌توانم برنامه هفتگی خود را بیان کنم.")
                )
            )
        ),
        phonicsSpotlights = listOf(
            PhonicsSpotlight(
                id = "en_pr1",
                lessonId = 101,
                pattern = "ch · sh · fr · sp · br · st · ee · ay",
                ipaHint = "۸ الگوی درس ۱ و ۲",
                explanationFa = "مرور ۸ نشانه آوایی و املایی صفحه ۲۵ کتاب.",
                mistakeWarningFa = "مراقب حذف صدای /e/ پیش از sp و st باشید.",
                sampleWords = listOf(
                    PhonicsWord("chair", "صندلی", "/tʃeər/"),
                    PhonicsWord("shoes", "کفش‌ها", "/ʃuːz/"),
                    PhonicsWord("study", "مطالعه", "/ˈstʌdi/"),
                    PhonicsWord("week", "هفته", "/wiːk/")
                )
            )
        ),
        grammarTopics = emptyList(),
        exercises = listOf(
            BookExercise(
                id = "en_exr1",
                lessonId = 101,
                category = ExerciseCategory.REVIEW_CHECKLIST,
                titleFa = "خودارزیابی صفحه ۲۵",
                bookPage = 25,
                instructionFa = "ملیت کشور برزیل را انتخاب کنید:",
                questionEn = "Country: Brazil → Nationality: ___",
                options = listOf("Brazil", "Brazilian", "British", "Spanish"),
                correctAnswer = "Brazilian",
                stepHintsFa = listOf("با افزودن پسوند -ian ساخته می‌شود.", "حرف بزرگ B یادتان نرود."),
                ruleTrickFa = "Iran → Iranian و Brazil → Brazilian.",
                fullExplanationFa = "ملیت کشور Brazil به شکل Brazilian است."
            )
        ),
        quizQuestions = listOf(
            QuizQuestion("en_qr1", 101, "جمع‌بندی", "کدام جفت جمله هر دو صحیح هستند؟", "Pick the completely correct pair:", listOf("I am from Iranian. / On morning.", "I am Iranian. / I go to school in the morning.", "Where you are from? / In Fridays.", "Are you France? / On every day."), 1, "ملیت بدون from و بخش روز با in the morning کاملاً درست است.")
        )
    ),

    CurriculumUnit(
        id = 3,
        type = UnitType.LESSON,
        numberLabel = "درس ۳",
        titleEn = "My Abilities",
        titleFa = "توانایی‌های من",
        themeFa = "مهارت‌ها و کارهایی که می‌توانیم انجام دهیم",
        functionEn = "Talking about Abilities",
        functionFa = "بیان توانایی با can و مهارت داشتن با good at",
        pageRange = "صفحات ۲۶ تا ۳۳",
        accentColor = Lesson3Accent,
        subject = SubjectBook.ENGLISH_8,
        keyExpressions = listOf(
            ExpressionPair("Are you good at drawing? Yes, I am.", "آیا در نقاشی مهارت داری؟ بله."),
            ExpressionPair("Can you ride a bicycle? Yes, I can.", "می‌توانی دوچرخه‌سواری کنی؟ بله."),
            ExpressionPair("Who can play tennis? Ali can.", "چه کسی می‌تواند تنیس بازی کند؟ علی می‌تواند.")
        ),
        conversations = listOf(
            ConversationSection(
                id = "en_c3",
                titleEn = "Drawing and Photography",
                titleFa = "مکالمه درس ۳: گفتگوی الهام و سارا",
                contextFa = "الهام و سارا درباره مهارت نقاشی و عکاسی خود گفتگو می‌کنند.",
                bookPage = 26,
                lines = listOf(
                    ConversationLine("Elham", "Wow! Your drawing is very good.", "واو! نقاشی تو خیلی خوب است."),
                    ConversationLine("Sara", "Thanks. Can you draw?", "ممنون. تو می‌توانی نقاشی بکشی؟"),
                    ConversationLine("Elham", "No, I’m not good at drawing. But I can take good photos.", "نه، در نقاشی خوب نیستم. اما می‌توانم عکس‌های خوبی بگیرم."),
                    ConversationLine("Sara", "Really? Can I see your photos?", "واقعاً؟ می‌توانم عکس‌هایت را ببینم؟"),
                    ConversationLine("Elham", "Why not? Come to my house this afternoon.", "چرا که نه؟ امروز بعدازظهر به خانه ما بیا.")
                )
            )
        ),
        phonicsSpotlights = listOf(
            PhonicsSpotlight(
                id = "en_p3",
                lessonId = 3,
                pattern = "oo (short /ʊ/ vs long /uː/) · pl · sw",
                ipaHint = "تفاوت صدای oo کوتاه و کشیده",
                explanationFa = "در football و cook صدای oo کوتاه (/ʊ/) و در afternoon و too کشیده (/uː/) است.",
                mistakeWarningFa = "قبل از play و swim صدای /e/ اضافه تلفظ نکنید.",
                sampleWords = listOf(
                    PhonicsWord("cook", "آشپزی", "/kʊk/"),
                    PhonicsWord("football", "فوتبال", "/ˈfʊtbɔːl/"),
                    PhonicsWord("afternoon", "بعدازظهر", "/ˌɑːftəˈnuːn/"),
                    PhonicsWord("swim", "شنا کردن", "/swɪm/")
                )
            )
        ),
        grammarTopics = listOf(
            GrammarTopic(
                id = "en_g3",
                lessonId = 3,
                titleFa = "بیان توانایی با can / can’t و ساختار good at + V-ing",
                titleEn = "can + Base Verb vs. be good at + Verb-ing",
                stepByStepExplanationFa = listOf(
                    "گام ۱: بعد از can همیشه فعل ساده می‌آید (بدون s و بدون ing): She can swim.",
                    "گام ۲: بعد از good at همیشه فعل + ing می‌آید: She is good at cooking.",
                    "گام ۳: برای پرسش فاعل از Who can + فعل ساده استفاده کنید."
                ),
                formulaEn = "Subject + can / can’t + Base Verb  |  Subject + am/is/are + good at + Verb-ing",
                bookExamples = listOf(
                    ExpressionPair("Can you ride a bicycle? Yes, I can.", "می‌توانی دوچرخه‌سواری کنی؟ بله."),
                    ExpressionPair("I’m not good at drawing.", "در نقاشی کشیدن مهارت ندارم.")
                ),
                extraExamples = listOf(
                    ExpressionPair("My father is good at fixing bicycles.", "پدرم در تعمیر دوچرخه مهارت دارد."),
                    ExpressionPair("They are good at playing volleyball.", "آن‌ها در والیبال مهارت دارند.")
                ),
                miniChecks = listOf(
                    GrammarMiniCheck(
                        id = "en_g3_mc1",
                        questionFa = "جمله را کامل کنید:",
                        promptEn = "Is your sister good at ___ a cake?",
                        options = listOf("make", "making"),
                        correctIndex = 1,
                        explanationRightFa = "آفرین! بعد از good at فعل باید ing بگیرد (making).",
                        explanationWrongFa = "فراموش نکنید بعد از good at همیشه V-ing می‌آید."
                    )
                )
            )
        ),
        exercises = listOf(
            BookExercise(
                id = "en_ex3_1",
                lessonId = 3,
                category = ExerciseCategory.SPELLING_CHECK,
                titleFa = "شکار صدای کوتاه oo (صفحه ۲۹)",
                bookPage = 29,
                instructionFa = "کدام کلمه مثل football صدای کوتاه oo (/ʊ/) دارد؟",
                questionEn = "Which word has the short /ʊ/ sound?",
                options = listOf("afternoon", "too", "cook", "zoo"),
                correctAnswer = "cook",
                stepHintsFa = listOf("کلمات ختم‌شونده به -ook کوتاه هستند.", "به معنی آشپزی کردن است."),
                ruleTrickFa = "book, cook, look, good همگی صدای کوتاه /ʊ/ دارند.",
                fullExplanationFa = "کلمه cook صدای کوتاه /ʊ/ دارد، در حالی که afternoon، too و zoo کشیده‌اند."
            )
        ),
        quizQuestions = listOf(
            QuizQuestion("en_q3_1", 3, "آواشناسی", "صدای oo در کدام کلمه کوتاه است؟", "Short /ʊ/ vowel sound", listOf("afternoon", "too", "cook", "zoo"), 2, "cook مانند football صدای کوتاه دارد."),
            QuizQuestion("en_q3_2", 3, "گرامر", "جای خالی را پر کنید:", "Who ___ swim well? — Parham ___.", listOf("is / is", "can / can", "are / can", "can / does"), 1, "پرسش با Who can پاسخ کوتاه با can می‌گیرد.")
        )
    ),

    CurriculumUnit(
        id = 4,
        type = UnitType.LESSON,
        numberLabel = "درس ۴",
        titleEn = "My Health",
        titleFa = "سلامتی من",
        themeFa = "مشکلات سلامتی و توصیه‌های پزشکی",
        functionEn = "Health Problems & Advice",
        functionFa = "پرسیدن حال بیمار، بیان درد و دادن توصیه",
        pageRange = "صفحات ۳۴ تا ۳۹",
        accentColor = Lesson4Accent,
        subject = SubjectBook.ENGLISH_8,
        keyExpressions = listOf(
            ExpressionPair("Are you OK? No, I have a headache.", "حالت خوب است؟ نه، سردرد دارم."),
            ExpressionPair("What’s wrong? / What’s the matter?", "مشکل چیست؟ / چه شده است؟"),
            ExpressionPair("You should see a doctor. / Why don’t you rest?", "باید به پزشک مراجعه کنی. / چرا استراحت نمی‌کنی؟")
        ),
        conversations = listOf(
            ConversationSection(
                id = "en_c4",
                titleEn = "Not Feeling Well",
                titleFa = "مکالمه درس ۴: دانش‌آموز بیمار در کلاس",
                contextFa = "معلم متوجه می‌شود دانش‌آموز سردرد و چشم‌درد دارد و به او توصیه می‌کند استراحت کند.",
                bookPage = 34,
                lines = listOf(
                    ConversationLine("Teacher", "Are you OK?", "حالت خوب است؟"),
                    ConversationLine("Student", "No, I’m not. I have a headache.", "نه، خوب نیستم. سردرد دارم."),
                    ConversationLine("Teacher", "Oh, you have sore eyes, too. You should go home and rest.", "اوه، چشم‌هایت هم درد می‌کند. باید به خانه بروی و استراحت کنی."),
                    ConversationLine("Student", "Yes, but we have one more class.", "بله، اما یک کلاس دیگر داریم."),
                    ConversationLine("Teacher", "Don’t worry. I’ll talk to your teacher.", "نگران نباش. با معلمت صحبت می‌کنم.")
                )
            )
        ),
        phonicsSpotlights = listOf(
            PhonicsSpotlight(
                id = "en_p4",
                lessonId = 4,
                pattern = "ache (/eɪk/) · ea (/e/)",
                ipaHint = "پسوند درد همیشه اِیک است",
                explanationFa = "پسوند ache در کلماتی مثل headache و toothache صدای /eɪk/ («اِیک») می‌دهد، نه «چ»!",
                mistakeWarningFa = "کلمه headache را با صدای «چ» نخوانید!",
                sampleWords = listOf(
                    PhonicsWord("headache", "سردرد", "/ˈhedeɪk/"),
                    PhonicsWord("toothache", "دندان‌درد", "/ˈtuːθeɪk/"),
                    PhonicsWord("backache", "کمردرد", "/ˈbækeɪk/"),
                    PhonicsWord("health", "سلامتی", "/helθ/")
                )
            )
        ),
        grammarTopics = listOf(
            GrammarTopic(
                id = "en_g4",
                lessonId = 4,
                titleFa = "بیان بیماری با have/has و توصیه با should / Why don’t you...?",
                titleEn = "Illness (have / has) & Giving Advice (should)",
                stepByStepExplanationFa = listOf(
                    "گام ۱: برای I/you/we/they از have و برای he/she از has استفاده کنید.",
                    "گام ۲: بعد از should و Why don’t you همیشه فعل ساده می‌آید (بدون to).",
                    "گام ۳: برای دندان‌درد یا بیماری می‌توانیم با جمله امری ساده هم توصیه کنیم: Go to the dentist."
                ),
                formulaEn = "He/She has + illness  |  You should + Base Verb  |  Why don’t you + Base Verb?",
                bookExamples = listOf(
                    ExpressionPair("He has a running nose.", "او آبریزش بینی دارد."),
                    ExpressionPair("You should see a doctor.", "باید به پزشک مراجعه کنی.")
                ),
                extraExamples = listOf(
                    ExpressionPair("Sara has an earache. She should rest.", "سارا گوش‌درد دارد. باید استراحت کند."),
                    ExpressionPair("Why don’t you drink warm water?", "چرا آب گرم نمی‌نوشی؟")
                ),
                miniChecks = listOf(
                    GrammarMiniCheck(
                        id = "en_g4_mc1",
                        questionFa = "جمله درست کدام است؟",
                        promptEn = "Reza ___ a backache. He ___ rest.",
                        options = listOf("have / should to", "has / should"),
                        correctIndex = 1,
                        explanationRightFa = "عالی! برای رضا has و بعد از should فعل ساده می‌آید.",
                        explanationWrongFa = "برای سوم شخص مفرد has و بعد از should فعل بدون to می‌آید."
                    )
                )
            )
        ),
        exercises = listOf(
            BookExercise(
                id = "en_ex4_1",
                lessonId = 4,
                category = ExerciseCategory.COMPREHENSION,
                titleFa = "انتخاب توصیه مناسب سلامتی (ص ۳۷)",
                bookPage = 37,
                instructionFa = "برای «دندان‌درد (toothache)» چه توصیه‌ای درست است؟",
                questionEn = "I have a toothache. What should I do?",
                options = listOf("Go to the dentist.", "Play football.", "Go to the library.", "Watch TV."),
                correctAnswer = "Go to the dentist.",
                stepHintsFa = listOf("toothache یعنی دندان‌درد.", "پزشک دندان‌پزشک dentist نام دارد."),
                ruleTrickFa = "toothache → dentist | sore throat → doctor.",
                fullExplanationFa = "بهترین توصیه برای دندان‌درد Go to the dentist است."
            )
        ),
        quizQuestions = listOf(
            QuizQuestion("en_q4_1", 4, "تلفظ", "بخش دوم کلمه stomachache چگونه تلفظ می‌شود؟", "Pronunciation of -ache", listOf("صدای /tʃ/ (چ)", "صدای /eɪk/ (اِیک)", "صدای /ʃ/ (ش)", "تلفظ نمی‌شود"), 1, "پسوند ache همیشه /eɪk/ تلفظ می‌شود."),
            QuizQuestion("en_q4_2", 4, "مکالمه", "کدام جمله برای پرسیدن «مشکل چیست؟» نیست؟", "Asking about a health problem", listOf("What’s wrong?", "What’s the matter?", "What’s the problem?", "What’s it famous for?"), 3, "What’s it famous for مربوط به معرفی شهر در درس ۵ است.")
        )
    ),

    CurriculumUnit(
        id = 102,
        type = UnitType.REVIEW,
        numberLabel = "مرور ۲",
        titleEn = "Lessons 3–4 Review",
        titleFa = "جمع‌بندی درس‌های ۳ و ۴",
        themeFa = "مرور توانایی‌ها و سلامتی",
        functionEn = "Review: Abilities & Health",
        functionFa = "خودارزیابی Check If صفحات ۴۰ و ۴۱ کتاب",
        pageRange = "صفحات ۴۰ و ۴۱",
        accentColor = ReviewAccent,
        subject = SubjectBook.ENGLISH_8,
        keyExpressions = listOf(
            ExpressionPair("I’m good at swimming. / I can ride a bicycle.", "در شنا مهارت دارم. / می‌توانم دوچرخه‌سواری کنم."),
            ExpressionPair("I have a toothache. You should rest.", "دندان‌درد دارم. باید استراحت کنی.")
        ),
        conversations = listOf(
            ConversationSection(
                id = "en_r2",
                titleEn = "Check If Checklist (Lessons 3–4)",
                titleFa = "مرور مهارت‌های درس ۳ و ۴",
                contextFa = "ارزیابی ترکیب توانایی‌ها و توصیه‌های سلامتی",
                bookPage = 40,
                lines = listOf(
                    ConversationLine("Check 1", "I am good at swimming. Who can play basketball?", "می‌توانم توانایی‌ها را بیان کنم و بپرسم."),
                    ConversationLine("Check 2", "I have a sore throat. Why don’t you see a doctor?", "می‌توانم درباره بیماری و توصیه صحبت کنم.")
                )
            )
        ),
        phonicsSpotlights = listOf(
            PhonicsSpotlight(
                id = "en_pr2",
                lessonId = 102,
                pattern = "oo · ll · pl · sw · ch · ea",
                ipaHint = "۶ الگوی درس ۳ و ۴",
                explanationFa = "مرور ۶ الگوی املایی و تلفظی صفحه ۴۱ کتاب.",
                mistakeWarningFa = "توجه کنید ch در chair صدای /tʃ/ و در headache صدای /k/ دارد.",
                sampleWords = listOf(
                    PhonicsWord("football", "فوتبال", "/ˈfʊtbɔːl/"),
                    PhonicsWord("play", "بازی", "/pleɪ/"),
                    PhonicsWord("swim", "شنا", "/swɪm/"),
                    PhonicsWord("health", "سلامتی", "/helθ/")
                )
            )
        ),
        grammarTopics = emptyList(),
        exercises = listOf(
            BookExercise(
                id = "en_exr2",
                lessonId = 102,
                category = ExerciseCategory.REVIEW_CHECKLIST,
                titleFa = "خودارزیابی صفحه ۴۱",
                bookPage = 41,
                instructionFa = "معادل انگلیسی «گوش‌درد» را انتخاب کنید:",
                questionEn = "English word for گوش‌درد:",
                options = listOf("headache", "earache", "backache", "toothache"),
                correctAnswer = "earache",
                stepHintsFa = listOf("ear به معنی گوش است.", "ear + ache"),
                ruleTrickFa = "نام عضو بدن + ache = درد آن عضو.",
                fullExplanationFa = "ear + ache = earache (گوش‌درد)."
            )
        ),
        quizQuestions = listOf(
            QuizQuestion("en_qr2", 102, "جمع‌بندی", "کدام گزینه از نظر گرامری کاملاً درست است؟", "Choose the correct sentence:", listOf("He can draws well.", "He is good at drawing, and he should rest.", "You should to see a doctor.", "She have a cold."), 1, "بعد از good at فعل + ing و بعد از should فعل ساده می‌آید.")
        )
    )
)
