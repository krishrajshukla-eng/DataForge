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

    fun greeting(lang: String): String = when (lang) {
        "english" -> "Hello, I'm Wanda, your DhiTekhne helper. How are you doing today?"
        "hindi" -> "नमस्ते, मैं Wanda हूँ, आपकी DhiTekhne साथी। आप कैसे हैं आज?"
        else -> GREETING
    }

    /** Aam baatcheet ka seedha dost-jaisa jawab, bina lecture. Null = padhai wala sawal. */
    fun casualAnswer(rawQuestion: String, lang: String = "hinglish"): String? {
        val q = rawQuestion.trim().lowercase()
        fun pick(en: String, hi: String, hg: String) =
            if (lang == "english") en else if (lang == "hindi") hi else hg
        return when {
            q.length < 60 && containsAny(q, "how are you", "how r u", "how's it going", "kya haal", "kaise ho", "kaisi ho", "क्या हाल", "कैसे हो", "कैसी हो") ->
                pick("I'm doing well, thank you! How are you doing today?",
                    "मैं ठीक हूँ, धन्यवाद! आप कैसे हैं आज?",
                    "Main theek hu, dhanyavaad! Aap kaise hain aaj?")
            q.length < 40 && (q.startsWith("hi") || q.startsWith("hello") || q.startsWith("hey") ||
                q.startsWith("namaste") || q.startsWith("नमस्ते") || q.startsWith("good morning") ||
                q.startsWith("good afternoon") || q.startsWith("good evening")) ->
                pick("Hello! I'm Wanda. How are you doing today?",
                    "नमस्ते! मैं Wanda हूँ। आप कैसे हैं आज?",
                    "Hello! Main Wanda hu. Aap kaise hain aaj?")
            q.length < 40 && containsAny(q, "thank", "shukriya", "dhanyavaad", "धन्यवाद", "शुक्रिया") ->
                pick("You're welcome! Happy to help.", "आपका स्वागत है! मदद करके खुशी हुई।", "Dhanyavaad! Madad karke khushi hui.")
            q.length < 40 && containsAny(q, "bye", "goodbye", "see you", "alvida", "अलविदा", "good night", "शुभ रात्रि") ->
                pick("See you soon. Take care!", "फिर मिलेंगे। अपना ख्याल रखिए!", "Phir milenge. Apna khayal rakhna!")
            containsAny(q, "who are you", "your name", "tum kaun ho", "tumhara naam", "तुम कौन हो", "तुम्हारा नाम") ->
                pick("I'm Wanda, your DhiTekhne helper. Ask me anything — studies, career, or just a chat.",
                    "मैं Wanda हूँ, आपकी DhiTekhne साथी। कुछ भी पूछिए — पढ़ाई, career, या बस बातचीत।",
                    "Main Wanda hu, aapki DhiTekhne sahayak. Kuch bhi poochhiye — padhai, career, ya samanya baatcheet.")
            q.length < 50 && containsAny(q, "joke", "hasao", "चुटकुला", "हंसाओ") ->
                pick("Why did the developer go broke? He used up all his cache!",
                    "Programmer bank kyun gaya? Uska cache khatam ho gaya tha!",
                    "Programmer bank kyun gaya? Uska cache khatam ho gaya tha!")
            q in listOf("ok", "okay", "theek hai", "thik hai", "ठीक है", "accha", "achha", "अच्छा", "hmm", "hm") ->
                pick("Okay! What would you like to do next?", "ठीक है! आगे क्या करना चाहेंगे?", "Theek hai! Aage kya karna hai?")
            else -> null
        }
    }

    fun answer(rawQuestion: String, lang: String = "hinglish"): String {
        casualAnswer(rawQuestion, lang)?.let { return it }
        val q = rawQuestion.lowercase()
        if (lang == "english") return englishAnswer(q)
        if (lang == "hindi") return hindiAnswer(q)
        return when {
            containsAny(q, "dhitekhne", "naam ka matlab", "naam kyu", "name meaning", "kaizen", "lumiere", "lumière") ->
                "DhiTekhne naam paanch bhasha ki kahani hai: Sanskrit Dhi matlab buddhi, Greek Techne matlab " +
                    "kala aur kaushal, Hindi Marg matlab raasta, Japanese Kaizen matlab roz thoda sudhaar — " +
                    "isiliye app me Aaj ka lakshya hai — aur French Lumière matlab roshni, jo logo ke roshni " +
                    "bindu aur meri madad me dikhti hai. Buddhi aur kaushal se apna raasta banao, roz sudhro, roshni ki taraf badho."

            containsAny(q, "roadmap", "shuru", "start", "kaise seekhu", "plan") ->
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
                "Core learning hamesha free hai. Premium ₹199 aur Pro ₹499 Plans section se UPI se hota hai; " +
                    "payment ke baad transaction ID bhejo, jaanch ke baad activation code milega. " +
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
        containsAny(q, "premium", "plan", "payment", "upi") -> "Core learning is always free. Premium and Pro are paid by UPI from the Plans section; after payment you get an activation code."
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
        containsAny(q, "premium", "payment", "upi") -> "मुख्य पढ़ाई हमेशा मुफ़्त है। Premium और Pro Plans हिस्से से UPI से होते हैं; भुगतान के बाद activation code मिलता है।"
        else -> "समझ गई। सीधा जवाब यह है: सवाल को छोटे हिस्सों में बाँटो और सबसे ज़रूरी हिस्सा आज करो। थोड़ा और बताइए — यह पढ़ाई, coding, career या रोज़ की ज़िंदगी से जुड़ा है?"
    }

    private fun containsAny(text: String, vararg keys: String): Boolean =
        keys.any { text.contains(it) }
}
