package com.example.data.ai

/**
 * Wanda ke jawab ko bolne layak saaf karta hai: markdown, emoji aur link
 * hatata hai, aam Roman Hindi shabdon ko Devanagari me badalta hai taaki
 * Hindi awaaz unhe sahi uchchaaran se bole, aur lambe jawab ko chhote
 * tukdo me baantta hai. Koi data bahar nahi jata.
 */
object SpeechText {

    private val romanHindi = mapOf(
        "main" to "मैं", "mein" to "में", "hu" to "हूँ", "ho" to "हो", "hai" to "है",
        "hain" to "हैं", "aap" to "आप", "aapki" to "आपकी", "aapka" to "आपका",
        "aapke" to "आपके", "tum" to "तुम", "tumhe" to "तुम्हें", "mera" to "मेरा",
        "meri" to "मेरी", "mujhe" to "मुझे", "kya" to "क्या", "kyun" to "क्यों",
        "kaise" to "कैसे", "kab" to "कब", "kahan" to "कहाँ", "yeh" to "यह",
        "ye" to "ये", "woh" to "वह", "wo" to "वो", "aur" to "और", "bhi" to "भी",
        "nahi" to "नहीं", "nahin" to "नहीं", "mat" to "मत", "kar" to "कर",
        "karo" to "करो", "karna" to "करना", "karte" to "करते", "kiya" to "किया",
        "hoga" to "होगा", "hogi" to "होगी", "sakta" to "सकता", "sakte" to "सकते",
        "chahiye" to "चाहिए", "batao" to "बताओ", "bata" to "बता", "dekho" to "देखो",
        "sunno" to "सुनो", "suno" to "सुनो", "aaj" to "आज", "kal" to "कल",
        "abhi" to "अभी", "phir" to "फिर", "lekin" to "लेकिन", "agar" to "अगर",
        "toh" to "तो", "to" to "तो", "se" to "से", "ko" to "को", "ka" to "का",
        "ki" to "की", "ke" to "के", "par" to "पर", "pe" to "पे", "ek" to "एक",
        "do" to "दो", "teen" to "तीन", "bahut" to "बहुत", "thoda" to "थोड़ा",
        "accha" to "अच्छा", "acha" to "अच्छा", "theek" to "ठीक", "sahi" to "सही",
        "galat" to "गलत", "samajh" to "समझ", "seekho" to "सीखो", "seekhna" to "सीखना",
        "padhai" to "पढ़ाई", "kaam" to "काम", "din" to "दिन", "raat" to "रात",
        "subah" to "सुबह", "shaam" to "शाम", "dost" to "दोस्त", "sathi" to "साथी",
        "halka" to "हलका", "bojh" to "बोझ", "aayi" to "आई", "aaya" to "आया",
        "gaya" to "गया", "gayi" to "गई", "raha" to "रहा", "rahi" to "रही",
        "rahe" to "रहे", "wala" to "वाला", "wali" to "वाली", "wale" to "वाले",
        "kuch" to "कुछ", "sab" to "सब", "sabse" to "सबसे", "pehle" to "पहले",
        "baad" to "बाद", "saath" to "साथ", "bina" to "बिना", "liye" to "लिए",
        "isliye" to "इसलिए", "kyunki" to "क्योंकि", "matlab" to "मतलब",
        "dhanyavaad" to "धन्यवाद", "shukriya" to "शुक्रिया", "namaste" to "नमस्ते",
        "chalo" to "चलो", "rukho" to "रुको", "ruko" to "रुको", "socho" to "सोचो",
        "banao" to "बनाओ", "bana" to "बना", "dena" to "देना", "lena" to "लेना",
        "milega" to "मिलेगा", "milta" to "मिलता", "hota" to "होता", "hoti" to "होती",
        "raho" to "रहो", "jao" to "जाओ", "aao" to "आओ", "khelo" to "खेलो"
    )

    private val techPronunciation = listOf(
        Regex("(?i)\\bLeetCode\\b") to "Leet Code",
        Regex("(?i)\\bHackerRank\\b") to "Hacker Rank",
        Regex("(?i)\\bGitHub\\b") to "Git Hub",
        Regex("\\bAI\\b") to "A I",
        Regex("\\bDSA\\b") to "D S A",
        Regex("\\bSQL\\b") to "S Q L",
        Regex("\\bGATE\\b") to "Gate",
        Regex("(?i)\\bJavaScript\\b") to "Java Script"
    )

    // Sirf Hindi/Hinglish awaaz ke liye Devanagari uchchaaran; English me
    // asal English naam hi bole jayein.
    private val hindiTechPronunciation = listOf(
        Regex("(?i)\\bPython\\b") to "पाइथन",
        Regex("(?i)\\bKotlin\\b") to "कोटलिन"
    )

    fun clean(raw: String, lang: String = "hinglish"): String {
        var text = raw
        // Code block aur link bolne ke kaam ke nahi.
        text = text.replace(Regex("```[\\s\\S]*?```"), " ")
        text = text.replace(Regex("\\[([^\\]]+)]\\([^)]*\\)"), "$1")
        text = text.replace(Regex("https?://\\S+"), " ")
        // Markdown nishan hatao.
        text = text.replace(Regex("[#>*_`~|]"), " ")
        text = text.replace(Regex("(?m)^\\s*[-•]\\s+"), " ")
        // Emoji aur sajawati chinh hatao.
        text = text.replace(
            Regex("[\\u2600-\\u27BF\\uFE0F\\uD83C-\\uD83E\\uDC00-\\uDFFF\\u2B00-\\u2BFF]"),
            " "
        )
        // DhiTekhne ka sahi uchchaaran bhasha ke hisaab se:
        // English me "Dhi Tekhne", Hindi/Hinglish awaaz me "धी टेखने".
        text = Regex("(?i)\\bDhiTekhne\\b").replace(
            text,
            if (lang == "english") "Dhi Tekhne" else "धी टेखने"
        )
        techPronunciation.forEach { (pattern, replacement) ->
            text = pattern.replace(text, replacement)
        }
        if (lang != "english") {
            hindiTechPronunciation.forEach { (pattern, replacement) ->
                text = pattern.replace(text, replacement)
            }
        }
        // Aam Roman Hindi shabd Devanagari me, taaki Hindi awaaz sahi bole.
        // English chuna ho to bilkul nahi badlo.
        if (lang != "english") {
            text = Regex("[A-Za-z]+").replace(text) { match ->
                romanHindi[match.value.lowercase()] ?: match.value
            }
        }
        return text.replace(Regex("\\s+"), " ").trim()
    }

    /** Lambe jawab ko vaakya-dar-vaakya chhote tukdo me baanto. */
    fun chunks(raw: String, maxChars: Int = 180, lang: String = "hinglish"): List<String> {
        val cleaned = clean(raw, lang)
        if (cleaned.isEmpty()) return emptyList()
        val sentences = cleaned.split(Regex("(?<=[.!?।])\\s+")).filter { it.isNotBlank() }
        val result = mutableListOf<String>()
        var current = StringBuilder()
        fun flush() {
            if (current.isNotEmpty()) {
                result.add(current.toString().trim())
                current = StringBuilder()
            }
        }
        for (sentence in sentences) {
            if (sentence.length > maxChars) {
                flush()
                sentence.split(" ").forEach { word ->
                    if (current.length + word.length + 1 > maxChars) flush()
                    if (current.isNotEmpty()) current.append(" ")
                    current.append(word)
                }
                flush()
            } else if (current.length + sentence.length + 1 > maxChars) {
                flush()
                current.append(sentence)
            } else {
                if (current.isNotEmpty()) current.append(" ")
                current.append(sentence)
            }
        }
        flush()
        return result
    }
}
