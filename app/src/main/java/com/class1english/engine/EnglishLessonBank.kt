package com.class1english.engine

import com.class1english.domain.model.EngineMode
import com.class1english.domain.model.EnglishLessonItem
import com.class1english.domain.model.EnglishLessonType

object EnglishLessonBank {

    val alphabetFlashcards: List<EnglishLessonItem> = listOf(
        flash(1, 'A', "Apple", "Seb", "ఆపిల్", "ஆப்பிள்", "ಸೇಬು", "ആപ്പിൾ", "🍎", "/a/ as in apple"),
        flash(2, 'B', "Ball", "Gend", "బంతి", "பந்து", "ಬಾಲ್", "ബാല്", "⚽", "/b/ as in ball"),
        flash(3, 'C', "Cat", "Billi", "పిల్లి", "பூனை", "ಬೆಕ್ಕು", "പൂച്ച", "🐱", "/k/ as in cat"),
        flash(4, 'D', "Dog", "Kutta", "కుక్క", "நாய்", "ನಾಯಿ", "നായ്", "🐕", "/d/ as in dog"),
        flash(5, 'E', "Egg", "Anda", "గుడ్డు", "முட்டை", "ಮೊಟ್ಟೆ", "മുട്ട", "🥚", "/e/ as in egg"),
        flash(6, 'F', "Fish", "Machhli", "చేప", "மீன்", "ಮೀನು", "മീൻ", "🐟", "/f/ as in fish"),
        flash(7, 'G', "Goat", "Bakri", "మేక", "ஆடு", "ಆಡು", "ആട്", "🐐", "/g/ as in goat"),
        flash(8, 'H', "Hat", "Topi", "టోపీ", "தொப்பி", "ಟೋಪಿ", "തൊപ്പി", "🎩", "/h/ as in hat"),
        flash(9, 'I', "Igloo", "Barf ka ghar", "ఐగ్లూ", "பனி வீடு", "ಮಂಜಿನ ಮನೆ", "മഞ്ഞു വീട്", "🏠", "/i/ as in igloo"),
        flash(10, 'J', "Juice", "Juice", "జ్యూస్", "ஜூஸ்", "ಜ್ಯೂಸ್", "ജ്യൂസ്", "🧃", "/j/ as in juice"),
        flash(11, 'K', "Kite", "Patang", "గాలిపటం", "பட்டம்", "ಗಾಳಿಪಟ", "പട്ടം", "🪁", "/k/ as in kite"),
        flash(12, 'L', "Lion", "Sher", "సింహం", "சிங்கம்", "ಸಿಂಹ", "പുലി", "🦁", "/l/ as in lion"),
        flash(13, 'M', "Map", "Naqsha", "నకశా", "வரைபடம்", "ನಕ್ಷೆ", "മാപ്പ്", "🗺️", "/m/ as in map"),
        flash(14, 'N', "Nest", "Ghonsla", "గూడు", "கூடு", "ಗೂಡು", "കൂട്", "🪺", "/n/ as in nest"),
        flash(15, 'O', "Orange", "Santra", "నారింజ", "ஆரஞ்சு", "ಕಿತ್ತಳೆ", "ഓരഞ്ച്", "🍊", "/o/ as in orange"),
        flash(16, 'P', "Pen", "Kalami", "పెన్", "பேனா", "ಪೆನ್", "പേന", "🖊️", "/p/ as in pen"),
        flash(17, 'Q', "Queen", "Rani", "రాణి", "ராணி", "ರಾಣಿ", "രാജ്ഞി", "👑", "/kw/ as in queen"),
        flash(18, 'R', "Rat", "Chuha", "ఎలుక", "எலி", "ಇಲಿ", "എലി", "🐀", "/r/ as in rat"),
        flash(19, 'S', "Sun", "Suraj", "సూర్యుడు", "சூரியன்", "ಸೂರ್ಯ", "സൂര്യൻ", "☀️", "/s/ as in sun"),
        flash(20, 'T', "Tree", "Ped", "చెట్టు", "மரம்", "ಮರ", "മരം", "🌳", "/t/ as in tree"),
        flash(21, 'U', "Umbrella", "Chhata", "గొడుగు", "குடை", "ಗಳಿಗೆ", "കുട", "☂️", "/u/ as in umbrella"),
        flash(22, 'V', "Van", "Van", "వ్యాన్", "வான்", "ವ್ಯಾನ್", "വാൻ", "🚐", "/v/ as in van"),
        flash(23, 'W', "Water", "Paani", "నీరు", "நீர்", "ನೀರು", "വെള്ളം", "💧", "/w/ as in water"),
        flash(24, 'X', "Box", "Dabba", "పెట్టె", "பெட்டி", "ಪೆಟ್ಟಿಗೆ", "പെട്ടി", "📦", "/ks/ as in box"),
        flash(25, 'Y', "Yak", "Yak", "యాక్", "யாக்", "ಯಾಕ್", "യാക്", "🐂", "/y/ as in yak"),
        flash(26, 'Z', "Zebra", "Zebra", "జీబ్రా", "வரிக்குதிரை", "ವರೆಗೋ", "വരയ്ക്കുദിര", "🦓", "/z/ as in zebra")
    )

    val phonicsFlashcards: List<EnglishLessonItem> = listOf(
        wordFlash(101, "cat", "Billi", "పిల్లి", "பூனை", "ಬೆಕ್ಕು", "പൂച്ച", "🐱", "C-A-T says cat."),
        wordFlash(102, "dog", "Kutta", "కుక్క", "நாய்", "ನಾಯಿ", "നായ്", "🐕", "D-O-G says dog."),
        wordFlash(103, "sun", "Suraj", "సూర్యుడు", "சூரியன்", "ಸೂರ್ಯ", "സൂര്യൻ", "☀️", "S-U-N says sun."),
        wordFlash(104, "pen", "Kalami", "పెన్", "பேனா", "ಪೆನ್", "പേന", "🖊️", "P-E-N says pen."),
        wordFlash(105, "bat", "Bat", "బాట్", "மட்டை", "ಬ್ಯಾಟ್", "ബാറ്റ്", "🏏", "B-A-T says bat."),
        wordFlash(106, "hat", "Topi", "టోపీ", "தொப்பி", "ಟೋಪಿ", "തൊപ്പി", "🎩", "H-A-T says hat."),
        wordFlash(107, "map", "Naqsha", "నకశా", "வரைபடம்", "ನಕ್ಷೆ", "മാപ്പ്", "🗺️", "M-A-P says map."),
        wordFlash(108, "cup", "Pyala", "కప్", "கோப்பை", "ಕಪ್", "കപ്പ്", "☕", "C-U-P says cup.")
    )

    val sightWordFlashcards: List<EnglishLessonItem> = listOf(
        sightFlash(201, "the", "yeh / woh", "yeh / woh", "yeh / woh", "yeh / woh", "yeh / woh", "📖", "We see the word the in books."),
        sightFlash(202, "and", "aur", "aur", "aur", "aur", "aur", "➕", "Cat and dog play."),
        sightFlash(203, "is", "hai", "hai", "hai", "hai", "hai", "✅", "This is a pen."),
        sightFlash(204, "in", "mein", "mein", "mein", "mein", "mein", "📦", "The cat is in the box."),
        sightFlash(205, "it", "yeh", "yeh", "yeh", "yeh", "yeh", "👆", "It is big."),
        sightFlash(206, "you", "tum", "tum", "tum", "tum", "tum", "🫵", "You can read!"),
        sightFlash(207, "we", "hum", "hum", "hum", "hum", "hum", "👫", "We go to school."),
        sightFlash(208, "my", "mera / meri", "mera / meri", "mera / meri", "mera / meri", "mera / meri", "❤️", "This is my book.")
    )

    val sentenceReadItems: List<EnglishLessonItem> = listOf(
        read(301, "This is a cat.", "Yeh ek billi hai.", "ఇది ఒక పిల్లి.", "இது ஒரு பூனை.", "ಇದು ಒಂದು ಬೆಕ್ಕು.", "ഇത് ഒരു പൂച്ച.", "🐱"),
        read(302, "I can run.", "Main daud sakta hoon.", "నేను పరుగెత్తగలను.", "நான் ஓட முடியும்.", "ನಾನು ಓಡಬಹುದು.", "എനിക്ക് ഓടാം.", "🏃"),
        read(303, "The sun is hot.", "Suraj garm hai.", "సూర్యుడు వేడిగా ఉంది.", "சூரியன் சூடாக இருக்கிறது.", "ಸೂರ್ಯ ಬಿಸಿಯಾಗಿದೆ.", "സൂര്യൻ ചൂടാണ്.", "☀️"),
        read(304, "I see a dog.", "Main ek kutta dekhta hoon.", "నేను ఒక కుక్కను చూస్తాను.", "நான் ஒரு நாயைப் பார்க்கிறேன்.", "ನಾನು ಒಂದು ನಾಯಿಯನ್ನು ನೋಡುತ್ತೇನೆ.", "എനിക്ക് ഒരു നായയെ കാണാം.", "🐕"),
        read(305, "This is my pen.", "Yeh meri kalami hai.", "ఇది నా పెన్.", "இது என் பேனா.", "ಇದು ನನ್ನ ಪೆನ್.", "ഇത് എന്റെ പേന.", "🖊️"),
        read(306, "We play in the park.", "Hum park mein khelte hain.", "మేము పార్క్‌లో ఆడుతాము.", "நாங்கள் பூங்காவில் விளையாடுகிறோம்.", "ನಾವು ಪಾರ್ಕ್‌ನಲ್ಲಿ ಆಡುತ್ತೇವೆ.", "ഞങ്ങൾ പാർക്കിൽ കളിക്കുന്നു.", "🌳"),
        read(307, "The hat is red.", "Topi laal hai.", "టోపీ ఎరుపు.", "தொப்பி சிவப்பு.", "ಟೋಪಿ ಕೆಂಪು.", "തൊപ്പി ചുവപ്പ്.", "🎩"),
        read(308, "You and I are friends.", "Tum aur main dost hain.", "నీవు మరియు నేను స్నేహితులు.", "நீயும் நானும் நண்பர்கள்.", "ನೀನು ಮತ್ತು ನಾನು ಸ್ನೇಹಿತರು.", "നീയും ഞാനും സുഹൃത്തുകൾ.", "👫")
    )

    val phonicsSpellItems: List<EnglishLessonItem> = listOf(
        spell(401, "cat", "Billi", "🐱", listOf("a", "e", "i", "o"), 0),
        spell(402, "dog", "Kutta", "🐕", listOf("o", "a", "e", "u"), 0),
        spell(403, "sun", "Suraj", "☀️", listOf("u", "a", "e", "i"), 0),
        spell(404, "pen", "Kalami", "🖊️", listOf("e", "a", "i", "o"), 0),
        spell(405, "bat", "Bat", "🏏", listOf("a", "e", "o", "u"), 0),
        spell(406, "hat", "Topi", "🎩", listOf("a", "e", "i", "u"), 0),
        spell(407, "map", "Naqsha", "🗺️", listOf("a", "e", "o", "i"), 0),
        spell(408, "cup", "Pyala", "☕", listOf("u", "a", "e", "o"), 0)
    )

    val pictureWordQuiz: List<EnglishLessonItem> = listOf(
        quiz(501, "Which word matches the picture?", "Chitra ke saath kaun sa shabd?", "🐱",
            listOf("dog", "cat", "sun", "pen"), 1),
        quiz(502, "Which word matches the picture?", "Chitra ke saath kaun sa shabd?", "🐕",
            listOf("cat", "dog", "bat", "cup"), 1),
        quiz(503, "Which word matches the picture?", "Chitra ke saath kaun sa shabd?", "☀️",
            listOf("sun", "pen", "hat", "map"), 0),
        quiz(504, "Which word matches the picture?", "Chitra ke saath kaun sa shabd?", "🖊️",
            listOf("cup", "map", "pen", "bat"), 2),
        quiz(505, "Which word matches the picture?", "Chitra ke saath kaun sa shabd?", "🎩",
            listOf("hat", "cat", "dog", "sun"), 0),
        quiz(506, "Which word matches the picture?", "Chitra ke saath kaun sa shabd?", "☕",
            listOf("map", "cup", "pen", "bat"), 1)
    )

    val sightWordQuiz: List<EnglishLessonItem> = listOf(
        quiz(601, "Pick the sight word: ___ cat is big.", "Chuno: ___ billi badi hai.", "🐱",
            listOf("the", "and", "is", "in"), 0),
        quiz(602, "Pick the sight word: Cat ___ dog play.", "Chuno: Billi ___ kutta khelte hain.", "🐕",
            listOf("is", "and", "the", "my"), 1),
        quiz(603, "Pick the sight word: This ___ a pen.", "Chuno: Yeh ___ kalami hai.", "🖊️",
            listOf("in", "is", "you", "we"), 1),
        quiz(604, "Pick the sight word: The cat is ___ the box.", "Chuno: Billi dabbe ___ hai.", "📦",
            listOf("in", "it", "my", "and"), 0),
        quiz(605, "Pick the sight word: ___ is my book.", "Chuno: ___ meri kitab hai.", "📚",
            listOf("You", "We", "This", "It"), 2),
        quiz(606, "Pick the sight word: ___ can read!", "Chuno: ___ padh sakte ho!", "📖",
            listOf("We", "You", "The", "In"), 1)
    )

    val sentenceQuiz: List<EnglishLessonItem> = listOf(
        quiz(701, "What is this?", "Yeh kya hai?", "🐱",
            listOf("This is a cat.", "I can run.", "The sun is hot.", "We play."), 0),
        quiz(702, "What can you do?", "Tum kya kar sakte ho?", "🏃",
            listOf("I can run.", "This is a cat.", "The hat is red.", "It is my pen."), 0),
        quiz(703, "What is hot?", "Kya garm hai?", "☀️",
            listOf("The sun", "The pen", "The cup", "The map"), 0),
        quiz(704, "Complete: This is ___ pen.", "Poora karo: Yeh ___ kalami hai.", "🖊️",
            listOf("my", "you", "and", "in"), 0),
        quiz(705, "Where do we play?", "Hum kahan khelte hain?", "🌳",
            listOf("In the park", "On the sun", "In the pen", "On the hat"), 0),
        quiz(706, "What colour is the hat?", "Topi ka rang kya hai?", "🎩",
            listOf("Red", "Blue", "Green", "Yellow"), 0)
    )

    val alphabetQuiz: List<EnglishLessonItem> = listOf(
        quiz(801, "Which letter does Apple start with?", "Apple kis akshar se shuru hota hai?", "🍎",
            listOf("A", "B", "C", "D"), 0),
        quiz(802, "Which letter does Ball start with?", "Ball kis akshar se shuru hoti hai?", "⚽",
            listOf("A", "B", "C", "D"), 1),
        quiz(803, "Which letter does Cat start with?", "Cat kis akshar se shuru hota hai?", "🐱",
            listOf("A", "B", "C", "D"), 2),
        quiz(804, "Which letter does Dog start with?", "Dog kis akshar se shuru hota hai?", "🐕",
            listOf("B", "C", "D", "E"), 2),
        quiz(805, "Which letter does Sun start with?", "Sun kis akshar se shuru hota hai?", "☀️",
            listOf("P", "R", "S", "T"), 2),
        quiz(806, "Which letter does Pen start with?", "Pen kis akshar se shuru hota hai?", "🖊️",
            listOf("M", "N", "O", "P"), 3)
    )

    fun itemsFor(
        lessonType: EnglishLessonType,
        mode: EngineMode
    ): List<EnglishLessonItem> = when (lessonType) {
        EnglishLessonType.ALPHABET -> when (mode) {
            EngineMode.FLASHCARD -> alphabetFlashcards
            EngineMode.READ -> alphabetFlashcards.take(8)
            else -> alphabetQuiz
        }
        EnglishLessonType.PHONICS -> when (mode) {
            EngineMode.FLASHCARD -> phonicsFlashcards
            EngineMode.SPELL -> phonicsSpellItems
            EngineMode.READ -> phonicsFlashcards
            else -> pictureWordQuiz
        }
        EnglishLessonType.SIGHT_WORDS -> when (mode) {
            EngineMode.FLASHCARD, EngineMode.READ -> sightWordFlashcards
            else -> sightWordQuiz
        }
        EnglishLessonType.SENTENCES -> when (mode) {
            EngineMode.READ -> sentenceReadItems
            EngineMode.FLASHCARD -> sentenceReadItems
            else -> sentenceQuiz
        }
        EnglishLessonType.PICTURE_MATCH -> pictureWordQuiz
    }

    fun allItems(): List<EnglishLessonItem> =
        alphabetFlashcards + phonicsFlashcards + sightWordFlashcards + sentenceReadItems +
            phonicsSpellItems + pictureWordQuiz + sightWordQuiz + sentenceQuiz + alphabetQuiz

    fun byId(id: Int): EnglishLessonItem? = allItems().find { it.id == id }

    private fun flash(
        id: Int,
        letter: Char,
        word: String,
        hi: String,
        te: String,
        ta: String,
        kn: String,
        ml: String,
        emoji: String,
        sound: String
    ): EnglishLessonItem = EnglishLessonItem(
        id = id,
        promptEn = "$letter — $word\n$sound",
        promptHi = "$letter — $hi",
        hindiLabel = hi,
        teluguLabel = te,
        tamilLabel = ta,
        kannadaLabel = kn,
        malayalamLabel = ml,
        emoji = emoji,
        word = word,
        sentence = "$letter is for $word."
    )

    private fun wordFlash(
        id: Int,
        word: String,
        hi: String,
        te: String,
        ta: String,
        kn: String,
        ml: String,
        emoji: String,
        sentence: String
    ): EnglishLessonItem = EnglishLessonItem(
        id = id,
        promptEn = word.uppercase(),
        promptHi = hi,
        hindiLabel = hi,
        teluguLabel = te,
        tamilLabel = ta,
        kannadaLabel = kn,
        malayalamLabel = ml,
        emoji = emoji,
        word = word,
        sentence = sentence
    )

    private fun sightFlash(
        id: Int,
        word: String,
        hi: String,
        te: String,
        ta: String,
        kn: String,
        ml: String,
        emoji: String,
        sentence: String
    ): EnglishLessonItem = EnglishLessonItem(
        id = id,
        promptEn = word,
        promptHi = hi,
        hindiLabel = hi,
        teluguLabel = te,
        tamilLabel = ta,
        kannadaLabel = kn,
        malayalamLabel = ml,
        emoji = emoji,
        word = word,
        sentence = sentence
    )

    private fun read(
        id: Int,
        en: String,
        hi: String,
        te: String,
        ta: String,
        kn: String,
        ml: String,
        emoji: String
    ): EnglishLessonItem = EnglishLessonItem(
        id = id,
        promptEn = en,
        promptHi = hi,
        promptTe = te,
        promptTa = ta,
        promptKn = kn,
        promptMl = ml,
        hindiLabel = hi,
        teluguLabel = te,
        tamilLabel = ta,
        kannadaLabel = kn,
        malayalamLabel = ml,
        emoji = emoji,
        sentence = en
    )

    private fun spell(
        id: Int,
        word: String,
        hi: String,
        emoji: String,
        letters: List<String>,
        correctIndex: Int
    ): EnglishLessonItem {
        val missingIndex = word.indexOf(letters[correctIndex]).coerceAtLeast(1)
        val display = word.mapIndexed { index, c ->
            if (index == missingIndex) "_" else c
        }.joinToString("")
        return EnglishLessonItem(
            id = id,
            promptEn = "Fill the missing letter",
            promptHi = "Khali akshar bharein",
            promptTe = "Khali akshar bharein",
            promptTa = "Khali akshar bharein",
            promptKn = "Khali akshar bharein",
            promptMl = "Khali akshar bharein",
            hindiLabel = hi,
            teluguLabel = hi,
            tamilLabel = hi,
            kannadaLabel = hi,
            malayalamLabel = hi,
            emoji = emoji,
            word = word,
            spellWord = display,
            options = letters,
            correctIndex = correctIndex
        )
    }

    private fun quiz(
        id: Int,
        en: String,
        hi: String,
        emoji: String,
        options: List<String>,
        correctIndex: Int
    ): EnglishLessonItem = EnglishLessonItem(
        id = id,
        promptEn = en,
        promptHi = hi,
        promptTe = hi,
        promptTa = hi,
        promptKn = hi,
        promptMl = hi,
        emoji = emoji,
        options = options,
        correctIndex = correctIndex
    )
}
