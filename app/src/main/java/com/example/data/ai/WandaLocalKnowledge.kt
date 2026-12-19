package com.example.data.ai

/**
 * Wanda's on-device fallback knowledge.
 *
 * Used only when the online AI service is unavailable, so Wanda always
 * answers honestly instead of failing silently. Pure Kotlin, no network,
 * no tracking: the question text never leaves the device on this path.
 */
object WandaLocalKnowledge {

    const val GREETING =
        "Hello, main Wanda, aapki DhiTekhne sathi, aapke career ka bojh halka karne aayi hu."

    /** User ka pehla naam — Wanda naam lekar bulati hai, jaise "How are you, Wasim?" */
    fun firstName(displayName: String?): String =
        displayName.orEmpty().trim().split(Regex("\\s+")).firstOrNull()
            ?.take(30).orEmpty()

    fun greeting(lang: String, displayName: String? = null): String {
        val name = firstName(displayName)
        return when (lang) {
            "english" -> if (name.isBlank())
                "Hello, I'm Wanda, your DhiTekhne helper. How are you doing today?"
            else "Hello $name, I'm Wanda, your DhiTekhne helper. How are you, $name?"
            "hindi" -> if (name.isBlank())
                "नमस्ते, मैं Wanda हूँ, आपकी DhiTekhne साथी। आप कैसे हैं आज?"
            else "नमस्ते $name, मैं Wanda हूँ, आपकी DhiTekhne साथी। आप कैसे हैं, $name?"
            else -> if (name.isBlank()) GREETING
            else "Hello $name, main Wanda, aapki DhiTekhne sathi. Kaise hain aap, $name?"
        }
    }

    /** Pehli baar khulne par greeting + follow-up, chuni hui bhasha me hi. */
    fun welcome(lang: String, displayName: String? = null): String = greeting(lang, displayName) + " " + when (lang) {
        "english" -> "Ask me about studies, coding, GATE, career or motivation — type, or tap the mic and speak."
        "hindi" -> "पढ़ाई, coding, GATE, career या प्रेरणा — जो चाहें पूछिए, लिखकर या mic दबाकर बोलकर।"
        else -> "Padhai, coding, GATE, career ya motivation — jo chaho poochho, likh kar ya mic dabakar bol kar."
    }

    /** Chat clear karne ke baad ki nayi shuruaat, chuni hui bhasha me hi. */
    fun freshStart(lang: String, displayName: String? = null): String = greeting(lang, displayName) + " " + when (lang) {
        "english" -> "Tell me, what would you like to lighten today?"
        "hindi" -> "बताइए, आज क्या हलका करना है?"
        else -> "Batao, aaj kya halka karna hai?"
    }

    // Roman Hindi ke pakke nishan. "main"/"to"/"do" jaise shabd nahi rakhe,
    // kyunki wo English me bhi aam hain aur galat gate laga sakte hain.
    private val hinglishMarkers = setOf(
        "hu", "hai", "hain", "aap", "aapki", "aapka", "aapke", "tum", "tumhe",
        "mera", "meri", "mujhe", "kya", "kyun", "kaise", "kab", "kahan",
        "yeh", "woh", "aur", "bhi", "nahi", "nahin", "mat", "karo", "karna",
        "karte", "kiya", "hoga", "hogi", "sakta", "sakte", "chahiye",
        "batao", "bataiye", "dekho", "suno", "aaj", "kal", "abhi", "phir",
        "lekin", "agar", "toh", "ka", "ki", "ke", "se", "ko", "par", "pe",
        "ek", "teen", "bahut", "thoda", "accha", "acha", "theek", "sahi",
        "galat", "samajh", "seekho", "seekhna", "padhai", "kaam", "din",
        "raat", "subah", "shaam", "dost", "sathi", "sahayak", "halka",
        "bojh", "aayi", "aaya", "gaya", "gayi", "raha", "rahi", "rahe",
        "wala", "wali", "wale", "kuch", "sab", "sabse", "pehle", "baad",
        "saath", "bina", "liye", "isliye", "kyunki", "matlab", "dhanyavaad",
        "shukriya", "chalo", "ruko", "socho", "banao", "dena", "lena",
        "milega", "milta", "hota", "hoti", "raho", "jao", "aao", "poochho",
        "poochhiye", "kijiye", "rakho", "rakhna", "jaanch", "bhugtan",
        "grahak", "raasta", "sudhaar", "roshni", "buddhi", "kaushal",
        "sawaal", "jawab", "khabar", "naukri", "taiyaari", "koshish"
    )

    private fun devanagariCount(text: String): Int =
        text.count { it in '\u0900'..'\u097F' }

    private fun latinWords(text: String): List<String> =
        Regex("[A-Za-z]+").findAll(text).map { it.value.lowercase() }.toList()

    private fun markerCount(words: List<String>): Int =
        words.count { it in hinglishMarkers }

    /**
     * Online jawab chuni hui bhasha me hai ya nahi — quality gate.
     * Hindi: kaafi Devanagari. English: Devanagari nahi, Hinglish nahi.
     * Hinglish: Devanagari nahi, par Roman Hindi ke nishan zaroor.
     * Takneeki naam (Python, GATE, SQL) har bhasha me chal sakte hain.
     */
    fun matchesLanguage(text: String, lang: String): Boolean {
        val trimmed = text.trim()
        if (trimmed.isEmpty()) return false
        val devanagari = devanagariCount(trimmed)
        val words = latinWords(trimmed)
        val markers = markerCount(words)
        return when (lang) {
            "hindi" -> {
                val latinLetters = words.sumOf { it.length }
                devanagari >= 4 &&
                    devanagari.toDouble() / (devanagari + latinLetters).coerceAtLeast(1) >= 0.30
            }
            "english" -> devanagari == 0 &&
                markers < 2 && !(markers == 1 && words.size <= 8)
            else -> devanagari == 0 && markers >= 1 &&
                (words.size <= 40 || markers >= 2)
        }
    }

    /**
     * Streaming partial saaf taur par galat bhasha me hai to use dikhao
     * mat (sochne wala nishan dikhega); antim faisla [matchesLanguage] ka.
     */
    fun clearlyWrongLanguage(text: String, lang: String): Boolean {
        val devanagari = devanagariCount(text)
        val words = latinWords(text)
        val markers = markerCount(words)
        return when (lang) {
            "hindi" -> words.size >= 8 && devanagari == 0 ||
                words.size >= 12 && devanagari.toDouble() /
                    (devanagari + words.sumOf { it.length }).coerceAtLeast(1) < 0.15
            "english" -> devanagari >= 2 || markers >= 3
            else -> devanagari >= 2 || (words.size >= 25 && markers == 0)
        }
    }

    /** Aam baatcheet ka seedha dost-jaisa jawab, bina lecture. Null = padhai wala sawal. */
    fun casualAnswer(rawQuestion: String, lang: String = "hinglish", displayName: String? = null): String? {
        val name = firstName(displayName)
        val namePart = if (name.isBlank()) "" else ", $name"
        val q = rawQuestion.trim().lowercase()
        fun pick(en: String, hi: String, hg: String) =
            if (lang == "english") en else if (lang == "hindi") hi else hg
        return when {
            q.length < 60 && containsAny(q, "how are you", "how r u", "how's it going", "kya haal", "kaise ho", "kaisi ho", "क्या हाल", "कैसे हो", "कैसी हो") ->
                pick("I'm doing well, thank you! How are you$namePart?",
                    "मैं ठीक हूँ, धन्यवाद! आप कैसे हैं$namePart?",
                    "Main theek hu, dhanyavaad! Aap kaise hain$namePart?")
            q.trimEnd('.', '!', ' ') in listOf("hi", "hello", "hey", "namaste", "नमस्ते", "good morning", "good afternoon", "good evening", "hi wanda", "hello wanda") ->
                pick("Hello$namePart! I'm Wanda. How are you$namePart?",
                    "नमस्ते$namePart! मैं Wanda हूँ। आप कैसे हैं$namePart?",
                    "Hello$namePart! Main Wanda hu. Aap kaise hain$namePart?")
            q.length < 30 && (q.startsWith("thank") || q.startsWith("shukriya") || q.startsWith("dhanyavaad") || q.startsWith("धन्यवाद") || q.startsWith("शुक्रिया")) && !containsAny(q, "samjhao", "batao", "explain", "seekhna") ->
                pick("You're welcome! Happy to help.", "आपका स्वागत है! मदद करके खुशी हुई।", "Dhanyavaad! Madad karke khushi hui.")
            q.trimEnd('.', '!', ' ') in listOf("bye", "goodbye", "see you", "alvida", "अलविदा", "good night", "शुभ रात्रि") ->
                pick("See you soon. Take care!", "फिर मिलेंगे। अपना ख्याल रखिए!", "Phir milenge. Apna khayal rakhna!")
            containsAny(q, "who are you", "your name", "tum kaun ho", "tumhara naam", "तुम कौन हो", "तुम्हारा नाम") ->
                pick("I'm Wanda, your DhiTekhne helper. Ask me anything — studies, career, or just a chat.",
                    "मैं Wanda हूँ, आपकी DhiTekhne साथी। कुछ भी पूछिए — पढ़ाई, career, या बस बातचीत।",
                    "Main Wanda hu, aapki DhiTekhne sahayak. Kuch bhi poochhiye — padhai, career, ya samanya baatcheet.")
            q.length < 50 && containsAny(q, "joke", "hasao", "चुटकुला", "हंसाओ") ->
                pick("Why did the developer go broke? He used up all his cache!",
                    "प्रोग्रामर बैंक क्यों गया? उसका कैश खत्म हो गया था!",
                    "Programmer bank kyun gaya? Uska cache khatam ho gaya tha!")
            q in listOf("ok", "okay", "theek hai", "thik hai", "ठीक है", "accha", "achha", "अच्छा", "hmm", "hm") ->
                pick("Okay! What would you like to do next?", "ठीक है! आगे क्या करना चाहेंगे?", "Theek hai! Aage kya karna hai?")
            else -> null
        }
    }

    fun answer(rawQuestion: String, lang: String = "hinglish", displayName: String? = null): String {
        casualAnswer(rawQuestion, lang, displayName)?.let { return it }
        val q = rawQuestion.lowercase()
        if (lang == "english") return englishAnswer(q)
        if (lang == "hindi") return hindiAnswer(q)
        return when {
            containsAny(q, "dhitekhne", "naam ka matlab", "naam kyu", "name meaning", "kaizen", "lumiere", "lumière") ->
                "DhiTekhne naam paanch bhasha ki kahani hai: Sanskrit Dhi matlab buddhi, Greek Techne matlab " +
                    "kala aur kaushal, Hindi Marg matlab raasta, Japanese Kaizen matlab roz thoda sudhaar — " +
                    "isiliye app me Aaj ka lakshya hai — aur French Lumière matlab roshni, jo logo ke roshni " +
                    "bindu aur meri madad me dikhti hai. Buddhi aur kaushal se apna raasta banao, roz sudhro, roshni ki taraf badho."

            containsAny(q, "premium", "pro plan", "payment", "upi", "certificate") ->
                "Core learning hamesha free hai. Premium ₹199/month aur Pro ₹499/month Plans section se UPI se hota hai. " +
                    "Sign in karke payment ke baad transaction / UTR ID bhejo: 72 ghante ka provisional access " +
                    "turant account par shuru hoga, jaanch approve hone par poora 30 din sakriya hoga. " +
                    "Premium tools website par account se khulte hain; app me account status dikhta hai. Naye grahak ko activation code nahi chahiye."
            containsAny(q, "roadmap", "shuru", "start", "kaise seekhu", "study plan", "padhai plan") ->
                "Chhota plan rakho: pehle ek track chuno (Data Science, Data Engineering ya Analyst), " +
                    "phir roz ek topic aur ek coding problem. Home screen ke Roadmap section me " +
                    "tumhara hafta-wise plan ban jayega. Ek din me sab nahi, roz thoda pakka."

            containsAny(q, "gate") ->
                "GATE ke liye teen cheezein: concepts saaf, purane sawaal (PYQ) roz, aur har hafte ek mock test. " +
                    "DhiTekhne ke Practice section me GATE drills milenge. Galtiyon ki copy banao, wahi sabse tez teacher hai."

            containsAny(q, "dsa", "leetcode", "coding", "problem") ->
                "DSA ka sahi tareeka: pehle array aur string, phir two-pointer aur sliding window, " +
                    "phir tree aur graph. Roz 2 problem, lekin samajh kar. Coding tab me drills taiyaar hain."

            containsAny(q, "job", "interview", "career", "naukri") ->
                "Job ke liye teen stambh: ek mazboot skill, dikhane layak project, aur interview practice. " +
                    "Career Hub me mock interview aur portfolio ki madad milegi. Resume me wahi likho jo sach me kiya hai."

            containsAny(q, "motivat", "thak", "haar", "man nahi", "stress", "peace", "refresh") ->
                "Thakna galat nahi hai, ruk jana galat hai. 2 minute aankhein band karo, gehri saans lo, " +
                    "phir sirf aaj ka ek chhota kaam chuno. Peace section me breathing aur motivation milega. " +
                    "Main yahin hu, bojh baant lo."

            containsAny(q, "download", "app", "install") ->
                "DhiTekhne app ka naya version hamesha GitHub Releases se milta hai. " +
                    "Purani debug app ho to ek baar uninstall karke nayi lagana, phir update aaram se lagega."

            containsAny(q, "sign in", "login", "account") ->
                "Sign in app khulte hi Google account se hota hai. Agar dikkat aaye to internet check karo " +
                    "aur app dobara kholo. Tumhara data tumhara hai — profile se kabhi bhi delete kar sakte ho."

            containsAny(q, "data science", "machine learning", "ml", "python") ->
                "Data Science ki neev: Python, phir statistics, phir machine learning. " +
                    "Home ke topics isi order me bane hain. Notebook section me haath se chala kar seekho, sirf padhna kaafi nahi."

            containsAny(q, "hello", "hi", "namaste", "kaun ho", "wanda") ->
                "$GREETING Padhai, coding, GATE, career ya motivation — jo chaho poochho."

            containsAny(q, "sql", "database") ->
                "SQL seekhne ka sahi kram: SELECT aur WHERE, phir JOIN, phir GROUP BY, phir window function. " +
                    "Learn section me SQL ka Guide, Video aur Practice ek saath milega. Roz 5 query haath se likho."

            containsAny(q, "vibe", "ai se code", "prompt") ->
                "Vibe coding matlab AI ke saath code karna, par jaanch tumhari. Pehle saaf prompt likho, " +
                    "phir code padho, test chalao, galti sudharo. Bina samjhe copy karna advanced nahi banata."

            containsAny(q, "hackathon") ->
                "Hackathon me jeet plan se hoti hai: chhoti team, saaf problem, pehle din demo ka khaaka. " +
                    "Career section ke Hackathon Guide me poora 24-48 ghante ka plan milega."

            containsAny(q, "news", "khabar", "ai launch") ->
                "Taaza khabar ke liye News section kholo — wahan official srot ki headline, tareekh aur link milta hai. " +
                    "Apni khabar bhejni ho to 'Khabar bhejo' se bhejo, jaanch ke baad hi chhapegi."

            containsAny(q, "premium", "plan", "payment", "upi", "certificate") ->
                "Core learning hamesha free hai. Premium ₹199 aur Pro ₹499 Plans section se UPI se hota hai. " +
                    "Sign in karke payment ke baad transaction / UTR ID bhejo: 72 ghante ka provisional access " +
                    "turant tumhare account par shuru hoga, aur jaanch approve hone par poora 30 din ka mahina " +
                    "usi account par sakriya hoga. Naye grahak ko activation code nahi chahiye. " +
                    "Certificate ke liye pehle profile share karo, naam aur progress usi par aayega."

            containsAny(q, "legend", "motivation wala", "prerna") ->
                "Refreshment section me duniya bhar ke 51 Legend hain, har ek ke desh ke saath — Bharat, Canada, Japan, " +
                    "America, France, China sab. Card tap karo, seekh aur aaj ka action milega."

            else ->
                "Samajh gayi. Seedha jawab ye hai: pehle sawaal ko chhote hisso me baantiye, " +
                    "phir jo hissa sabse zaroori hai wahi aaj karo. Thoda aur batao — ye padhai, coding, " +
                    "career ya roz ki zindagi se juda hai? Main usi hisaab se sahi raasta dungi."
        }
    }

    private fun englishAnswer(q: String): String = when {
        containsAny(q, "dhitekhne", "name meaning", "kaizen", "lumiere", "lumière") -> "DhiTekhne carries five languages: Sanskrit Dhi (wisdom), Greek Techne (craft and skill), Hindi Marg (the path), Japanese Kaizen (small daily improvement — that is why the app has a daily goal), and French Lumière (light, seen in the logo's light dot and in my help). Build your path with wisdom and craft, improve daily, move toward the light."
        containsAny(q, "gate") -> "For GATE: clear concepts, previous-year questions daily, and one mock test every week. GATE drills are in the Practice section."
        containsAny(q, "dsa", "leetcode", "coding", "problem") -> "For DSA: start with arrays and strings, then two pointers and sliding window, then trees and graphs. Two problems a day, understood properly."
        containsAny(q, "job", "interview", "career") -> "For a job: one strong skill, a project you can show, and interview practice. The Career Hub helps with mock interviews and portfolio."
        containsAny(q, "roadmap", "start", "plan", "learn") -> "Keep a small plan: pick one track, then one topic and one coding problem daily. Your week-wise plan is in the Roadmap section."
        containsAny(q, "motivat", "tired", "stress") -> "Feeling tired is fine; stopping is not. Rest two minutes, breathe, then pick one small task for today. I'm right here."
        containsAny(q, "python", "data science", "machine learning", "ml") -> "Start with Python, then statistics, then machine learning. Learn by running code in the Notebook section."
        containsAny(q, "sql", "database") -> "SQL order: SELECT and WHERE, then JOIN, then GROUP BY, then window functions. Write five queries by hand daily."
        containsAny(q, "premium", "plan", "payment", "upi") -> "Core learning is always free. Premium is ₹199 and Pro is ₹499, paid by UPI from the Plans section. Sign in and submit your transaction / UTR ID after payment: 72-hour provisional access starts on your account immediately, and after verification the full 30 days are activated on the same account. New customers do not need an activation code."
        else -> "Got it. Let me answer directly: break the question into small parts and do the most important part today. Tell me a little more — is this about studies, coding, career, or daily life?"
    }

    private fun hindiAnswer(q: String): String = when {
        containsAny(q, "dhitekhne", "नाम का मतलब", "kaizen", "lumière") -> "DhiTekhne नाम पाँच भाषा की कहानी है: संस्कृत Dhi मतलब बुद्धि, Greek Techne मतलब कला और कौशल, Hindi Marg मतलब रास्ता, Japanese Kaizen मतलब रोज़ थोड़ा सुधार — इसीलिए app में आज का लक्ष्य है — और French Lumière मतलब रोशनी, जो logo के रोशनी बिंदु और मेरी मदद में दिखती है।"
        containsAny(q, "gate", "गेट") -> "GATE के लिए: concepts साफ़ रखो, रोज़ पिछले साल के सवाल लगाओ, हर हफ़्ते एक mock test दो। Practice हिस्से में GATE drills मिलेंगे।"
        containsAny(q, "dsa", "coding", "कोडिंग") -> "DSA के लिए: पहले array और string, फिर two-pointer और sliding window, फिर tree और graph। रोज़ 2 सवाल, समझकर।"
        containsAny(q, "job", "interview", "career", "नौकरी") -> "नौकरी के लिए: एक मज़बूत skill, दिखाने लायक project, और interview अभ्यास। Career Hub में mock interview की मदद मिलेगी।"
        containsAny(q, "roadmap", "शुरू", "plan", "सीख") -> "छोटा plan रखो: पहले एक track चुनो, फिर रोज़ एक topic और एक coding सवाल। हफ़्ते-वार plan Roadmap हिस्से में बनेगा।"
        containsAny(q, "motivat", "थक", "stress") -> "थकना गलत नहीं है, रुक जाना गलत है। 2 minute आराम करो, फिर आज का एक छोटा काम चुनो। मैं यहीं हूँ।"
        containsAny(q, "python", "पायथन", "data science") -> "पहले Python, फिर statistics, फिर machine learning। Notebook हिस्से में code चलाकर सीखो।"
        containsAny(q, "sql", "database") -> "SQL का क्रम: SELECT और WHERE, फिर JOIN, फिर GROUP BY, फिर window function। रोज़ 5 query हाथ से लिखो।"
        containsAny(q, "premium", "plan", "payment", "upi", "योजना", "भुगतान") -> "मुख्य पढ़ाई हमेशा मुफ़्त है। Premium ₹199 और Pro ₹499 Plans हिस्से से UPI से होते हैं। साइन इन करके भुगतान के बाद लेनदेन / UTR ID भेजिए: आपके खाते पर तुरंत 72 घंटे की अस्थायी पहुँच शुरू होगी, और जाँच स्वीकृत होने पर उसी खाते पर पूरे 30 दिन सक्रिय होंगे। नए ग्राहक को सक्रियण कोड नहीं चाहिए।"
        else -> "समझ गई। सीधा जवाब यह है: सवाल को छोटे हिस्सों में बाँटो और सबसे ज़रूरी हिस्सा आज करो। थोड़ा और बताइए — यह पढ़ाई, coding, career या रोज़ की ज़िंदगी से जुड़ा है?"
    }

    private fun containsAny(text: String, vararg keys: String): Boolean =
        keys.any { text.contains(it) }
}
