package com.example.data.curriculum

import com.example.data.model.*
import com.example.ui.theme.*

internal val prospect2Lessons5To7Units: List<CurriculumUnit> = listOf(
    CurriculumUnit(
        id = 5,
        type = UnitType.LESSON,
        numberLabel = "درس ۵",
        titleEn = "My City",
        titleFa = "شهر من",
        themeFa = "معرفی شهر، جهت‌ها و اماکن شهری",
        functionEn = "Talking about a Place",
        functionFa = "معرفی موقعیت جغرافیایی شهرها و اماکن با Is there / Are there",
        pageRange = "صفحات ۴۲ تا ۴۷",
        accentColor = Lesson5Accent,
        subject = SubjectBook.ENGLISH_8,
        keyExpressions = listOf(
            ExpressionPair("Where is Isfahan? It’s in the center of Iran.", "اصفهان کجاست؟ در مرکز ایران است."),
            ExpressionPair("What’s Isfahan like? It’s a big city.", "اصفهان چطور شهری است؟ یک شهر بزرگ است."),
            ExpressionPair("Is there a metro system? Are there any museums?", "آیا مترو هست؟ آیا موزه‌ای وجود دارد؟")
        ),
        conversations = listOf(
            ConversationSection(
                id = "en_c5",
                titleEn = "Talking About Isfahan",
                titleFa = "مکالمه درس ۵: گفتگوی مرتضی و فانیندرا درباره اصفهان",
                contextFa = "مرتضی موقعیت، ویژگی‌ها و جاذبه‌های شهر اصفهان را توضیح می‌دهد.",
                bookPage = 42,
                lines = listOf(
                    ConversationLine("Phanindra", "Morteza, tell me about Isfahan. Where is it?", "مرتضی، درباره اصفهان برایم بگو. کجا قرار دارد؟"),
                    ConversationLine("Morteza", "Well, Isfahan’s an old city in the center of Iran.", "خب، اصفهان یک شهر قدیمی در مرکز ایران است."),
                    ConversationLine("Phanindra", "What’s it like?", "چطور شهری است؟"),
                    ConversationLine("Morteza", "It’s a big and clean city. It is very famous for its mosques and palaces.", "شهری بزرگ و تمیز است. به خاطر مساجد و کاخ‌هایش بسیار مشهور است."),
                    ConversationLine("Phanindra", "Are there any museums?", "آیا موزه‌ای هم وجود دارد؟"),
                    ConversationLine("Morteza", "Yes, some great ones.", "بله، چند موزه عالی دارد.")
                )
            )
        ),
        phonicsSpotlights = listOf(
            PhonicsSpotlight(
                id = "en_p5",
                lessonId = 5,
                pattern = "ph (/f/) · que (/k/) · th (/θ/)",
                ipaHint = "تلفظ ph، آخر mosque و جهت‌ها",
                explanationFa = "ترکیب ph صدای /f/ (مثل photo) و حروف آخر mosque (que) فقط صدای /k/ می‌دهد.",
                mistakeWarningFa = "در south و north زبان را بین دندان‌ها بگذارید (/θ/).",
                sampleWords = listOf(
                    PhonicsWord("photo", "عکس", "/ˈfəʊtəʊ/"),
                    PhonicsWord("mosque", "مسجد", "/mɒsk/"),
                    PhonicsWord("south", "جنوب", "/saʊθ/"),
                    PhonicsWord("north-west", "شمال غربی", "/ˌnɔːθˈwest/")
                )
            )
        ),
        grammarTopics = listOf(
            GrammarTopic(
                id = "en_g5",
                lessonId = 5,
                titleFa = "ساختار Is there / Are there و پرسش توصیفی What’s ... like?",
                titleEn = "There is / There are & Directions",
                stepByStepExplanationFa = listOf(
                    "گام ۱: برای موقعیت از in the + جهت + of استفاده کنید (center, north, south, east, west).",
                    "گام ۲: What’s Shiraz like? یعنی «شیراز چطور شهری است؟» و در پاسخ صفت می‌آوریم.",
                    "گام ۳: برای اسم مفرد Is there a...? و برای اسم جمع Are there any...? به کار می‌رود."
                ),
                formulaEn = "Is there a + singular?  |  Are there any + plural?  |  What’s + Place + like?",
                bookExamples = listOf(
                    ExpressionPair("Is there a metro system? Yes, there is.", "آیا مترو وجود دارد؟ بله، هست."),
                    ExpressionPair("Are there any museums? Yes, some great ones.", "آیا موزه‌ای هست؟ بله، چند تای عالی.")
                ),
                extraExamples = listOf(
                    ExpressionPair("Shiraz is in the south of Iran.", "شیراز در جنوب ایران است."),
                    ExpressionPair("Is there an airport in Tabriz? Yes, there is.", "آیا در تبریز فرودگاه هست؟ بله.")
                ),
                miniChecks = listOf(
                    GrammarMiniCheck(
                        id = "en_g5_mc1",
                        questionFa = "جای خالی را کامل کنید:",
                        promptEn = "___ there ___ parks in your city?",
                        options = listOf("Is / any", "Are / any"),
                        correctIndex = 1,
                        explanationRightFa = "آفرین! چون parks جمع است باید از Are there any استفاده کنیم.",
                        explanationWrongFa = "کلمه parks جمع است، پس باید با Are و any پرسش ساخت."
                    )
                )
            )
        ),
        exercises = listOf(
            BookExercise(
                id = "en_ex5_1",
                lessonId = 5,
                category = ExerciseCategory.COMPREHENSION,
                titleFa = "کارت معرفی شهر نجف (صفحه ۶۴ و ۹۲)",
                bookPage = 64,
                instructionFa = "شهر نجف بر اساس کارت‌های کتاب به چه چیزی مشهور است؟",
                questionEn = "Najaf is famous for its ___.",
                options = listOf("sunflower fields", "Holy Shrine", "metro system", "stadium"),
                correctAnswer = "Holy Shrine",
                stepHintsFa = listOf("در کارت صفحه ۶۴ جلوی Famous for آمده است.", "به معنی حرم مطهر است."),
                ruleTrickFa = "famous for = مشهور به خاطرِ ...",
                fullExplanationFa = "شهر نجف به خاطر حرم مطهر (Holy Shrine) مشهور است."
            )
        ),
        quizQuestions = listOf(
            QuizQuestion("en_q5_1", 5, "واژگان", "معادل «شمال غربی» کدام است؟", "Location of Maku", listOf("south-east", "north-west", "north-east", "south-west"), 1, "north (شمال) + west (غرب) = north-west."),
            QuizQuestion("en_q5_2", 5, "تلفظ", "حروف آخر کلمه mosque چگونه تلفظ می‌شود؟", "Ending of 'mosque'", listOf("/k/", "/kw/", "/s/", "/tʃ/"), 0, "حروف que در آخر mosque فقط صدای /k/ می‌دهند.")
        )
    ),

    CurriculumUnit(
        id = 6,
        type = UnitType.LESSON,
        numberLabel = "درس ۶",
        titleEn = "My Village",
        titleFa = "روستای من",
        themeFa = "طبیعت روستا، شغل مردم، فصل‌ها و آب‌وهوا",
        functionEn = "Place & Weather",
        functionFa = "توصیف روستا، فصل‌ها و پرسیدن وضعیت آب‌وهوا",
        pageRange = "صفحات ۴۸ تا ۵۳",
        accentColor = Lesson6Accent,
        subject = SubjectBook.ENGLISH_8,
        keyExpressions = listOf(
            ExpressionPair("What is Ghez-ghal’eh like? It’s a mountain village.", "قزقلعه چطور جایی است؟ روستای کوهستانی است."),
            ExpressionPair("What’s the weather like? It’s sunny / windy.", "هوا چطور است؟ آفتابی / بادی است."),
            ExpressionPair("Is there much rain in spring? Yes, there is.", "در بهار باران زیادی می‌بارد؟ بله.")
        ),
        conversations = listOf(
            ConversationSection(
                id = "en_c6",
                titleEn = "Ghez-ghal’eh Village",
                titleFa = "مکالمه درس ۶: گفتگوی سام و حمید درباره قزقلعه",
                contextFa = "حمید روستای کوهستانی قزقلعه در آذربایجان غربی را معرفی می‌کند.",
                bookPage = 48,
                lines = listOf(
                    ConversationLine("Sam", "Where is Ghez-ghal’eh?", "قزقلعه کجاست؟"),
                    ConversationLine("Hamid", "It’s a village in West Azarbaijan, near the city of Khoy.", "روستایی در آذربایجان غربی، نزدیک شهر خوی است."),
                    ConversationLine("Sam", "What’s it like?", "چطور جایی است؟"),
                    ConversationLine("Hamid", "It’s a mountain village. It’s famous for its sunflower fields.", "روستای کوهستانی است و به مزارع آفتابگردانش مشهور است."),
                    ConversationLine("Sam", "What’s the people’s job?", "شغل مردم چیست؟"),
                    ConversationLine("Hamid", "They work on farms and raise animals.", "در مزارع کار می‌کنند و حیوانات پرورش می‌دهند.")
                )
            )
        ),
        phonicsSpotlights = listOf(
            PhonicsSpotlight(
                id = "en_p6",
                lessonId = 6,
                pattern = "th (/ð/ vs /θ/) · fl · tr",
                ipaHint = "دو صدای متفاوت th",
                explanationFa = "th در there و they واک‌دار (/ð/) و در north، south و three بی‌واک (/θ/) است.",
                mistakeWarningFa = "th را با «س» یا «ز» معمولی اشتباه نگیرید.",
                sampleWords = listOf(
                    PhonicsWord("there", "آنجا", "/ðeər/"),
                    PhonicsWord("north", "شمال", "/nɔːθ/"),
                    PhonicsWord("flower", "گل", "/ˈflaʊər/"),
                    PhonicsWord("tree", "درخت", "/triː/")
                )
            )
        ),
        grammarTopics = listOf(
            GrammarTopic(
                id = "en_g6",
                lessonId = 6,
                titleFa = "پرسش آب‌وهوا، فصل‌ها (in + Season) و اسم‌های غیرقابل شمارش",
                titleEn = "Weather Questions, Seasons & Uncountable Nouns",
                stepByStepExplanationFa = listOf(
                    "گام ۱: قبل از نام هر چهار فصل همیشه in می‌آید: in spring / in winter.",
                    "گام ۲: باران (rain) و برف (snow) غیرقابل شمارش هستند؛ پس با Is there much می‌پرسیم.",
                    "گام ۳: از اسم‌های هواشناسی با پسوند -y صفت می‌سازیم: sun → sunny."
                ),
                formulaEn = "What’s the weather like? → It’s + Adj  |  Is there much rain/snow in + Season?",
                bookExamples = listOf(
                    ExpressionPair("Is it cold in winter? Yes, it is.", "آیا در زمستان سرد است؟ بله."),
                    ExpressionPair("Is there much rain in spring? Yes, there is.", "آیا در بهار باران زیادی هست؟ بله.")
                ),
                extraExamples = listOf(
                    ExpressionPair("What’s the weather like in Ahvaz? It’s very hot and dry.", "هوای اهواز چطور است؟ بسیار گرم و خشک است."),
                    ExpressionPair("It is snowy in winter.", "در زمستان هوا برفی است.")
                ),
                miniChecks = listOf(
                    GrammarMiniCheck(
                        id = "en_g6_mc1",
                        questionFa = "جمله را کامل کنید:",
                        promptEn = "___ there ___ snow in winter?",
                        options = listOf("Are / many", "Is / much"),
                        correctIndex = 1,
                        explanationRightFa = "آفرین! برف غیرقابل شمارش است و با Is there much می‌آید.",
                        explanationWrongFa = "برای rain و snow همیشه از Is there much استفاده می‌شود."
                    )
                )
            )
        ),
        exercises = listOf(
            BookExercise(
                id = "en_ex6_1",
                lessonId = 6,
                category = ExerciseCategory.COMPREHENSION,
                titleFa = "آب‌وهوای نطنز (صفحه ۹۳)",
                bookPage = 93,
                instructionFa = "بر اساس کارت B صفحه ۹۳، آب‌وهوای روستای نزدیک نطنز چگونه است؟",
                questionEn = "Weather near Natanz (Card B, p.93):",
                options = listOf("Wet and rainy", "Hot and Dry", "Cold and snowy", "Icy"),
                correctAnswer = "Hot and Dry",
                stepHintsFa = listOf("کارت صفحه ۹۳ را به یاد بیاورید.", "منطقه کویری مرکزی گرم و خشک است."),
                ruleTrickFa = "hot (داغ/گرم)، dry (خشک)، wet (مرطوب).",
                fullExplanationFa = "در کارت B صفحه ۹۳ آب‌وهوا Hot and Dry ثبت شده است."
            )
        ),
        quizQuestions = listOf(
            QuizQuestion("en_q6_1", 6, "آواشناسی", "در کدام کلمه صدای th شبیه به they (/ð/) است؟", "Voiced /ð/ sound", listOf("three", "thank", "there", "south"), 2, "کلمات there، this و they صدای /ð/ دارند."),
            QuizQuestion("en_q6_2", 6, "درک مطلب", "شغل مردم روستای قزقلعه چیست؟", "Ghez-ghal'eh occupation", listOf("Work in a metro", "Work on farms and raise animals", "Act in movies", "Work in a drugstore"), 1, "آن‌ها در مزارع کار می‌کنند و دام پرورش می‌دهند.")
        )
    ),

    CurriculumUnit(
        id = 7,
        type = UnitType.LESSON,
        numberLabel = "درس ۷",
        titleEn = "My Hobbies",
        titleFa = "سرگرمی‌های من",
        themeFa = "سرگرمی‌ها و فعالیت‌های اوقات فراغت",
        functionEn = "Hobbies & Free Time",
        functionFa = "صحبت درباره علایق، سرگرمی‌ها و اوقات فراغت با -ing",
        pageRange = "صفحات ۵۴ تا ۵۹",
        accentColor = Lesson7Accent,
        subject = SubjectBook.ENGLISH_8,
        keyExpressions = listOf(
            ExpressionPair("Do you have any hobbies? Yes, listening to the radio.", "سرگرمی داری؟ بله، گوش دادن به رادیو."),
            ExpressionPair("What’s your hobby? Playing tennis.", "سرگرمی‌ات چیست؟ تنیس بازی کردن."),
            ExpressionPair("What do you do in your free time? I usually go shopping.", "در اوقات فراغت چه می‌کنی؟ معمولاً خرید می‌روم.")
        ),
        conversations = listOf(
            ConversationSection(
                id = "en_c7",
                titleEn = "Hobbies & Free Time",
                titleFa = "مکالمه درس ۷: خانم امامی، زهرا و سمیرا",
                contextFa = "گفتگوی کلاسی درباره سرگرمی‌های مورد علاقه دانش‌آموزان و معلم",
                bookPage = 54,
                lines = listOf(
                    ConversationLine("Teacher", "Do you have any hobbies, Zahra?", "زهرا، سرگرمی‌ای داری؟"),
                    ConversationLine("Zahra", "Yes, I do. I watch movies as a hobby.", "بله، به عنوان سرگرمی فیلم تماشا می‌کنم."),
                    ConversationLine("Teacher", "How about you, Samira?", "تو چطور سمیرا؟"),
                    ConversationLine("Samira", "Well, I love reading books, magazines, and poems.", "من عاشق خواندن کتاب، مجله و شعر هستم."),
                    ConversationLine("Teacher", "I usually go to the gym in my free time.", "من معمولاً در اوقات فراغتم به باشگاه می‌روم.")
                )
            )
        ),
        phonicsSpotlights = listOf(
            PhonicsSpotlight(
                id = "en_p7",
                lessonId = 7,
                pattern = "-ing (silent g) · ow · ou",
                ipaHint = "حذف صدای /g/ در پایان -ing",
                explanationFa = "در پایان کلماتی مثل reading و playing صدای «گ» تلفظ نمی‌شود؛ انتهای آن خیشومی (/ŋ/) است.",
                mistakeWarningFa = "نگویید «ریدینگِ» با صدای گ!",
                sampleWords = listOf(
                    PhonicsWord("reading", "خواندن", "/ˈriːdɪŋ/"),
                    PhonicsWord("playing", "بازی کردن", "/ˈpleɪɪŋ/"),
                    PhonicsWord("browsing", "وب‌گردی", "/ˈbraʊzɪŋ/"),
                    PhonicsWord("mountain", "کوه", "/ˈmaʊntən/")
                )
            )
        ),
        grammarTopics = listOf(
            GrammarTopic(
                id = "en_g7",
                lessonId = 7,
                titleFa = "نام‌گذاری سرگرمی با Verb-ing و افعال enjoy / love / like",
                titleEn = "Gerunds (-ing) & Preferences",
                stepByStepExplanationFa = listOf(
                    "گام ۱: برای نام بردن سرگرمی از فعل + ing استفاده کنید: Listening to the radio.",
                    "گام ۲: بعد از enjoy همیشه فعل + ing می‌آید (هرگز to نمی‌گیرد).",
                    "گام ۳: قیدهای تکرار usually و sometimes را قبل از فعل اصلی بیاورید."
                ),
                formulaEn = "What’s your hobby? → Verb-ing  |  I enjoy / love + Verb-ing",
                bookExamples = listOf(
                    ExpressionPair("I enjoy searching the Web.", "من از جستجو در اینترنت لذت می‌برم."),
                    ExpressionPair("I usually go to the gym in my free time.", "معمولاً در اوقات فراغتم به باشگاه می‌روم.")
                ),
                extraExamples = listOf(
                    ExpressionPair("My grandfather enjoys working in the garden.", "پدربزرگم از باغبانی کردن لذت می‌برد."),
                    ExpressionPair("I go fishing with my dad.", "با پدرم به ماهیگیری می‌روم.")
                ),
                miniChecks = listOf(
                    GrammarMiniCheck(
                        id = "en_g7_mc1",
                        questionFa = "جمله را کامل کنید:",
                        promptEn = "Ali enjoys ___ computer games in his free time.",
                        options = listOf("to play", "playing"),
                        correctIndex = 1,
                        explanationRightFa = "عالی! بعد از enjoy همیشه V-ing می‌آید (playing).",
                        explanationWrongFa = "فعل enjoy هرگز to نمی‌گیرد و فقط شکل ingدار می‌پذیرد."
                    )
                )
            )
        ),
        exercises = listOf(
            BookExercise(
                id = "en_ex7_1",
                lessonId = 7,
                category = ExerciseCategory.TABLE_FILL,
                titleFa = "تمرین شنیداری درس ۷ (ص ۵۷ و ۵۸)",
                bookPage = 57,
                instructionFa = "بر اساس مکالمه صفحه ۵۷، سرگرمی ناهید (Nahid) چیست؟",
                questionEn = "Nahid’s hobby (p.57-58):",
                options = listOf("Watching movies", "Listening to the radio", "Horse riding", "Skiing"),
                correctAnswer = "Watching movies",
                stepHintsFa = listOf("در مکالمه ۱ گفته شد فیلم تماشا می‌کند.", "معادل انگلیسی تماشای فیلم."),
                ruleTrickFa = "به جدول صفحه ۵۸ کتاب دقت کنید: Nahid | Watching movies.",
                fullExplanationFa = "سرگرمی ناهید Watching movies (تماشای فیلم) است."
            )
        ),
        quizQuestions = listOf(
            QuizQuestion("en_q7_1", 7, "تلفظ", "نکته مهم صفحه ۵۷ درباره پایان -ing چیست؟", "Ending of reading / playing", listOf("صدای /g/ قوی دارد", "هیچ صدای /g/ تلفظ نمی‌شود", "حرف i خوانده نمی‌شود", "صدای /eɪ/ دارد"), 1, "در انتهای -ing صدای /g/ تلفظ نمی‌شود."),
            QuizQuestion("en_q7_2", 7, "درک مطلب", "خانم امامی در اوقات فراغت خود چه کار می‌کند؟", "Mrs. Emami's free time", listOf("Usually goes to the gym", "Watches movies", "Reads poems", "Plays computer games"), 0, "خانم امامی گفت معمولاً به باشگاه (gym) می‌رود.")
        )
    ),

    CurriculumUnit(
        id = 103,
        type = UnitType.REVIEW,
        numberLabel = "مرور ۳",
        titleEn = "Lessons 5–7 Review",
        titleFa = "جمع‌بندی درس‌های ۵، ۶ و ۷",
        themeFa = "مرور شهر، روستا، آب‌وهوا و سرگرمی‌ها",
        functionEn = "Final Book Review",
        functionFa = "جمع‌بندی نهایی کتاب انگلیسی پایه هشتم (صفحات ۶۰ تا ۶۳)",
        pageRange = "صفحات ۶۰ تا ۶۳",
        accentColor = ReviewAccent,
        subject = SubjectBook.ENGLISH_8,
        keyExpressions = listOf(
            ExpressionPair("It is famous for ... / There is / There are ...", "به خاطر ... مشهور است / وجود دارد"),
            ExpressionPair("What’s the weather like? / What’s your hobby?", "هوا چطور است؟ / سرگرمی‌ات چیست؟")
        ),
        conversations = listOf(
            ConversationSection(
                id = "en_r3",
                titleEn = "Final Check If (Lessons 5–7)",
                titleFa = "جمع‌بندی پایانی کتاب پراسپکت ۲",
                contextFa = "ارزیابی تسلط بر تمام مباحث نیم‌سال دوم کتاب",
                bookPage = 60,
                lines = listOf(
                    ConversationLine("Check 1", "Isfahan is in the center of Iran. There are many museums.", "می‌توانم شهر و روستا را معرفی کنم."),
                    ConversationLine("Check 2", "It is sunny in summer. My hobby is reading.", "می‌توانم درباره آب‌وهوا و سرگرمی‌ها صحبت کنم.")
                )
            )
        ),
        phonicsSpotlights = listOf(
            PhonicsSpotlight(
                id = "en_pr3",
                lessonId = 103,
                pattern = "th · ph · que · wh · fl · tr · ing · ow · ou",
                ipaHint = "۹ الگوی پایانی کتاب",
                explanationFa = "مرور ۹ الگوی املایی و تلفظی صفحه ۶۳ کتاب.",
                mistakeWarningFa = "آخر کلمات reading و playing صدای /g/ نگویید.",
                sampleWords = listOf(
                    PhonicsWord("mosque", "مسجد", "/mɒsk/"),
                    PhonicsWord("flower", "گل", "/ˈflaʊər/"),
                    PhonicsWord("reading", "مطالعه", "/ˈriːdɪŋ/"),
                    PhonicsWord("browsing", "وب‌گردی", "/ˈbraʊzɪŋ/")
                )
            )
        ),
        grammarTopics = emptyList(),
        exercises = listOf(
            BookExercise(
                id = "en_exr3",
                lessonId = 103,
                category = ExerciseCategory.REVIEW_CHECKLIST,
                titleFa = "خودارزیابی پایانی کتاب (ص ۶۲ و ۶۳)",
                bookPage = 62,
                instructionFa = "موقعیت شهری در «شمال شرقی» ایران (مثل مشهد) چیست؟",
                questionEn = "Location of Mashhad on the map of Iran:",
                options = listOf("north-west", "north-east", "south-west", "south-east"),
                correctAnswer = "north-east",
                stepHintsFa = listOf("شمال + شرق.", "north + east"),
                ruleTrickFa = "جهت عمودی (north/south) اول و افقی (east/west) دوم می‌آید.",
                fullExplanationFa = "north-east به معنی شمال شرقی است."
            )
        ),
        quizQuestions = listOf(
            QuizQuestion("en_qr3", 103, "آزمون جامع", "کدام گزینه از نظر تمام قواعد کتاب پراسپکت ۲ کاملاً صحیح است؟", "Final Book Check", listOf("I’m from Iranian.", "I’m Iranian, I’m good at swimming, and I ski in winter.", "Are there any museum?", "She have a headache."), 1, "ملیت بدون from، ساختار good at + ing و فصل با in کاملاً درست است.")
        )
    )
)
