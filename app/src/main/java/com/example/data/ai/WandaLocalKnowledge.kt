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
        "Hello, main Wanda, aapki DataForge sathi, aapke career ka bojh halka karne aayi hu."

    fun answer(rawQuestion: String): String {
        val q = rawQuestion.lowercase()
        return when {
            containsAny(q, "roadmap", "shuru", "start", "kaise seekhu", "plan") ->
                "Chhota plan rakho: pehle ek track chuno (Data Science, Data Engineering ya Analyst), " +
                    "phir roz ek topic aur ek coding problem. Home screen ke Roadmap section me " +
                    "tumhara hafta-wise plan ban jayega. Ek din me sab nahi, roz thoda pakka."

            containsAny(q, "gate") ->
                "GATE ke liye teen cheezein: concepts saaf, purane sawaal (PYQ) roz, aur har hafte ek mock test. " +
                    "DataForge ke Practice section me GATE drills milenge. Galtiyon ki copy banao, wahi sabse tez teacher hai."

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
                "DataForge app ka naya version hamesha GitHub Releases se milta hai. " +
                    "Purani debug app ho to ek baar uninstall karke nayi lagana, phir update aaram se lagega."

            containsAny(q, "sign in", "login", "account") ->
                "Sign in app khulte hi Google account se hota hai. Agar dikkat aaye to internet check karo " +
                    "aur app dobara kholo. Tumhara data tumhara hai — profile se kabhi bhi delete kar sakte ho."

            containsAny(q, "data science", "machine learning", "ml", "python") ->
                "Data Science ki neev: Python, phir statistics, phir machine learning. " +
                    "Home ke topics isi order me bane hain. Notebook section me haath se chala kar seekho, sirf padhna kaafi nahi."

            containsAny(q, "hello", "hi", "namaste", "kaun ho", "wanda") ->
                "$GREETING Padhai, coding, GATE, career ya motivation — jo chaho poochho."

            else ->
                "Ye sawal online AI se behtar samjhega, aur wo abhi uplabdh nahi hai. " +
                    "Tab tak tum roadmap, GATE, DSA, career ya motivation par kuch poochho — " +
                    "main yahin se madad kar dungi."
        }
    }

    private fun containsAny(text: String, vararg keys: String): Boolean =
        keys.any { text.contains(it) }
}
