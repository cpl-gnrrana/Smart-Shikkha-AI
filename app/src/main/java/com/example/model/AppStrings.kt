package com.example.model

object AppStrings {
    val appTitle = BilingualText("Smart Shikkha AI", "স্মার্ট শিক্ষা এআই")
    val appSubtitle = BilingualText("Class 1–10 Study Companion", "১ম–১০ম শ্রেণির এআই শিক্ষা সঙ্গী")

    // Navigation Tabs
    val navHome = BilingualText("Home", "হোম")
    val navTeacher = BilingualText("AI Teacher", "এআই শিক্ষক")
    val navLearn = BilingualText("Learn", "পাঠশালা")
    val navQuiz = BilingualText("AI Quiz", "কুইজ")
    val navProgress = BilingualText("Progress", "অগ্রগতি")

    // Dashboard
    val welcomeTitle = BilingualText("Ready to learn today?", "আজ নতুন কিছু শিখবে?")
    val welcomeSubtitle = BilingualText(
        "Pick your class and subject to explore step-by-step lessons, quizzes & AI help.",
        "তোমার শ্রেণি ও বিষয় বেছে নাও, আর ধাপে ধাপে সহজ ব্যাখ্যা, কুইজ ও গণিত সমাধান শেখো।"
    )
    val selectYourClass = BilingualText("Select Your Class (1–10)", "তোমার শ্রেণি নির্বাচন করো (১–১০)")
    val quickTools = BilingualText("Quick Study Tools", "দ্রুত শেখার মাধ্যম")
    val chooseSubject = BilingualText("Subjects", "বিষয়সমূহ")
    val recentActivity = BilingualText("Recent Activity", "সাম্প্রতিক কার্যক্রম")
    val noActivityYet = BilingualText(
        "Complete a lesson, take a quiz, or solve a math problem to see your progress here!",
        "একটি পাঠ শেষ করো, কুইজ দাও অথবা গণিত সমাধান করো — তোমার অগ্রগতি এখানে দেখা যাবে!"
    )

    // Quick Action Labels
    val toolTeacherDesc = BilingualText("Step-by-step answers", "ধাপে ধাপে সহজ উত্তর")
    val toolQuizDesc = BilingualText("Practice MCQs", "বহুনির্বাচনি অনুশীলন")
    val toolMathTitle = BilingualText("Math Solver", "গণিত সমাধান")
    val toolMathDesc = BilingualText("Formulas & steps", "সূত্র ও সহজ সমাধান")
    val toolLessonsTitle = BilingualText("Lessons", "পাঠ ও অনুশীলন")
    val toolLessonsDesc = BilingualText("Notes & revision", "নোটস ও রিভিশন")

    // AI Teacher
    val aiTeacherHeader = BilingualText("AI Teacher", "এআই শিক্ষক")
    val aiTeacherIntro = BilingualText(
        "Ask me anything in Bengali or English! I explain step by step with examples and practice exercises tailored for your class.",
        "বাংলা বা ইংরেজিতে যেকোনো প্রশ্ন করো! আমি তোমার শ্রেণি অনুযায়ী ধাপে ধাপে উদাহরণ ও অনুশীলনসহ বুঝিয়ে দেব।"
    )
    val askPlaceholder = BilingualText("Ask a question in English or Bangla...", "বাংলা বা ইংরেজিতে প্রশ্ন লেখো...")
    val newChat = BilingualText("New Chat", "নতুন চ্যাট")
    val tryAsking = BilingualText("Try asking:", "এগুলো জিজ্ঞাসা করতে পারো:")
    val givePractice = BilingualText("Give me practice exercises", "আমাকে অনুশীলন প্রশ্ন দাও")
    val explainSimpler = BilingualText("Explain even simpler", "আরও সহজভাবে বোঝাও")
    val thinking = BilingualText("AI Teacher is writing...", "এআই শিক্ষক উত্তর লিখছেন...")
    val send = BilingualText("Send", "পাঠাও")

    // Learn & Math
    val tabLessons = BilingualText("Lessons", "পাঠ্য বিষয়")
    val tabMathSolver = BilingualText("Math Solver", "গণিত সমাধান")
    val classTopicsTitle = BilingualText("Foundational Study Topics", "মৌলিক অধ্যয়ন বিষয়াবলি")
    val curriculumNote = BilingualText(
        "AI-generated study guides for general concept practice (not an official textbook).",
        "এগুলো সাধারণ ধারণা অনুশীলনের জন্য এআই সহায়ক পাঠ (কোনো সরকারি পাঠ্যবইয়ের বিকল্প নয়)।"
    )
    val completedBadge = BilingualText("Done", "সম্পন্ন")
    val markComplete = BilingualText("Mark Completed", "সম্পন্ন চিহ্নিত করো")
    val markedCompleted = BilingualText("Completed", "সম্পন্ন হয়েছে")
    val modeExplanation = BilingualText("Lesson", "পাঠ ব্যাখ্যা")
    val modeRevision = BilingualText("Revision", "রিভিশন নোট")
    val modePractice = BilingualText("Practice", "অনুশীলন")
    val askTeacherAboutThis = BilingualText("Ask AI Teacher", "এআই শিক্ষককে জিজ্ঞাসা করো")
    val generatingStudyGuide = BilingualText("Preparing your study guide...", "তোমার জন্য পাঠ তৈরি হচ্ছে...")
    val minutesShort = BilingualText("min", "মি.")

    // Math Solver
    val mathHeroTitle = BilingualText("Step-by-Step Math Solver", "ধাপে ধাপে গণিত সমাধান")
    val mathHeroDesc = BilingualText(
        "Type any arithmetic, algebra, or geometry problem to see formulas and simple steps.",
        "যেকোনো পাটিগণিত, বীজগণিত বা জ্যামিতির সমস্যা লিখলে সহজ সূত্র ও ধাপে ধাপে সমাধান পাবে।"
    )
    val mathInputPlaceholder = BilingualText(
        "Example: Solve 3x + 7 = 22 or area of rectangle 8cm × 5cm",
        "উদাহরণ: ৩x + ৭ = ২২ সমাধান করো অথবা ৮ সেমি × ৫ সেমি আয়তক্ষেত্রের ক্ষেত্রফল কত?"
    )
    val solveNow = BilingualText("Solve Step by Step", "ধাপে ধাপে সমাধান করো")
    val solvingMath = BilingualText("Solving step by step...", "ধাপে ধাপে সমাধান করা হচ্ছে...")
    val sampleProblems = BilingualText("Sample problems for your class:", "তোমার শ্রেণির নমুনা অঙ্ক:")
    val finalAnswer = BilingualText("Final Answer", "চূড়ান্ত উত্তর")
    val formulaAndMethod = BilingualText("Formula & Method", "সূত্র ও পদ্ধতি")
    val stepByStepTitle = BilingualText("Step-by-Step Solution", "ধাপে ধাপে সমাধান")
    val stepLabel = BilingualText("Step", "ধাপ")
    val helpfulTip = BilingualText("Easy Tip to Remember", "মনে রাখার সহজ কৌশল")
    val tryYourself = BilingualText("Practice Similar Problem", "নিজে চেষ্টা করো")

    // Quiz
    val quizSetupTitle = BilingualText("AI Practice Quiz", "এআই অনুশীলন কুইজ")
    val quizSetupDesc = BilingualText(
        "Generate instant MCQ questions with 4 options, answers, and clear explanations.",
        "৪টি অপশন, সঠিক উত্তর ও সহজ ব্যাখ্যাসহ তাৎক্ষণিক কুইজ তৈরি করো।"
    )
    val optionalTopicLabel = BilingualText("Optional Topic (leave blank for general)", "নির্দিষ্ট টপিক (খালি রাখলে সাধারণ প্রশ্ন হবে)")
    val optionalTopicHint = BilingualText("e.g., Fractions, Tense, Water Cycle...", "যেমন: ভগ্নাংশ, কারক, পানি চক্র...")
    val questionCountLabel = BilingualText("Number of Questions", "প্রশ্নের সংখ্যা")
    val startQuiz = BilingualText("Start AI Quiz", "কুইজ শুরু করো")
    val generatingQuiz = BilingualText("Creating your quiz questions...", "তোমার জন্য কুইজ তৈরি হচ্ছে...")
    val questionProgress = BilingualText("Question", "প্রশ্ন")
    val correctFeedback = BilingualText("Great job! Correct answer.", "দারুণ! সঠিক উত্তর হয়েছে।")
    val incorrectFeedback = BilingualText("Nice try! Let's learn why:", "চেষ্টার জন্য ধন্যবাদ! সঠিক ব্যাখ্যা দেখো:")
    val nextQuestion = BilingualText("Next Question", "পরবর্তী প্রশ্ন")
    val finishQuiz = BilingualText("See Results", "ফলাফল দেখো")
    val quizCompleteTitle = BilingualText("Quiz Complete!", "কুইজ সম্পন্ন হয়েছে!")
    val scoreLabel = BilingualText("Your Score", "তোমার স্কোর")
    val reviewAnswers = BilingualText("Answer Review", "উত্তর পর্যালোচনা")
    val takeAnotherQuiz = BilingualText("New Quiz", "নতুন কুইজ")
    val correctAnswerPrefix = BilingualText("Correct:", "সঠিক উত্তর:")

    // Progress
    val progressTitle = BilingualText("Your Learning Progress", "তোমার শেখার অগ্রগতি")
    val statLessons = BilingualText("Lessons Done", "সম্পন্ন পাঠ")
    val statQuizzes = BilingualText("Quizzes Taken", "মোট কুইজ")
    val statAvgScore = BilingualText("Avg. Score", "গড় স্কোর")
    val statMathSolved = BilingualText("Math Solved", "গণিত সমাধান")
    val subjectProgressTitle = BilingualText("Subject Progress", "বিষয়ভিত্তিক অগ্রগতি")
    val quizHistoryTitle = BilingualText("Recent Quiz Scores", "সাম্প্রতিক কুইজের ফলাফল")
    val completedLessonsTitle = BilingualText("Completed Lessons", "সম্পন্ন পাঠসমূহ")
    val privacyTitle = BilingualText("Safe & Private for Students", "শিক্ষার্থীদের জন্য নিরাপদ ও ব্যক্তিগত")
    val privacyDesc = BilingualText(
        "Smart Shikkha AI does not collect personal information. All learning progress is saved privately on this device.",
        "স্মার্ট শিক্ষা এআই কোনো ব্যক্তিগত তথ্য সংগ্রহ করে না। তোমার সকল শেখার অগ্রগতি নিরাপদে এই ডিভাইসেই সংরক্ষিত থাকে।"
    )
    val resetProgress = BilingualText("Reset Local Progress", "অগ্রগতি মুছে ফেলো")
    val resetConfirmTitle = BilingualText("Reset Progress?", "সব অগ্রগতি মুছে ফেলবে?")
    val resetConfirmMessage = BilingualText(
        "This will clear your saved quiz scores, completed lessons, and solved math count on this device.",
        "এটি এই ডিভাইসে সংরক্ষিত সকল কুইজ স্কোর, সম্পন্ন পাঠ এবং গণিত সমাধানের হিসাব মুছে ফেলবে।"
    )
    val cancel = BilingualText("Cancel", "বাতিল")
    val confirm = BilingualText("Reset", "মুছে ফেলো")

    // Common
    val retry = BilingualText("Try Again", "আবার চেষ্টা করো")
    val back = BilingualText("Back", "পেছনে")
    val errorGeneric = BilingualText(
        "Something went wrong. Please check your connection and try again.",
        "দুঃখিত, কোনো সমস্যা হয়েছে। ইন্টারনেট সংযোগ পরীক্ষা করে আবার চেষ্টা করো।"
    )
}
