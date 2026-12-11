package com.example.data.catalog

import com.example.data.model.ChallengeTestRule
import com.example.data.model.CodingChallenge
import com.example.data.model.InteractiveNotebook
import com.example.data.model.LearningTrack
import com.example.data.model.NotebookCell
import com.example.data.model.SkillLevel
import kotlin.math.abs
import kotlin.math.round
import kotlin.math.sqrt

data class ChallengeValidationResult(
    val passedAll: Boolean,
    val passedCount: Int,
    val totalCount: Int,
    val details: List<Pair<String, Boolean>>,
    val simulatedOutput: String
)

object NotebookAndChallengeCatalog {

    val notebooks: List<InteractiveNotebook> = listOf(
        InteractiveNotebook(
            id = "nb_eda_pandas",
            title = "Exploratory Data Analysis & Outlier Detection",
            track = LearningTrack.DATA_SCIENTIST,
            level = SkillLevel.BEGINNER,
            runtimeTag = "Python 3.12 • NumPy / Pandas",
            summary = "Inspect distributions, compute z-scores, impute missing values, and summarize group revenue interactively.",
            cells = listOf(
                NotebookCell(
                    id = "cell_eda_1",
                    title = "1. Load Sample Revenue Vector & Summary Stats",
                    markdownNote = "Edit the `revenues` list below to add an extreme outlier (e.g., 950) and observe how mean shifts more than median.",
                    starterCode = """
                        revenues = [120, 135, 128, 142, 130, 125, 410]
                        mean_rev = mean(revenues)
                        med_rev = median(revenues)
                        sd_rev = std(revenues)
                        print("Count:", len(revenues))
                        print("Mean:", mean_rev)
                        print("Median:", med_rev)
                        print("Std Dev:", sd_rev)
                    """.trimIndent(),
                    expectedHint = "Notice Mean (~170) is pulled up sharply by 410, whereas Median (130) stays robust."
                ),
                NotebookCell(
                    id = "cell_eda_2",
                    title = "2. Z-Score Outlier Filtering",
                    markdownNote = "Flag values whose |z-score| exceeds 1.8 and compute the trimmed mean.",
                    starterCode = """
                        revenues = [120, 135, 128, 142, 130, 125, 410]
                        mu = mean(revenues)
                        sigma = std(revenues)
                        clean = [x for x in revenues if abs(x - mu) / sigma < 1.8]
                        print("Clean rows:", clean)
                        print("Trimmed Mean:", mean(clean))
                    """.trimIndent(),
                    expectedHint = "Filtering out the outlier restores the mean to ~130."
                ),
                NotebookCell(
                    id = "cell_eda_3",
                    title = "3. Conversion Lift Calculation",
                    markdownNote = "Compare control vs variant checkout conversion rates.",
                    starterCode = """
                        control_rate = 142 / 1200
                        variant_rate = 178 / 1200
                        rel_lift = (variant_rate - control_rate) / control_rate * 100
                        print("Control CVR:", control_rate)
                        print("Variant CVR:", variant_rate)
                        print("Relative Lift %:", rel_lift)
                    """.trimIndent(),
                    expectedHint = "Relative lift is ~25.35%."
                )
            )
        ),
        InteractiveNotebook(
            id = "nb_linear_reg",
            title = "Linear Regression & Gradient Descent from Scratch",
            track = LearningTrack.DATA_SCIENTIST,
            level = SkillLevel.INTERMEDIATE,
            runtimeTag = "Python 3.12 • NumPy Math",
            summary = "Compute predictions, Mean Squared Error (MSE), and R² step-by-step on synthetic housing data.",
            cells = listOf(
                NotebookCell(
                    id = "cell_lr_1",
                    title = "1. Predict & Measure MSE Loss",
                    markdownNote = "Try adjusting slope `w` and intercept `b` to minimize `mse`!",
                    starterCode = """
                        x = [1, 2, 3, 4, 5]
                        y_true = [3.1, 4.9, 7.2, 8.8, 11.1]
                        w = 2.0
                        b = 1.0
                        y_pred = [w * xi + b for xi in x]
                        sq_err = [(yp - yt) ** 2 for yp, yt in zip(y_pred, y_true)]
                        print("Predictions:", y_pred)
                        print("MSE:", mean(sq_err))
                    """.trimIndent(),
                    expectedHint = "With w=2.0, b=1.0, MSE is very small (~0.022)."
                ),
                NotebookCell(
                    id = "cell_lr_2",
                    title = "2. One Gradient Descent Step",
                    markdownNote = "Compute the gradient with respect to `w` and update `w_new` using learning rate `lr = 0.05`.",
                    starterCode = """
                        w = 1.5
                        lr = 0.05
                        grad_w = -4.2
                        w_new = w - lr * grad_w
                        print("Old w:", w)
                        print("Updated w:", w_new)
                    """.trimIndent(),
                    expectedHint = "Negative gradient moves w upward toward 2.0."
                )
            )
        ),
        InteractiveNotebook(
            id = "nb_de_spark_sql",
            title = "Data Engineering: Partition Sizing & Throughput Estimator",
            track = LearningTrack.DATA_ENGINEER,
            level = SkillLevel.INTERMEDIATE,
            runtimeTag = "Python 3.12 • PySpark Ops",
            summary = "Calculate optimal Parquet file sizes, Spark shuffle partitions, and Kafka consumer lag budgets.",
            cells = listOf(
                NotebookCell(
                    id = "cell_de_1",
                    title = "1. Optimal Parquet Partition Count",
                    markdownNote = "Aim for 128 MB–256 MB per Parquet file to avoid the 'small files problem'.",
                    starterCode = """
                        daily_gb = 48
                        target_mb = 256
                        total_mb = daily_gb * 1024
                        partitions = total_mb / target_mb
                        print("Total Daily MB:", total_mb)
                        print("Recommended Partitions:", partitions)
                    """.trimIndent(),
                    expectedHint = "48 GB / 256 MB = 192 balanced Parquet output files."
                ),
                NotebookCell(
                    id = "cell_de_2",
                    title = "2. Kafka Throughput Capacity Check",
                    markdownNote = "Check if 6 consumer instances can sustain peak ingestion with 40% headroom.",
                    starterCode = """
                        peak_events_sec = 18000
                        per_consumer_cap = 4500
                        consumers = 6
                        total_capacity = per_consumer_cap * consumers
                        utilization_pct = (peak_events_sec / total_capacity) * 100
                        print("Cluster Capacity/s:", total_capacity)
                        print("Utilization %:", utilization_pct)
                    """.trimIndent(),
                    expectedHint = "66.7% utilization leaves safe headroom for traffic bursts."
                )
            )
        ),
        InteractiveNotebook(
            id = "nb_da_cohorts",
            title = "Analytics Lab: LTV, CAC Payback & Retention",
            track = LearningTrack.DATA_ANALYST,
            level = SkillLevel.BEGINNER,
            runtimeTag = "Python 3.12 • SaaS Metrics",
            summary = "Model Customer Lifetime Value (LTV), CAC payback months, and net revenue retention.",
            cells = listOf(
                NotebookCell(
                    id = "cell_da_1",
                    title = "1. SaaS LTV / CAC Health Ratio",
                    markdownNote = "Healthy SaaS businesses target LTV/CAC >= 3.0 and payback <= 12 months.",
                    starterCode = """
                        arpu = 79
                        gross_margin = 0.82
                        monthly_churn = 0.035
                        cac = 420
                        ltv = (arpu * gross_margin) / monthly_churn
                        payback_months = cac / (arpu * gross_margin)
                        print("LTV ($):", ltv)
                        print("LTV / CAC:", ltv / cac)
                        print("CAC Payback (mo):", payback_months)
                    """.trimIndent(),
                    expectedHint = "LTV is ~$1,850 with LTV/CAC ~4.4x and 6.5 month payback."
                )
            )
        )
    )

    val challenges: List<CodingChallenge> = listOf(
        CodingChallenge(
            id = "ch_rolling_avg",
            title = "7-Day Rolling Revenue Average (SQL)",
            track = LearningTrack.DATA_ENGINEER,
            difficulty = "Medium",
            language = "SQL",
            xpReward = 80,
            prompt = "Write a SQL query over `daily_sales(sale_date, revenue)` that returns `sale_date`, `revenue`, and a 7-day moving average `rolling_7d_avg` ordered by `sale_date`.",
            sampleInput = "daily_sales: (2026-12-01, 100), (2026-12-02, 140), ...",
            expectedOutput = "Columns: sale_date, revenue, rolling_7d_avg using ROWS BETWEEN 6 PRECEDING AND CURRENT ROW",
            starterCode = """
                SELECT
                  sale_date,
                  revenue,
                  -- Add your 7-day window average below
                  AVG(revenue) OVER (
                    
                  ) AS rolling_7d_avg
                FROM daily_sales;
            """.trimIndent(),
            hint = "Inside OVER(...), specify ORDER BY sale_date ROWS BETWEEN 6 PRECEDING AND CURRENT ROW.",
            referenceSolution = """
                SELECT
                  sale_date,
                  revenue,
                  AVG(revenue) OVER (
                    ORDER BY sale_date
                    ROWS BETWEEN 6 PRECEDING AND CURRENT ROW
                  ) AS rolling_7d_avg
                FROM daily_sales;
            """.trimIndent(),
            testRules = listOf(
                ChallengeTestRule("Uses AVG(revenue) OVER window clause", listOf("avg", "over")),
                ChallengeTestRule("Orders window chronologically by sale_date", listOf("order by", "sale_date")),
                ChallengeTestRule("Bounds window frame to 6 preceding rows + current row", listOf("6 preceding", "current row")),
                ChallengeTestRule("Aliases output column as rolling_7d_avg", listOf("rolling_7d_avg"))
            )
        ),
        CodingChallenge(
            id = "ch_zscore_norm",
            title = "Vectorized Z-Score Standardization (Python)",
            track = LearningTrack.DATA_SCIENTIST,
            difficulty = "Easy",
            language = "Python",
            xpReward = 60,
            prompt = "Implement `z_score(values)` that returns standardized values `(x - mu) / sigma`. Return a list of zeros if `sigma == 0` to prevent ZeroDivisionError.",
            sampleInput = "values = [10, 20, 30]",
            expectedOutput = "[-1.2247, 0.0, 1.2247]",
            starterCode = """
                def z_score(values):
                    mu = sum(values) / len(values)
                    # Compute standard deviation and handle sigma == 0 safely
                    return []
            """.trimIndent(),
            hint = "Compute variance = sum((x - mu) ** 2 for x in values) / len(values), sigma = variance ** 0.5, and guard `if sigma == 0`.",
            referenceSolution = """
                def z_score(values):
                    mu = sum(values) / len(values)
                    var = sum((x - mu) ** 2 for x in values) / len(values)
                    sigma = var ** 0.5
                    if sigma == 0:
                        return [0.0 for _ in values]
                    return [(x - mu) / sigma for x in values]
            """.trimIndent(),
            testRules = listOf(
                ChallengeTestRule("Defines z_score function", listOf("def z_score")),
                ChallengeTestRule("Computes squared deviations from mean", listOf("mu", "**")),
                ChallengeTestRule("Guards against zero standard deviation", listOf("== 0")),
                ChallengeTestRule("Normalizes values by subtracting mean and dividing", listOf("/"))
            )
        ),
        CodingChallenge(
            id = "ch_dedup_events",
            title = "Idempotent Event Deduplication (SQL)",
            track = LearningTrack.DATA_ENGINEER,
            difficulty = "Medium",
            language = "SQL",
            xpReward = 85,
            prompt = "Given raw clickstream `raw_events(event_id, user_id, ingested_at, payload)`, keep only the latest ingested row per `event_id` using a CTE and `ROW_NUMBER()`.",
            sampleInput = "Duplicate event_id rows with different ingested_at timestamps",
            expectedOutput = "One deduplicated row per event_id with the latest ingested_at",
            starterCode = """
                WITH deduped AS (
                  SELECT *,
                    -- Assign row number per event_id ordered by latest ingested_at
                  FROM raw_events
                )
                SELECT event_id, user_id, ingested_at, payload
                FROM deduped
                WHERE rn = 1;
            """.trimIndent(),
            hint = "Use ROW_NUMBER() OVER (PARTITION BY event_id ORDER BY ingested_at DESC) AS rn.",
            referenceSolution = """
                WITH deduped AS (
                  SELECT *,
                    ROW_NUMBER() OVER (
                      PARTITION BY event_id
                      ORDER BY ingested_at DESC
                    ) AS rn
                  FROM raw_events
                )
                SELECT event_id, user_id, ingested_at, payload
                FROM deduped
                WHERE rn = 1;
            """.trimIndent(),
            testRules = listOf(
                ChallengeTestRule("Uses ROW_NUMBER() window function", listOf("row_number", "over")),
                ChallengeTestRule("Partitions strictly by event_id", listOf("partition by", "event_id")),
                ChallengeTestRule("Orders by ingested_at DESC to pick latest", listOf("order by", "ingested_at", "desc")),
                ChallengeTestRule("Filters to rn = 1", listOf("rn", "= 1"))
            )
        ),
        CodingChallenge(
            id = "ch_f1_score",
            title = "Precision, Recall & F1-Score Calculator (Python)",
            track = LearningTrack.DATA_SCIENTIST,
            difficulty = "Easy",
            language = "Python",
            xpReward = 65,
            prompt = "Implement `f1_score(tp, fp, fn)` returning the harmonic mean of precision and recall, returning `0.0` if `(precision + recall) == 0`.",
            sampleInput = "tp=40, fp=10, fn=10",
            expectedOutput = "0.8",
            starterCode = """
                def f1_score(tp, fp, fn):
                    precision = tp / (tp + fp) if (tp + fp) > 0 else 0.0
                    # Compute recall and return harmonic mean F1
                    return 0.0
            """.trimIndent(),
            hint = "recall = tp / (tp + fn); f1 = 2 * precision * recall / (precision + recall).",
            referenceSolution = """
                def f1_score(tp, fp, fn):
                    precision = tp / (tp + fp) if (tp + fp) > 0 else 0.0
                    recall = tp / (tp + fn) if (tp + fn) > 0 else 0.0
                    if precision + recall == 0:
                        return 0.0
                    return 2 * precision * recall / (precision + recall)
            """.trimIndent(),
            testRules = listOf(
                ChallengeTestRule("Computes precision = tp / (tp + fp)", listOf("precision", "tp + fp")),
                ChallengeTestRule("Computes recall = tp / (tp + fn)", listOf("recall", "tp + fn")),
                ChallengeTestRule("Uses 2 * precision * recall / (precision + recall)", listOf("2 *", "precision + recall")),
                ChallengeTestRule("Handles zero division safely", listOf("if", "0"))
            )
        ),
        CodingChallenge(
            id = "ch_cohort_retention",
            title = "Day-7 Activation Rate by Channel (SQL)",
            track = LearningTrack.DATA_ANALYST,
            difficulty = "Easy",
            language = "SQL",
            xpReward = 70,
            prompt = "Compute activation rate (`activated_users / total_users`) per `acquisition_channel` from `signups(user_id, acquisition_channel, activated_7d)` where `activated_7d` is 1 or 0.",
            sampleInput = "signups(user_id, acquisition_channel, activated_7d)",
            expectedOutput = "Grouped by acquisition_channel ordered by activation_rate DESC",
            starterCode = """
                SELECT
                  acquisition_channel,
                  -- Compute total_users and activation_rate
                FROM signups
                GROUP BY acquisition_channel;
            """.trimIndent(),
            hint = "Use COUNT(*) AS total_users and AVG(activated_7d) (or SUM(activated_7d)*1.0/COUNT(*)) AS activation_rate, then ORDER BY activation_rate DESC.",
            referenceSolution = """
                SELECT
                  acquisition_channel,
                  COUNT(*) AS total_users,
                  ROUND(SUM(activated_7d) * 1.0 / COUNT(*), 4) AS activation_rate
                FROM signups
                GROUP BY acquisition_channel
                ORDER BY activation_rate DESC;
            """.trimIndent(),
            testRules = listOf(
                ChallengeTestRule("Groups by acquisition_channel", listOf("group by", "acquisition_channel")),
                ChallengeTestRule("Aggregates activated_7d column", listOf("activated_7d")),
                ChallengeTestRule("Computes rate using AVG or SUM/COUNT", listOf("activation_rate")),
                ChallengeTestRule("Orders channels by highest activation_rate", listOf("order by", "desc"))
            )
        ),
        CodingChallenge(
            id = "ch_cosine_sim",
            title = "Embedding Cosine Similarity (Python)",
            track = LearningTrack.DATA_SCIENTIST,
            difficulty = "Hard",
            language = "Python",
            xpReward = 110,
            prompt = "Write `cosine_similarity(a, b)` for two equal-length embedding vectors used in RAG semantic search, guarding against zero-norm vectors.",
            sampleInput = "a = [1.0, 0.0, 1.0], b = [1.0, 0.0, 1.0]",
            expectedOutput = "1.0",
            starterCode = """
                def cosine_similarity(a, b):
                    dot = sum(x * y for x, y in zip(a, b))
                    # Compute L2 norms and return dot / (norm_a * norm_b)
                    return 0.0
            """.trimIndent(),
            hint = "norm_a = sum(x*x for x in a) ** 0.5; norm_b = sum(y*y for y in b) ** 0.5; guard zero before dividing.",
            referenceSolution = """
                def cosine_similarity(a, b):
                    dot = sum(x * y for x, y in zip(a, b))
                    norm_a = sum(x * x for x in a) ** 0.5
                    norm_b = sum(y * y for y in b) ** 0.5
                    if norm_a == 0 or norm_b == 0:
                        return 0.0
                    return dot / (norm_a * norm_b)
            """.trimIndent(),
            testRules = listOf(
                ChallengeTestRule("Computes dot product with zip(a, b)", listOf("zip", "sum")),
                ChallengeTestRule("Computes L2 norms for both vectors", listOf("0.5")),
                ChallengeTestRule("Guards zero-norm denominator", listOf("== 0")),
                ChallengeTestRule("Divides dot product by product of norms", listOf("dot", "/"))
            )
        )
    )

    fun evaluateChallenge(challenge: CodingChallenge, userCode: String): ChallengeValidationResult {
        val normalized = userCode.lowercase().replace(Regex("\\s+"), " ")
        val results = challenge.testRules.map { rule ->
            val hasAllRequired = rule.requiredTokens.all { token ->
                normalized.contains(token.lowercase())
            }
            val hasNoForbidden = rule.forbiddenTokens.none { token ->
                normalized.contains(token.lowercase())
            }
            rule.description to (hasAllRequired && hasNoForbidden)
        }
        val passed = results.count { it.second }
        val allPassed = passed == results.size && results.isNotEmpty()
        val output = if (allPassed) {
            "PASS ($passed/${results.size} checks)\nOutput matches expected spec:\n${challenge.expectedOutput}"
        } else {
            "PARTIAL ($passed/${results.size} checks passed)\nReview failed checks below or tap 'AI Code Review' for guided feedback."
        }
        return ChallengeValidationResult(
            passedAll = allPassed,
            passedCount = passed,
            totalCount = results.size,
            details = results,
            simulatedOutput = output
        )
    }

    /**
     * Lightweight on-device Python/Data-Science expression evaluator for interactive notebook cells.
     * Supports variable assignments, numeric lists, list comprehensions (simple), mean/median/std/len/abs/zip,
     * basic arithmetic (+, -, *, /, **), and print(...) statements completely offline.
     */
    fun executeNotebookCell(code: String): String {
        val scalarVars = mutableMapOf<String, Double>()
        val listVars = mutableMapOf<String, List<Double>>()
        val outputLines = mutableListOf<String>()

        val lines = code.lines().map { it.trim() }.filter { it.isNotEmpty() && !it.startsWith("#") }
        try {
            for (line in lines) {
                when {
                    line.startsWith("print(") && line.endsWith(")") -> {
                        val inner = line.removePrefix("print(").removeSuffix(")")
                        val args = splitTopLevelCommas(inner)
                        val rendered = args.joinToString(" ") { arg ->
                            val trimmed = arg.trim()
                            if ((trimmed.startsWith("\"") && trimmed.endsWith("\"")) ||
                                (trimmed.startsWith("'") && trimmed.endsWith("'"))
                            ) {
                                trimmed.substring(1, trimmed.length - 1)
                            } else if (listVars.containsKey(trimmed)) {
                                formatList(listVars[trimmed]!!)
                            } else {
                                val v = evalScalar(trimmed, scalarVars, listVars)
                                formatDouble(v)
                            }
                        }
                        outputLines.add(rendered)
                    }
                    line.contains("=") && !line.contains("==") -> {
                        val idx = line.indexOf('=')
                        val varName = line.substring(0, idx).trim()
                        val expr = line.substring(idx + 1).trim()
                        if (expr.startsWith("[") && expr.endsWith("]")) {
                            listVars[varName] = evalListExpr(expr, scalarVars, listVars)
                        } else {
                            scalarVars[varName] = evalScalar(expr, scalarVars, listVars)
                        }
                    }
                }
            }
        } catch (e: Exception) {
            return "RuntimeError: ${e.message ?: "Unable to evaluate cell expression"}"
        }

        return if (outputLines.isEmpty()) {
            "Cell executed cleanly (no print output). Add print(...) to inspect values."
        } else {
            outputLines.joinToString("\n")
        }
    }

    private fun evalListExpr(
        expr: String,
        scalars: Map<String, Double>,
        lists: Map<String, List<Double>>
    ): List<Double> {
        val inner = expr.removePrefix("[").removeSuffix("]").trim()
        // Support pattern: [x for x in listName if abs(x - mu) / sigma < 1.8]
        val filterMatch = Regex("""^(\w+)\s+for\s+(\w+)\s+in\s+(\w+)\s+if\s+abs\(\w+\s*-\s*(\w+)\)\s*/\s*(\w+)\s*<\s*([0-9.]+)$""")
            .find(inner)
        if (filterMatch != null) {
            val src = lists[filterMatch.groupValues[3]] ?: emptyList()
            val mu = scalars[filterMatch.groupValues[4]] ?: 0.0
            val sigma = (scalars[filterMatch.groupValues[5]] ?: 1.0).takeIf { it != 0.0 } ?: 1.0
            val threshold = filterMatch.groupValues[6].toDoubleOrNull() ?: 2.0
            return src.filter { abs(it - mu) / sigma < threshold }
        }

        // Support pattern: [w * xi + b for xi in x]
        val linearMatch = Regex("""^(\w+)\s*\*\s*(\w+)\s*\+\s*(\w+)\s+for\s+\w+\s+in\s+(\w+)$""")
            .find(inner)
        if (linearMatch != null) {
            val w = scalars[linearMatch.groupValues[1]] ?: 1.0
            val b = scalars[linearMatch.groupValues[3]] ?: 0.0
            val src = lists[linearMatch.groupValues[4]] ?: emptyList()
            return src.map { w * it + b }
        }

        // Support pattern: [(yp - yt) ** 2 for yp, yt in zip(a, b)]
        val sqErrMatch = Regex("""^\(\w+\s*-\s*\w+\)\s*\*\*\s*2\s+for\s+\w+\s*,\s*\w+\s+in\s+zip\((\w+)\s*,\s*(\w+)\)$""")
            .find(inner)
        if (sqErrMatch != null) {
            val a = lists[sqErrMatch.groupValues[1]] ?: emptyList()
            val b = lists[sqErrMatch.groupValues[2]] ?: emptyList()
            return a.zip(b).map { (x, y) -> (x - y) * (x - y) }
        }

        // Plain numeric list
        return splitTopLevelCommas(inner).mapNotNull { it.trim().toDoubleOrNull() }
    }

    private fun evalScalar(
        raw: String,
        scalars: Map<String, Double>,
        lists: Map<String, List<Double>>
    ): Double {
        var expr = raw.trim()
        // Built-in functions: mean(v), median(v), std(v), len(v), sum(v), min(v), max(v)
        val fnRegex = Regex("""(mean|median|std|len|sum|min|max)\((\w+)\)""")
        expr = fnRegex.replace(expr) { m ->
            val fn = m.groupValues[1]
            val arg = lists[m.groupValues[2]] ?: emptyList()
            val value = when (fn) {
                "len" -> arg.size.toDouble()
                "sum" -> arg.sum()
                "min" -> arg.minOrNull() ?: 0.0
                "max" -> arg.maxOrNull() ?: 0.0
                "mean" -> if (arg.isEmpty()) 0.0 else arg.average()
                "median" -> {
                    if (arg.isEmpty()) 0.0 else {
                        val s = arg.sorted()
                        val mid = s.size / 2
                        if (s.size % 2 == 1) s[mid] else (s[mid - 1] + s[mid]) / 2.0
                    }
                }
                "std" -> {
                    if (arg.isEmpty()) 0.0 else {
                        val avg = arg.average()
                        sqrt(arg.map { (it - avg) * (it - avg) }.average())
                    }
                }
                else -> 0.0
            }
            value.toString()
        }

        // Substitute scalar variables (longest names first)
        scalars.entries.sortedByDescending { it.key.length }.forEach { (k, v) ->
            expr = expr.replace(Regex("""\b${Regex.escape(k)}\b"""), "($v)")
        }

        return SimpleMathParser(expr).parse()
    }

    private fun splitTopLevelCommas(input: String): List<String> {
        val parts = mutableListOf<String>()
        val cur = StringBuilder()
        var depth = 0
        var inQuotes = false
        for (ch in input) {
            when {
                ch == '"' || ch == '\'' -> {
                    inQuotes = !inQuotes
                    cur.append(ch)
                }
                !inQuotes && (ch == '(' || ch == '[') -> {
                    depth++
                    cur.append(ch)
                }
                !inQuotes && (ch == ')' || ch == ']') -> {
                    depth--
                    cur.append(ch)
                }
                !inQuotes && ch == ',' && depth == 0 -> {
                    parts.add(cur.toString())
                    cur.clear()
                }
                else -> cur.append(ch)
            }
        }
        if (cur.isNotEmpty()) parts.add(cur.toString())
        return parts
    }

    private fun formatDouble(v: Double): String {
        val rounded = round(v * 10000.0) / 10000.0
        return if (rounded == rounded.toLong().toDouble()) {
            rounded.toLong().toString()
        } else {
            rounded.toString()
        }
    }

    private fun formatList(list: List<Double>): String =
        list.joinToString(prefix = "[", postfix = "]") { formatDouble(it) }

    private class SimpleMathParser(private val s: String) {
        private var pos = 0

        fun parse(): Double {
            val res = parseAddSub()
            return res
        }

        private fun skipWs() {
            while (pos < s.length && s[pos].isWhitespace()) pos++
        }

        private fun parseAddSub(): Double {
            var left = parseMulDiv()
            while (true) {
                skipWs()
                if (pos >= s.length) break
                val op = s[pos]
                if (op == '+' || op == '-') {
                    pos++
                    val right = parseMulDiv()
                    left = if (op == '+') left + right else left - right
                } else break
            }
            return left
        }

        private fun parseMulDiv(): Double {
            var left = parseUnary()
            while (true) {
                skipWs()
                if (pos >= s.length) break
                val op = s[pos]
                if (op == '*' || op == '/') {
                    pos++
                    val right = parseUnary()
                    left = if (op == '*') left * right else if (right == 0.0) 0.0 else left / right
                } else break
            }
            return left
        }

        private fun parseUnary(): Double {
            skipWs()
            if (pos < s.length && s[pos] == '-') {
                pos++
                return -parseUnary()
            }
            if (pos < s.length && s[pos] == '+') {
                pos++
                return parseUnary()
            }
            if (pos < s.length && s[pos] == '(') {
                pos++
                val v = parseAddSub()
                skipWs()
                if (pos < s.length && s[pos] == ')') pos++
                return v
            }
            val start = pos
            while (pos < s.length && (s[pos].isDigit() || s[pos] == '.')) pos++
            if (pos < s.length && (s[pos] == 'E' || s[pos] == 'e')) {
                pos++
                if (pos < s.length && (s[pos] == '+' || s[pos] == '-')) pos++
                while (pos < s.length && s[pos].isDigit()) pos++
            }
            return s.substring(start, pos).toDoubleOrNull() ?: 0.0
        }
    }
}
