package com.example.data

import com.example.model.AppLanguage
import com.example.model.BilingualText
import com.example.model.LessonTopic
import com.example.model.Subject

object CurriculumCatalog {

    private val allTopics: List<LessonTopic> = listOf(
        // BANGLA
        LessonTopic("bn_p1", Subject.BANGLA, 1, 5,
            BilingualText("Vowels, Consonants & Word Building", "স্বরবর্ণ, ব্যঞ্জনবর্ণ ও শব্দ গঠন"),
            BilingualText("Practice combining letters and vowel signs to read simple words.", "বর্ণ ও কার-চিহ্ন যুক্ত করে সহজ শব্দ পড়া ও লেখা।"),
            10),
        LessonTopic("bn_p2", Subject.BANGLA, 1, 5,
            BilingualText("Parts of Speech & Simple Sentences", "পদ প্রকরণ ও সহজ বাক্য গঠন"),
            BilingualText("Learn naming words, action words, and making clear sentences.", "বিশেষ্য, বিশেষণ ও ক্রিয়া চিনে সুন্দর বাক্য তৈরি।"),
            12),
        LessonTopic("bn_p3", Subject.BANGLA, 1, 5,
            BilingualText("Short Story & Paragraph Writing", "ছোট গল্প ও অনুচ্ছেদ রচনা"),
            BilingualText("Organize ideas clearly to write short paragraphs about everyday life.", "দৈনন্দিন বিষয় নিয়ে গুছিয়ে ছোট অনুচ্ছেদ লেখার কৌশল।"),
            15),
        LessonTopic("bn_j1", Subject.BANGLA, 6, 8,
            BilingualText("Sandhi & Word Formation", "সন্ধি ও শব্দ গঠন"),
            BilingualText("Understand how sounds join together smoothly in Bangla words.", "স্বরসন্ধি ও ব্যঞ্জনসন্ধির সহজ নিয়ম ও উদাহরণ।"),
            15),
        LessonTopic("bn_j2", Subject.BANGLA, 6, 8,
            BilingualText("Karok & Bibhokti Basics", "কারক ও বিভক্তির মূল ধারণা"),
            BilingualText("Identify the relationship between verbs and nouns in a sentence.", "বাক্যের ক্রিয়ার সাথে নামপদের সম্পর্ক চেনার সহজ উপায়।"),
            18),
        LessonTopic("bn_j3", Subject.BANGLA, 6, 8,
            BilingualText("Formal Letter & Summary Writing", "ভাবসম্প্রসারণ ও পত্র রচনা"),
            BilingualText("Structure personal letters, applications, and clear summaries.", "ব্যক্তিগত পত্র, আবেদনপত্র ও সারমর্ম লেখার নিয়ম।"),
            15),
        LessonTopic("bn_s1", Subject.BANGLA, 9, 10,
            BilingualText("Samas & Compound Words", "সমাস ও সমাসবদ্ধ পদ"),
            BilingualText("Master how multiple words unite into concise compound expressions.", "দ্বন্দ্ব, কর্মধারয়, তৎপুরুষ ও বহুব্রীহি সমাসের সহজ ব্যাখ্যা।"),
            20),
        LessonTopic("bn_s2", Subject.BANGLA, 9, 10,
            BilingualText("Voice & Sentence Transformation", "বাচ্য ও বাক্য রূপান্তর"),
            BilingualText("Convert simple, complex, and compound sentences cleanly.", "সরল, জটিল ও যৌগিক বাক্য পরিবর্তনের নিয়ম।"),
            20),
        LessonTopic("bn_s3", Subject.BANGLA, 9, 10,
            BilingualText("Essay Writing & Comprehension", "প্রবন্ধ রচনা ও বোধপরীক্ষণ"),
            BilingualText("Plan structured essays with strong introductions and conclusions.", "ভূমিকা, মূল আলোচনা ও উপসংহারসহ প্রবন্ধ লেখার পদ্ধতি।"),
            20),

        // ENGLISH
        LessonTopic("en_p1", Subject.ENGLISH, 1, 5,
            BilingualText("Nouns, Pronouns & Action Verbs", "বিশেষ্য, সর্বনাম ও ক্রিয়া (Parts of Speech)"),
            BilingualText("Recognize naming words and action words in everyday English.", "ইংরেজি বাক্যে Noun, Pronoun এবং Verb চেনার সহজ উপায়।"),
            10),
        LessonTopic("en_p2", Subject.ENGLISH, 1, 5,
            BilingualText("Present, Past & Future Tenses", "বর্তমান, অতীত ও ভবিষ্যৎ কাল (Tense)"),
            BilingualText("Talk about what happens today, yesterday, and tomorrow.", "সহজ উদাহরণের মাধ্যমে ইংরেজি Tense ব্যবহার করা।"),
            12),
        LessonTopic("en_p3", Subject.ENGLISH, 1, 5,
            BilingualText("Everyday Dialogues & Vocabulary", "দৈনন্দিন কথোপকথন ও শব্দভাণ্ডার"),
            BilingualText("Greet friends, ask polite questions, and describe daily routines.", "ভদ্রভাবে কথা বলা ও নতুন ইংরেজি শব্দ শেখা।"),
            12),
        LessonTopic("en_j1", Subject.ENGLISH, 6, 8,
            BilingualText("Articles, Prepositions & Conjunctions", "Article, Preposition ও Conjunction"),
            BilingualText("Use a/an/the and connecting words accurately in sentences.", "বাক্যে সঠিক Article ও Preposition বসানোর নিয়ম।"),
            15),
        LessonTopic("en_j2", Subject.ENGLISH, 6, 8,
            BilingualText("Active & Passive Voice", "Active ও Passive Voice পরিবর্তন"),
            BilingualText("Transform active sentences to passive across common tenses.", "সহজ ধাপে Active থেকে Passive Voice করার কৌশল।"),
            18),
        LessonTopic("en_j3", Subject.ENGLISH, 6, 8,
            BilingualText("Reading Comprehension & Paragraph", "প্যাসেজ বোঝা ও Paragraph লেখা"),
            BilingualText("Find main ideas in passages and write clear topic sentences.", "প্যাসেজ পড়ে উত্তর বের করা ও গুছিয়ে Paragraph লেখা।"),
            15),
        LessonTopic("en_s1", Subject.ENGLISH, 9, 10,
            BilingualText("Direct & Indirect Speech (Narration)", "Direct ও Indirect Speech (Narration)"),
            BilingualText("Report statements, questions, and requests accurately.", "বক্তার উক্তি প্রত্যক্ষ থেকে পরোক্ষভাবে লেখার নিয়ম।"),
            20),
        LessonTopic("en_s2", Subject.ENGLISH, 9, 10,
            BilingualText("Conditionals & Clauses", "Conditional ও Clause এর ব্যবহার"),
            BilingualText("Build fluent complex sentences using if-clauses and modifiers.", "বিভিন্ন ধরনের Conditional বাক্য ও Clause গঠন।"),
            20),
        LessonTopic("en_s3", Subject.ENGLISH, 9, 10,
            BilingualText("Formal Emails, Reports & Essays", "আনুষ্ঠানিক ইমেইল, রিপোর্ট ও রচনা"),
            BilingualText("Write structured compositions with cohesive linking phrases.", "সঠিক কাঠামো মেনে ইমেইল, রিপোর্ট ও Essay লেখা।"),
            20),

        // MATHEMATICS
        LessonTopic("ma_p1", Subject.MATHEMATICS, 1, 5,
            BilingualText("Addition, Subtraction & Place Value", "যোগ, বিয়োগ ও স্থানীয় মান"),
            BilingualText("Build number sense with carrying, borrowing, and word problems.", "স্থানীয় মান বুঝে হাতে রেখে যোগ-বিয়োগ ও কথার অঙ্ক।"),
            12),
        LessonTopic("ma_p2", Subject.MATHEMATICS, 1, 5,
            BilingualText("Multiplication Tables & Division", "গুণ, ভাগ ও নামতা অনুশীলন"),
            BilingualText("Solve sharing and grouping puzzles step by step.", "সহজ কৌশলে গুণ-ভাগ ও দৈনন্দিন হিসাব।"),
            15),
        LessonTopic("ma_p3", Subject.MATHEMATICS, 1, 5,
            BilingualText("Fractions, Time & Basic Shapes", "ভগ্নাংশ, সময় ও জ্যামিতিক আকার"),
            BilingualText("Understand halves, quarters, triangles, squares, and clocks.", "ভগ্নাংশের ধারণা ও ত্রিভুজ, বর্গ, বৃত্ত চেনা।"),
            15),
        LessonTopic("ma_j1", Subject.MATHEMATICS, 6, 8,
            BilingualText("Ratios, Percentages & Unitary Method", "অনুপাত, শতকরা ও ঐকিক নিয়ম"),
            BilingualText("Solve real-life shopping, discount, and proportion problems.", "শতকরা, লাভ-ক্ষতি ও ঐকিক নিয়মের সহজ সমাধান।"),
            18),
        LessonTopic("ma_j2", Subject.MATHEMATICS, 6, 8,
            BilingualText("Algebraic Expressions & Linear Equations", "বীজগণিতীয় রাশি ও সরল সমীকরণ"),
            BilingualText("Work with variables, simplify terms, and solve for x.", "চলক ব্যবহার করে সরল সমীকরণ সমাধানের ধাপ।"),
            20),
        LessonTopic("ma_j3", Subject.MATHEMATICS, 6, 8,
            BilingualText("Angles, Triangles & Area", "কোণ, ত্রিভুজ ও ক্ষেত্রফল"),
            BilingualText("Calculate perimeters, areas, and angle sums with clear diagrams.", "পরিসীমা, ক্ষেত্রফল ও ত্রিভুজের কোণের বৈশিষ্ট্য।"),
            18),
        LessonTopic("ma_s1", Subject.MATHEMATICS, 9, 10,
            BilingualText("Quadratic Equations & Factorization", "দ্বিঘাত সমীকরণ ও উৎপাদকে বিশ্লেষণ"),
            BilingualText("Factor polynomials and apply algebraic identities smoothly.", "বীজগণিতীয় সূত্র ব্যবহার করে উৎপাদক ও সমাধান।"),
            22),
        LessonTopic("ma_s2", Subject.MATHEMATICS, 9, 10,
            BilingualText("Trigonometry Basics (sin, cos, tan)", "ত্রিকোণমিতির মূল ধারণা"),
            BilingualText("Explore right-triangle ratios and simple height-distance problems.", "সমকোণী ত্রিভুজের অনুপাত ও দূরত্ব-উচ্চতা নির্ণয়।"),
            22),
        LessonTopic("ma_s3", Subject.MATHEMATICS, 9, 10,
            BilingualText("Sets, Functions & Statistics", "সেট, ফাংশন ও পরিসংখ্যান"),
            BilingualText("Calculate mean, median, mode, and work with set operations.", "গড়, মধ্যক, প্রচুরক ও সেটের মৌলিক ধারণা।"),
            20),

        // SCIENCE
        LessonTopic("sc_p1", Subject.SCIENCE, 1, 5,
            BilingualText("Living Things, Plants & Animals", "জীবজগৎ, উদ্ভিদ ও প্রাণী"),
            BilingualText("Discover how plants grow and how animals adapt to habitats.", "উদ্ভিদের বৃদ্ধি, খাদ্য তৈরি ও প্রাণীর বাসস্থান।"),
            12),
        LessonTopic("sc_p2", Subject.SCIENCE, 1, 5,
            BilingualText("Water Cycle, Air & Weather", "পানি চক্র, বায়ু ও আবহাওয়া"),
            BilingualText("Learn how clouds form, why it rains, and how to save water.", "মেঘ ও বৃষ্টি হওয়ার প্রক্রিয়া এবং বিশুদ্ধ পানির গুরুত্ব।"),
            12),
        LessonTopic("sc_p3", Subject.SCIENCE, 1, 5,
            BilingualText("Healthy Food & Our Solar System", "সুষম খাদ্য ও সৌরজগৎ"),
            BilingualText("Explore vitamins for energy and planets orbiting the Sun.", "পুষ্টিকর খাবার এবং সূর্য ও গ্রহগুলোর পরিচয়।"),
            15),
        LessonTopic("sc_j1", Subject.SCIENCE, 6, 8,
            BilingualText("Cells & Photosynthesis", "কোষ ও সালোকসংশ্লেষণ"),
            BilingualText("Understand the building blocks of life and how leaves make food.", "উদ্ভিদ ও প্রাণী কোষ এবং আলো থেকে খাদ্য তৈরির প্রক্রিয়া।"),
            16),
        LessonTopic("sc_j2", Subject.SCIENCE, 6, 8,
            BilingualText("Light, Sound & Simple Machines", "আলো, শব্দ ও সরল যন্ত্র"),
            BilingualText("See how reflection, vibration, levers, and pulleys work.", "আলোর প্রতিফলন, শব্দের কম্পন এবং লিভার ও কপিকল।"),
            18),
        LessonTopic("sc_j3", Subject.SCIENCE, 6, 8,
            BilingualText("Atoms, Mixtures & Chemical Changes", "পরমাণু, মিশ্রণ ও রাসায়নিক পরিবর্তন"),
            BilingualText("Distinguish physical changes from chemical reactions in daily life.", "ভৌত ও রাসায়নিক পরিবর্তনের সহজ পার্থক্য।"),
            18),
        LessonTopic("sc_s1", Subject.SCIENCE, 9, 10,
            BilingualText("Force, Motion & Newton's Laws", "বল, গতি ও নিউটনের সূত্র"),
            BilingualText("Analyze speed, acceleration, inertia, and momentum with examples.", "বেগ, ত্বরণ, জড়তা ও নিউটনের গতির তিনটি সূত্র।"),
            22),
        LessonTopic("sc_s2", Subject.SCIENCE, 9, 10,
            BilingualText("Periodic Table, Acids & Bases", "পর্যায় সারণি, এসিড ও ক্ষার"),
            BilingualText("Understand elements, pH scale, and neutralization reactions.", "মৌলের ধর্ম, pH স্কেল এবং প্রশমন বিক্রিয়া।"),
            22),
        LessonTopic("sc_s3", Subject.SCIENCE, 9, 10,
            BilingualText("Human Body Systems & Genetics", "মানবদেহের তন্ত্র ও বংশগতি"),
            BilingualText("Study circulation, respiration, DNA, and ecosystem balance.", "রক্ত সংবহন, শ্বসনতন্ত্র ও পরিবেশের ভারসাম্য।"),
            20),

        // BANGLADESH & GLOBAL STUDIES
        LessonTopic("bgs_p1", Subject.BGS, 1, 5,
            BilingualText("Our Family, School & Community", "আমাদের পরিবার, বিদ্যালয় ও সমাজ"),
            BilingualText("Learn teamwork, respect for neighbors, and caring for our surroundings.", "পরিবার ও সমাজে সহযোগিতা এবং পরিবেশ পরিচ্ছন্ন রাখা।"),
            10),
        LessonTopic("bgs_p2", Subject.BGS, 1, 5,
            BilingualText("Rivers, Seasons & Culture of Bangladesh", "বাংলাদেশের নদ-নদী, ষড়ঋতু ও সংস্কৃতি"),
            BilingualText("Celebrate our six seasons, festivals, and fertile river plains.", "ছয় ঋতুর সৌন্দর্য, ঐতিহ্যবাহী উৎসব ও নদ-নদীর ভূমিকা।"),
            12),
        LessonTopic("bgs_j1", Subject.BGS, 6, 8,
            BilingualText("Geography, Climate & Disaster Safety", "ভূগোল, জলবায়ু ও দুর্যোগ মোকাবিলা"),
            BilingualText("Understand climate patterns, floods, cyclones, and preparedness.", "জলবায়ু পরিবর্তন ও প্রাকৃতিক দুর্যোগে করণীয়।"),
            16),
        LessonTopic("bgs_j2", Subject.BGS, 6, 8,
            BilingualText("History, Heritage & Citizenship", "ইতিহাস, ঐতিহ্য ও সুনাগরিকত্ব"),
            BilingualText("Explore historical landmarks, civic duties, and community rights.", "ঐতিহাসিক নিদর্শন এবং একজন সুনাগরিকের দায়িত্ব।"),
            18),
        LessonTopic("bgs_s1", Subject.BGS, 9, 10,
            BilingualText("Economy, Agriculture & Development", "অর্থনীতি, কৃষি ও উন্নয়ন"),
            BilingualText("Learn how resources, trade, and education shape national progress.", "সম্পদ ব্যবস্থাপনা, কৃষি ও টেকসই উন্নয়নের ধারণা।"),
            20),
        LessonTopic("bgs_s2", Subject.BGS, 9, 10,
            BilingualText("Global Cooperation & Sustainable Goals", "বৈশ্বিক সহযোগিতা ও টেকসই উন্নয়ন"),
            BilingualText("Understand international organizations, peace, and climate action.", "আন্তর্জাতিক সংস্থা ও বিশ্ব শান্তিতে সহযোগিতা।"),
            20),

        // ICT
        LessonTopic("ict_p1", Subject.ICT, 1, 5,
            BilingualText("Parts of a Computer & Digital Devices", "কম্পিউটারের অংশ ও ডিজিটাল যন্ত্র"),
            BilingualText("Identify input, output, keyboard, mouse, and safe screen habits.", "ইনপুট ও আউটপুট ডিভাইস এবং নিরাপদে কম্পিউটার ব্যবহার।"),
            10),
        LessonTopic("ict_p2", Subject.ICT, 1, 5,
            BilingualText("Staying Safe Online", "ইন্টারনেটে নিরাপদ থাকার নিয়ম"),
            BilingualText("Protect privacy, be kind online, and ask trusted adults for help.", "পাসওয়ার্ড সুরক্ষা ও নিরাপদ ইন্টারনেট ব্যবহারের অভ্যাস।"),
            10),
        LessonTopic("ict_j1", Subject.ICT, 6, 8,
            BilingualText("Word Processing & Spreadsheets", "ওয়ার্ড প্রসেসিং ও স্প্রেডশিট"),
            BilingualText("Format documents, organize tables, and create simple formulas.", "ডকুমেন্ট সাজানো ও স্প্রেডশিটে সহজ হিসাব করা।"),
            15),
        LessonTopic("ict_j2", Subject.ICT, 6, 8,
            BilingualText("Internet, Networks & Cyber Ethics", "ইন্টারনেট, নেটওয়ার্ক ও সাইবার নৈতিকতা"),
            BilingualText("Understand how websites work and how to spot misinformation.", "নেটওয়ার্কের কাজ এবং তথ্য যাচাইয়ের পদ্ধতি।"),
            16),
        LessonTopic("ict_s1", Subject.ICT, 9, 10,
            BilingualText("Binary Numbers & Logic Concepts", "বাইনারি সংখ্যা ও লজিক ধারণা"),
            BilingualText("Learn how computers represent data with 0s and 1s.", "০ এবং ১ দিয়ে কম্পিউটার কীভাবে তথ্য প্রক্রিয়াকরণ করে।"),
            20),
        LessonTopic("ict_s2", Subject.ICT, 9, 10,
            BilingualText("Algorithms, Flowcharts & Web Basics", "অ্যালগরিদম, ফ্লোচার্ট ও ওয়েব পরিচিতি"),
            BilingualText("Design step-by-step problem solutions and understand HTML structure.", "ধাপে ধাপে সমস্যা সমাধান ও ওয়েবপেজের মূল কাঠামো।"),
            20),

        // RELIGION & MORAL EDUCATION
        LessonTopic("rm_p1", Subject.RELIGION_MORAL, 1, 5,
            BilingualText("Honesty, Kindness & Truthfulness", "সততা, দয়া ও সত্যবাদিতা"),
            BilingualText("Practice speaking the truth, sharing, and helping those in need.", "সত্য কথা বলা, অন্যকে সাহায্য করা ও বিনয়ী আচরণ।"),
            10),
        LessonTopic("rm_p2", Subject.RELIGION_MORAL, 1, 5,
            BilingualText("Respecting Parents, Teachers & Nature", "মা-বাবা, শিক্ষক ও প্রকৃতির প্রতি শ্রদ্ধা"),
            BilingualText("Learn daily good manners and gratitude at home and school.", "বড়দের সম্মান করা এবং সুন্দর আচরণ চর্চা।"),
            10),
        LessonTopic("rm_j1", Subject.RELIGION_MORAL, 6, 8,
            BilingualText("Empathy, Harmony & Forgiveness", "সহমর্মিতা, সম্প্রীতি ও ক্ষমাশীলতা"),
            BilingualText("Build peaceful friendships and respect people of all backgrounds.", "সবার সাথে মিলেমিশে থাকা ও পরমতসহিষ্ণুতা।"),
            15),
        LessonTopic("rm_j2", Subject.RELIGION_MORAL, 6, 8,
            BilingualText("Discipline, Charity & Self-Control", "শৃঙ্খলা, দানশীলতা ও আত্মসংযম"),
            BilingualText("Develop strong character habits and responsible choices.", "নিয়মানুবর্তিতা ও ভালো অভ্যাসের মাধ্যমে চরিত্রগঠন।"),
            15),
        LessonTopic("rm_s1", Subject.RELIGION_MORAL, 9, 10,
            BilingualText("Ethics, Justice & Social Responsibility", "নৈতিকতা, ন্যায়বিচার ও সামাজিক দায়বদ্ধতা"),
            BilingualText("Apply moral principles to community service and ethical dilemmas.", "ন্যায়পরায়ণতা ও সমাজকল্যাণে তরুণদের ভূমিকা।"),
            18),
        LessonTopic("rm_s2", Subject.RELIGION_MORAL, 9, 10,
            BilingualText("Universal Human Values & Peace", "সর্বজনীন মানবিক মূল্যবোধ ও শান্তি"),
            BilingualText("Reflect on compassion, integrity, and harmony in a diverse world.", "মানবতা, সহনশীলতা ও বিশ্ব শান্তির আদর্শ।"),
            18)
    )

    fun topicsFor(classLevel: Int, subject: Subject): List<LessonTopic> {
        val exact = allTopics.filter { it.subject == subject && classLevel in it.minClass..it.maxClass }
        return exact.ifEmpty { allTopics.filter { it.subject == subject }.take(3) }
    }

    fun allTopicsForClass(classLevel: Int): List<LessonTopic> {
        return allTopics.filter { classLevel in it.minClass..it.maxClass }
    }

    fun findTopicById(id: String): LessonTopic? = allTopics.firstOrNull { it.id == id }

    fun starterQuestions(subject: Subject, classLevel: Int, language: AppLanguage): List<String> {
        val isPrimary = classLevel <= 5
        val isJunior = classLevel in 6..8
        return when (subject) {
            Subject.BANGLA -> if (language == AppLanguage.BENGALI) {
                when {
                    isPrimary -> listOf("বিশেষ্য ও ক্রিয়া পদ উদাহরণসহ বোঝাও", "বাক্য গঠনের সহজ নিয়ম কী?", "স্বরবর্ণ ও ব্যঞ্জনবর্ণের পার্থক্য কী?")
                    isJunior -> listOf("সন্ধি কাকে বলে? সহজ উদাহরণ দাও", "কারক চেনার সহজ উপায় কী?", "ভাবসম্প্রসারণ কীভাবে সুন্দর করে লিখব?")
                    else -> listOf("সমাস কাকে বলে ও প্রধান প্রকারভেদ বোঝাও", "সরল থেকে জটিল বাক্য রূপান্তরের নিয়ম কী?", "প্রবন্ধ রচনার ভালো কাঠামো কেমন হওয়া উচিত?")
                }
            } else {
                when {
                    isPrimary -> listOf("Explain Bangla nouns and verbs with simple examples", "How do vowel signs (kar) work in Bangla?", "Help me write 5 simple Bangla sentences")
                    isJunior -> listOf("Explain Bangla Sandhi with easy examples", "How can I identify Karok in a Bangla sentence?", "Tips for writing a clean Bangla letter")
                    else -> listOf("Explain the main types of Bangla Samas step by step", "How to transform simple sentences to complex in Bangla?", "How to structure a great Bangla essay?")
                }
            }
            Subject.ENGLISH -> if (language == AppLanguage.BENGALI) {
                when {
                    isPrimary -> listOf("Present ও Past Tense সহজ উদাহরণসহ বোঝাও", "A, An, The কোথায় বসে?", "দৈনন্দিন রুটিন নিয়ে ৫টি ইংরেজি বাক্য শেখাও")
                    isJunior -> listOf("Active থেকে Passive Voice করার সহজ নিয়ম কী?", "In, On, At Preposition এর পার্থক্য বোঝাও", "ভালো Paragraph লেখার কৌশল কী?")
                    else -> listOf("Direct থেকে Indirect Speech পরিবর্তনের ধাপগুলো বোঝাও", "Conditional sentences উদাহরণসহ ব্যাখ্যা করো", "আনুষ্ঠানিক ইংরেজি ইমেইল কীভাবে লিখব?")
                }
            } else {
                when {
                    isPrimary -> listOf("Explain Present and Past Tense with fun examples", "When do we use a, an, and the?", "Teach me 5 useful everyday English sentences")
                    isJunior -> listOf("How do I change Active voice to Passive voice?", "Explain prepositions in, on, and at clearly", "How do I write a strong English paragraph?")
                    else -> listOf("Explain Direct and Indirect Speech step by step", "What are Zero, First, and Second Conditionals?", "How to write a clear formal email in English?")
                }
            }
            Subject.MATHEMATICS -> if (language == AppLanguage.BENGALI) {
                when {
                    isPrimary -> listOf("ভগ্নাংশ কী? ছবির মতো উদাহরণ দিয়ে বোঝাও", "যোগ ও গুণের মধ্যে সম্পর্ক কী?", "আয়তক্ষেত্র ও বর্গক্ষেত্রের পার্থক্য কী?")
                    isJunior -> listOf("শতকরা কীভাবে বের করতে হয়? উদাহরণ দাও", "সরল সমীকরণ সমাধানের নিয়ম বোঝাও", "ত্রিভুজের তিন কোণের সমষ্টি ১৮০° কেন?")
                    else -> listOf("দ্বিঘাত সমীকরণ উৎপাদকে বিশ্লেষণের নিয়ম বোঝাও", "sin, cos, tan সহজে মনে রাখার উপায় কী?", "গড়, মধ্যক ও প্রচুরকের পার্থক্য কী?")
                }
            } else {
                when {
                    isPrimary -> listOf("Explain fractions like pizza slices", "How are multiplication and division connected?", "Difference between a square and a rectangle")
                    isJunior -> listOf("How do I calculate percentages step by step?", "Explain how to solve linear equations for x", "How do we find the area of a triangle?")
                    else -> listOf("Explain quadratic factorization step by step", "Easy way to remember sin, cos, and tan", "Explain mean, median, and mode with an example")
                }
            }
            Subject.SCIENCE -> if (language == AppLanguage.BENGALI) {
                when {
                    isPrimary -> listOf("গাছ কীভাবে নিজের খাবার তৈরি করে?", "পানি চক্র সহজ ভাষায় বোঝাও", "সৌরজগতের গ্রহগুলো কী কী?")
                    isJunior -> listOf("উদ্ভিদ কোষ ও প্রাণী কোষের পার্থক্য কী?", "ভৌত ও রাসায়নিক পরিবর্তনের উদাহরণ দাও", "শব্দ কীভাবে আমাদের কানে পৌঁছায়?")
                    else -> listOf("নিউটনের গতির তিনটি সূত্র উদাহরণসহ বোঝাও", "এসিড ও ক্ষারের মূল বৈশিষ্ট্য কী?", "মানবদেহে রক্ত সংবহন কীভাবে কাজ করে?")
                }
            } else {
                when {
                    isPrimary -> listOf("How do plants make their own food?", "Explain the water cycle in simple steps", "Why do we have day and night?")
                    isJunior -> listOf("Difference between plant cells and animal cells", "What is a physical change vs chemical change?", "How does sound travel through air?")
                    else -> listOf("Explain Newton's three laws of motion simply", "What is the pH scale for acids and bases?", "How does the human circulatory system work?")
                }
            }
            Subject.BGS -> if (language == AppLanguage.BENGALI) {
                listOf("বাংলাদেশের ছয় ঋতুর বৈশিষ্ট্য বলো", "সুনাগরিকের প্রধান গুণাবলি কী কী?", "প্রাকৃতিক দুর্যোগে নিরাপদ থাকার উপায় কী?")
            } else {
                listOf("Tell me about the six seasons of Bangladesh", "What makes a good, responsible citizen?", "How can communities prepare for floods or cyclones?")
            }
            Subject.ICT -> if (language == AppLanguage.BENGALI) {
                when {
                    isPrimary -> listOf("ইনপুট ও আউটপুট ডিভাইস কী কী?", "ইন্টারনেটে নিরাপদ থাকার ৩টি নিয়ম বলো", "কম্পিউটারের মস্তিষ্ক কাকে বলে?")
                    isJunior -> listOf("স্প্রেডশিটে যোগ ও গড় কীভাবে বের করে?", "শক্তিশালী পাসওয়ার্ড তৈরির নিয়ম কী?", "ইমেইল কীভাবে কাজ করে?")
                    else -> listOf("বাইনারি সংখ্যা পদ্ধতি সহজভাবে বোঝাও", "অ্যালগরিদম ও ফ্লোচার্টের পার্থক্য কী?", "HTML এর মৌলিক ট্যাগগুলো কী কী?")
                }
            } else {
                when {
                    isPrimary -> listOf("What are input and output devices?", "Give me 3 rules to stay safe online", "What does a computer's CPU do?")
                    isJunior -> listOf("How do spreadsheet formulas work?", "How do I create a strong, safe password?", "What is a computer network?")
                    else -> listOf("Explain binary numbers (0 and 1) simply", "What is the difference between algorithm and flowchart?", "Explain basic HTML page structure")
                }
            }
            Subject.RELIGION_MORAL -> if (language == AppLanguage.BENGALI) {
                listOf("সততা কেন জীবনের সবচেয়ে বড় গুণ?", "দৈনন্দিন জীবনে সহমর্মিতা কীভাবে দেখাব?", "সময়ানুবর্তিতার গুরুত্ব উদাহরণসহ বলো")
            } else {
                listOf("Why is honesty an important habit for students?", "How can we practice kindness and empathy daily?", "Why does discipline help us succeed in life?")
            }
        }
    }

    fun sampleMathProblems(classLevel: Int, language: AppLanguage): List<String> {
        return when {
            classLevel <= 5 -> if (language == AppLanguage.BENGALI) {
                listOf(
                    "একটি ঝুড়িতে ২৪টি আম আছে। ৬ জন বন্ধুকে সমানভাবে ভাগ করে দিলে প্রত্যেকে কয়টি আম পাবে?",
                    "৩/৪ + ১/৪ = কত?",
                    "একটি বর্গক্ষেত্রের এক বাহুর দৈর্ঘ্য ৭ সেমি হলে এর পরিসীমা কত?"
                )
            } else {
                listOf(
                    "There are 24 mangoes shared equally among 6 friends. How many does each get?",
                    "Add the fractions: 3/4 + 1/4",
                    "Find the perimeter of a square whose side is 7 cm."
                )
            }
            classLevel in 6..8 -> if (language == AppLanguage.BENGALI) {
                listOf(
                    "সমাধান করো: 3x + 7 = 22",
                    "৫০০ টাকার ২০% কত টাকা?",
                    "একটি ত্রিভুজের ভূমি ১০ সেমি এবং উচ্চতা ৬ সেমি হলে ক্ষেত্রফল কত?"
                )
            } else {
                listOf(
                    "Solve for x: 3x + 7 = 22",
                    "What is 20% of 500?",
                    "Find the area of a triangle with base 10 cm and height 6 cm."
                )
            }
            else -> if (language == AppLanguage.BENGALI) {
                listOf(
                    "উৎপাদকে বিশ্লেষণ করো: x² + 5x + 6",
                    "সমাধান করো: 2x² - 8 = 0",
                    "একটি সমকোণী ত্রিভুজের লম্ব ৩ সেমি এবং ভূমি ৪ সেমি হলে অতিভুজ কত?"
                )
            } else {
                listOf(
                    "Factorize: x² + 5x + 6",
                    "Solve the quadratic equation: x² - 5x + 6 = 0",
                    "Find the hypotenuse of a right triangle with sides 3 cm and 4 cm."
                )
            }
        }
    }
}
