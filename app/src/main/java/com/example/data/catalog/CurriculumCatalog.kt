package com.example.data.catalog

import com.example.data.model.CurriculumTopic
import com.example.data.model.LearningTrack
import com.example.data.model.QuizQuestion
import com.example.data.model.SkillLevel

object CurriculumCatalog {

    val topics: List<CurriculumTopic> = listOf(
        // --- DATA SCIENTIST TRACK ---
        CurriculumTopic(
            id = "ds_prob_stats",
            title = "Probability, Bayes & Hypothesis Testing",
            subtitle = "Distributions, p-values, confidence intervals & Bayesian updating",
            track = LearningTrack.DATA_SCIENTIST,
            level = SkillLevel.BEGINNER,
            estimatedMinutes = 25,
            keyConcepts = listOf("Bayes' Theorem", "Central Limit Theorem", "Type I/II Errors", "Statistical Power"),
            lessonMarkdown = """
                Every reliable model starts with uncertainty quantification.
                
                • Bayes' Theorem updates prior beliefs with new evidence:
                  P(H|E) = [P(E|H) · P(H)] / P(E)
                • Central Limit Theorem (CLT) ensures sample means approach a Normal distribution as n grows, enabling z-tests and t-tests even on skewed metrics.
                • Statistical Power (1 - β) measures your ability to detect a real lift in an A/B experiment; underpowered tests create costly false negatives.
                • Always inspect effect size and confidence intervals alongside p-values to distinguish statistical significance from business impact.
            """.trimIndent(),
            codeExample = """
                import numpy as np
                from scipy import stats
                
                control = np.array([0.11, 0.13, 0.10, 0.12, 0.14])
                variant = np.array([0.15, 0.17, 0.14, 0.16, 0.18])
                t_stat, p_val = stats.ttest_ind(variant, control)
                print(f"lift={variant.mean()-control.mean():.3f}, p={p_val:.4f}")
            """.trimIndent(),
            microStudyTip = "5-Min Commute Drill: Explain the difference between p-value and P(H0 is true) aloud without checking notes.",
            quizQuestions = listOf(
                QuizQuestion(
                    id = "q_ds_1",
                    prompt = "What does a p-value of 0.03 actually represent in an A/B test?",
                    options = listOf(
                        "There is a 3% probability that the null hypothesis is true.",
                        "Assuming the null hypothesis is true, there is a 3% chance of observing a result at least as extreme.",
                        "The new variant is guaranteed to increase revenue by 3%.",
                        "The experiment has 97% statistical power."
                    ),
                    correctIndex = 1,
                    explanation = "A p-value is P(data >= observed | H0), never the posterior probability of H0 itself."
                ),
                QuizQuestion(
                    id = "q_ds_2",
                    prompt = "Which change increases the statistical power of an A/B test without raising the false positive rate (alpha)?",
                    options = listOf(
                        "Stopping the test early as soon as p < 0.05",
                        "Increasing the sample size or reducing metric variance (e.g., CUPED)",
                        "Lowering the minimum detectable effect while keeping n fixed",
                        "Removing the control group"
                    ),
                    correctIndex = 1,
                    explanation = "Larger sample size and variance reduction (like CUPED) shrink standard error, boosting power cleanly."
                ),
                QuizQuestion(
                    id = "q_ds_3",
                    prompt = "In Bayes' Theorem, what happens when the base rate (prior) of a rare fraud event is 0.1%?",
                    options = listOf(
                        "Even a 99% accurate detector can produce many false positives unless precision is evaluated.",
                        "The prior cancels out automatically.",
                        "Accuracy alone becomes the best evaluation metric.",
                        "Recall drops to 0.1%."
                    ),
                    correctIndex = 0,
                    explanation = "Base-rate fallacy: when positives are rare, false positives from the huge negative class dominate unless specificity is extremely high."
                )
            )
        ),
        CurriculumTopic(
            id = "ds_supervised_ml",
            title = "Supervised ML, Bias-Variance & Regularization",
            subtitle = "Gradient boosting, L1/L2 penalties, cross-validation & leakage defense",
            track = LearningTrack.DATA_SCIENTIST,
            level = SkillLevel.INTERMEDIATE,
            estimatedMinutes = 35,
            keyConcepts = listOf("Bias-Variance Tradeoff", "Lasso (L1) vs Ridge (L2)", "Stratified K-Fold", "Data Leakage"),
            lessonMarkdown = """
                Generalization — not training accuracy — defines a production ML model.
                
                • Bias-Variance Decomposition: Total Error = Bias² + Variance + Irreducible Noise.
                • L1 (Lasso) drives irrelevant feature weights to exact zero (sparse feature selection). L2 (Ridge) shrinks correlated weights smoothly.
                • Gradient Boosted Trees (XGBoost, LightGBM, CatBoost) dominate tabular data by fitting sequential trees to residual gradients.
                • Leakage Prevention: Always fit scalers, imputers, and target encoders strictly inside each cross-validation training fold using sklearn Pipeline.
            """.trimIndent(),
            codeExample = """
                from sklearn.pipeline import Pipeline
                from sklearn.preprocessing import StandardScaler
                from sklearn.linear_model import Ridge
                from sklearn.model_selection import cross_val_score
                
                pipe = Pipeline([("scale", StandardScaler()), ("model", Ridge(alpha=1.0))])
                scores = cross_val_score(pipe, X_train, y_train, cv=5, scoring="neg_rmse")
            """.trimIndent(),
            microStudyTip = "5-Min Recap: Trace where leakage happens if StandardScaler().fit_transform(X) is called before train_test_split.",
            quizQuestions = listOf(
                QuizQuestion(
                    id = "q_ml_1",
                    prompt = "Why should feature scaling be placed inside a scikit-learn Pipeline during K-Fold cross-validation?",
                    options = listOf(
                        "To speed up GPU matrix multiplication",
                        "To prevent validation-fold statistics (mean/std) from leaking into training",
                        "Because StandardScaler cannot run on NumPy arrays directly",
                        "To automatically convert regression into classification"
                    ),
                    correctIndex = 1,
                    explanation = "Fitting a scaler on the whole dataset leaks validation distribution info into training folds, inflating CV scores."
                ),
                QuizQuestion(
                    id = "q_ml_2",
                    prompt = "Which regularization penalty produces sparse models by pushing weak feature coefficients to exact zero?",
                    options = listOf("L2 (Ridge)", "L1 (Lasso)", "Dropout", "Batch Normalization"),
                    correctIndex = 1,
                    explanation = "The diamond-shaped L1 constraint has sharp corners on the coordinate axes, yielding exact zero weights."
                ),
                QuizQuestion(
                    id = "q_ml_3",
                    prompt = "Your model gets 99% train AUC and 68% validation AUC. What is the primary diagnosis?",
                    options = listOf(
                        "High bias (underfitting)",
                        "High variance (overfitting)",
                        "Optimal calibration",
                        "Class balance perfection"
                    ),
                    correctIndex = 1,
                    explanation = "A large train-validation gap signals high variance; add regularization, simplify trees, or gather more data."
                )
            )
        ),
        CurriculumTopic(
            id = "ds_deep_transformers",
            title = "Deep Learning, Attention & Modern LLMs",
            subtitle = "Backpropagation, self-attention, LoRA fine-tuning & RAG evaluation",
            track = LearningTrack.DATA_SCIENTIST,
            level = SkillLevel.ADVANCED,
            estimatedMinutes = 40,
            keyConcepts = listOf("Scaled Dot-Product Attention", "Residual Connections", "LoRA Adapters", "RAG Faithfulness"),
            lessonMarkdown = """
                Modern foundation models rely on parallelizable self-attention and stable gradient flow.
                
                • Scaled Dot-Product Attention: Attention(Q, K, V) = softmax(QKᵀ / √d_k) V. Dividing by √d_k prevents softmax saturation as embedding dimension grows.
                • Residual Connections + LayerNorm allow gradients to propagate cleanly through dozens of transformer blocks without vanishing.
                • Parameter-Efficient Fine-Tuning (LoRA) freezes base weights and learns low-rank update matrices A·B, slashing GPU memory by >70%.
                • Evaluating RAG pipelines requires measuring both Retrieval Recall@K and Generation Faithfulness (grounding to retrieved context).
            """.trimIndent(),
            codeExample = """
                import numpy as np
                
                def attention(Q, K, V):
                    d_k = Q.shape[-1]
                    scores = (Q @ K.T) / np.sqrt(d_k)
                    weights = np.exp(scores) / np.exp(scores).sum(axis=-1, keepdims=True)
                    return weights @ V
            """.trimIndent(),
            microStudyTip = "5-Min Drill: Write down the shapes of Q, K, V and QKᵀ for sequence length T=128 and head dim d=64.",
            quizQuestions = listOf(
                QuizQuestion(
                    id = "q_dl_1",
                    prompt = "Why do Transformers divide QKᵀ dot products by √d_k before applying softmax?",
                    options = listOf(
                        "To reduce token sequence length",
                        "To keep dot-product variance near 1 and prevent vanishing softmax gradients",
                        "To remove positional encodings",
                        "To enforce L1 sparsity"
                    ),
                    correctIndex = 1,
                    explanation = "Large dot products push softmax into flat regions with tiny gradients; scaling by √d_k stabilizes training."
                ),
                QuizQuestion(
                    id = "q_dl_2",
                    prompt = "How does LoRA (Low-Rank Adaptation) reduce fine-tuning memory requirements?",
                    options = listOf(
                        "By deleting half the attention heads",
                        "By freezing base weights and training small low-rank adapter matrices",
                        "By replacing float16 with float64",
                        "By disabling backpropagation"
                    ),
                    correctIndex = 1,
                    explanation = "LoRA injects trainable rank-r matrices ΔW = BA while keeping original weights frozen, dramatically reducing optimizer states."
                ),
                QuizQuestion(
                    id = "q_dl_3",
                    prompt = "In a RAG system, documents are retrieved accurately, yet the LLM fabricates numbers not in the context. Which metric catches this?",
                    options = listOf("Retrieval Recall@5", "Token throughput", "Faithfulness / Groundedness", "BLEU-1"),
                    correctIndex = 2,
                    explanation = "Faithfulness measures whether generated claims are directly supported by the retrieved context passages."
                )
            )
        ),

        // --- DATA ENGINEER TRACK ---
        CurriculumTopic(
            id = "de_sql_windows",
            title = "Analytical SQL, Indexing & Query Plans",
            subtitle = "Window functions, CTEs, columnar pruning & partition keys",
            track = LearningTrack.DATA_ENGINEER,
            level = SkillLevel.BEGINNER,
            estimatedMinutes = 30,
            keyConcepts = listOf("Window Functions", "EXPLAIN ANALYZE", "Columnar Storage", "Partition Pruning"),
            lessonMarkdown = """
                Production Data Engineers write SQL that scales to billions of rows without blowing warehouse budgets.
                
                • Window Functions (ROW_NUMBER, RANK, LAG, SUM OVER) compute rolling metrics and deduplication without collapsing rows like GROUP BY.
                • Columnar Formats (Parquet, ORC) store each column contiguously, enabling high compression and projection pushdown (never SELECT * on wide tables!).
                • Partitioning & Clustering: Filter on partition columns (e.g., event_date) so the query engine skips 95%+ of irrelevant files on disk.
                • Always inspect EXPLAIN plans for unexpected full table scans or skewed shuffles in large joins.
            """.trimIndent(),
            codeExample = """
                WITH ranked_events AS (
                  SELECT user_id, event_ts, revenue,
                         ROW_NUMBER() OVER (PARTITION BY user_id ORDER BY event_ts DESC) AS rn
                  FROM analytics.orders
                  WHERE order_date >= CURRENT_DATE - INTERVAL '30 days'
                )
                SELECT user_id, revenue FROM ranked_events WHERE rn = 1;
            """.trimIndent(),
            microStudyTip = "5-Min Drill: Compare ROW_NUMBER(), RANK(), and DENSE_RANK() on ties [100, 90, 90, 80].",
            quizQuestions = listOf(
                QuizQuestion(
                    id = "q_de_1",
                    prompt = "Why is SELECT * particularly expensive on columnar warehouses like BigQuery or Snowflake?",
                    options = listOf(
                        "Columnar stores bill or scan per column read; reading unused columns wastes I/O and cost",
                        "SELECT * disables WHERE filters",
                        "Columnar stores do not support more than 5 columns",
                        "It forces row-level locking"
                    ),
                    correctIndex = 0,
                    explanation = "Columnar engines read only referenced columns; SELECT * scans every column block on disk."
                ),
                QuizQuestion(
                    id = "q_de_2",
                    prompt = "You want to keep only the latest order per customer without losing order columns. Which SQL construct is cleanest?",
                    options = listOf(
                        "SELECT DISTINCT *",
                        "ROW_NUMBER() OVER (PARTITION BY customer_id ORDER BY order_ts DESC) = 1",
                        "CROSS JOIN customers",
                        "HAVING COUNT(*) = 1"
                    ),
                    correctIndex = 1,
                    explanation = "ROW_NUMBER() partitioned by customer_id ordered descending uniquely flags the latest row as 1."
                ),
                QuizQuestion(
                    id = "q_de_3",
                    prompt = "What is the primary benefit of partition pruning on an event_date partitioned table?",
                    options = listOf(
                        "Encrypts data in transit",
                        "Skips reading storage partitions outside the WHERE date range",
                        "Automatically deduplicates primary keys",
                        "Converts JSON strings to integers"
                    ),
                    correctIndex = 1,
                    explanation = "Partition pruning eliminates entire directory/file partitions from scanning before execution."
                )
            )
        ),
        CurriculumTopic(
            id = "de_lakehouse_spark",
            title = "Lakehouse Architecture: Spark, Iceberg & dbt",
            subtitle = "Medallion layers, shuffle tuning, ACID tables & idempotent pipelines",
            track = LearningTrack.DATA_ENGINEER,
            level = SkillLevel.INTERMEDIATE,
            estimatedMinutes = 35,
            keyConcepts = listOf("Bronze/Silver/Gold", "Apache Iceberg ACID", "Broadcast Joins", "Idempotency"),
            lessonMarkdown = """
                Modern data platforms blend object-storage economics with warehouse reliability via Open Table Formats.
                
                • Medallion Architecture: Bronze (raw immutable ingestion) → Silver (cleaned, deduplicated, typed) → Gold (business-ready aggregates & ML features).
                • Apache Iceberg / Delta Lake add ACID transactions, time-travel snapshots, and schema evolution directly over Parquet files.
                • Spark Shuffle Optimization: Broadcast small lookup tables (<100MB) to avoid expensive network shuffles; salt skewed join keys to prevent straggler tasks.
                • Idempotent Pipelines: Re-running Tuesday's Airflow/dbt backfill must overwrite Tuesday's partition cleanly with zero duplicate rows.
            """.trimIndent(),
            codeExample = """
                from pyspark.sql import functions as F
                
                enriched = (
                    orders_df.join(F.broadcast(dim_country_df), "country_code", "left")
                    .filter(F.col("event_date") == "2026-12-10")
                )
                enriched.writeTo("lake.silver.orders").overwritePartitions()
            """.trimIndent(),
            microStudyTip = "5-Min Drill: Check whether your last pipeline was idempotent — what happens if it runs twice for the same date?",
            quizQuestions = listOf(
                QuizQuestion(
                    id = "q_sp_1",
                    prompt = "When should you use a broadcast join in Apache Spark?",
                    options = listOf(
                        "When joining two 50TB fact tables",
                        "When one table is small enough to fit comfortably in executor memory",
                        "Only when writing CSV files",
                        "To disable partitioning completely"
                    ),
                    correctIndex = 1,
                    explanation = "Broadcasting a small dimension table to every executor eliminates the costly network shuffle of the large fact table."
                ),
                QuizQuestion(
                    id = "q_sp_2",
                    prompt = "What makes a data pipeline idempotent?",
                    options = listOf(
                        "It runs in under 1 second",
                        "Re-running it for the same input window produces the exact same output without duplicates",
                        "It uses only Python without SQL",
                        "It deletes raw source logs immediately"
                    ),
                    correctIndex = 1,
                    explanation = "Idempotency guarantees safe retries and backfills via partition overwrites or MERGE upserts."
                ),
                QuizQuestion(
                    id = "q_sp_3",
                    prompt = "What core capability do Apache Iceberg and Delta Lake add on top of raw Parquet files?",
                    options = listOf(
                        "GPU neural network training",
                        "ACID transactions, snapshot time-travel, and safe schema evolution",
                        "Browser-based chart rendering",
                        "Automatic REST API generation"
                    ),
                    correctIndex = 1,
                    explanation = "Open table formats manage metadata manifests over Parquet to guarantee atomic commits and snapshot isolation."
                )
            )
        ),
        CurriculumTopic(
            id = "de_streaming_mlops",
            title = "Real-Time Streaming (Kafka) & MLOps Feature Stores",
            subtitle = "Event-time watermarks, training-serving skew & model drift monitors",
            track = LearningTrack.DATA_ENGINEER,
            level = SkillLevel.ADVANCED,
            estimatedMinutes = 35,
            keyConcepts = listOf("Kafka Partitions", "Event-Time Watermarks", "Feature Store Point-in-Time", "Drift Monitoring"),
            lessonMarkdown = """
                Sub-second fraud detection and live recommendations demand streaming pipelines paired with disciplined MLOps.
                
                • Kafka Partitioning guarantees message ordering strictly within a single partition key (e.g., user_id), while consumer groups scale reads horizontally.
                • Event-Time vs Processing-Time: Use watermarks in Flink/Spark Streaming to handle late-arriving mobile events accurately.
                • Feature Stores eliminate training-serving skew by computing consistent online (low-latency Redis/Dynamo) and offline (point-in-time Parquet) feature values.
                • Production Drift Alerts track Population Stability Index (PSI) on input features and rolling ground-truth performance.
            """.trimIndent(),
            codeExample = """
                # Point-in-time feature join prevents future label leakage
                training_df = feature_store.get_historical_features(
                    entity_df=labels_with_timestamps,
                    features=["user_tx:rolling_24h_spend", "user_tx:failed_logins_1h"]
                ).to_df()
            """.trimIndent(),
            microStudyTip = "5-Min Drill: Identify one feature in your domain that could suffer from training-serving skew.",
            quizQuestions = listOf(
                QuizQuestion(
                    id = "q_st_1",
                    prompt = "In Apache Kafka, at what granularity is strict message ordering guaranteed?",
                    options = listOf(
                        "Globally across the entire cluster",
                        "Within a single partition",
                        "Across all topics simultaneously",
                        "Ordering is never guaranteed"
                    ),
                    correctIndex = 1,
                    explanation = "Kafka guarantees append-order strictly within each partition; keying by user_id routes a user's events to one partition."
                ),
                QuizQuestion(
                    id = "q_st_2",
                    prompt = "Why do ML Feature Stores perform point-in-time (as-of) joins when creating training sets?",
                    options = listOf(
                        "To compress images",
                        "To prevent future feature values from leaking into historical training rows",
                        "To replace gradient descent",
                        "To double dataset size"
                    ),
                    correctIndex = 1,
                    explanation = "As-of joins ensure every training example only sees feature values that existed strictly before the prediction timestamp."
                ),
                QuizQuestion(
                    id = "q_st_3",
                    prompt = "What does Population Stability Index (PSI) primarily detect in production ML?",
                    options = listOf(
                        "SQL syntax errors",
                        "Input feature distribution drift between training and live serving traffic",
                        "Disk fragmentation",
                        "API authentication expiry"
                    ),
                    correctIndex = 1,
                    explanation = "PSI quantifies how much a live feature distribution has shifted relative to the training baseline."
                )
            )
        ),

        // --- DATA ANALYST TRACK ---
        CurriculumTopic(
            id = "da_kpis_cohorts",
            title = "KPI Trees, Cohort Retention & Funnel Analytics",
            subtitle = "North Star metrics, guardrails, retention matrices & Simpson's paradox",
            track = LearningTrack.DATA_ANALYST,
            level = SkillLevel.BEGINNER,
            estimatedMinutes = 25,
            keyConcepts = listOf("North Star & Guardrails", "Cohort Retention", "Funnel Drop-off", "Simpson's Paradox"),
            lessonMarkdown = """
                Great Data Analysts move beyond dashboards to uncover why metrics move and what decision to make next.
                
                • Metric Hierarchy: Pair one North Star metric (e.g., Weekly Active Learners) with Input Drivers (Activation Rate, D7 Retention) and Guardrail Metrics (Latency, Churn, Support Tickets).
                • Cohort Analysis groups users by signup week to reveal whether retention is genuinely improving or merely masked by surging new user acquisition.
                • Beware Simpson's Paradox: A trend visible across every segment can reverse when aggregated if segment mix shifts! Always slice by platform, geo, and acquisition channel.
            """.trimIndent(),
            codeExample = """
                # Compute Week-N cohort retention matrix in Pandas
                cohort_pivot = (
                    df.groupby(["signup_week", "weeks_since_signup"])["user_id"]
                    .nunique().unstack(fill_value=0)
                )
                retention = cohort_pivot.div(cohort_pivot[0], axis=0).round(3)
            """.trimIndent(),
            microStudyTip = "5-Min Drill: Pick your favorite app and sketch 1 North Star, 2 Input Drivers, and 2 Guardrail metrics.",
            quizQuestions = listOf(
                QuizQuestion(
                    id = "q_da_1",
                    prompt = "Why can overall conversion rate drop even while conversion improves on both iOS and Android separately?",
                    options = listOf(
                        "Rounding bug in SQL",
                        "Simpson's Paradox caused by a shift in traffic mix toward the lower-converting segment",
                        "Broken browser cache",
                        "Normal distribution overflow"
                    ),
                    correctIndex = 1,
                    explanation = "When traffic mix shifts heavily toward a lower-baseline segment, the weighted aggregate can drop even as every subgroup improves."
                ),
                QuizQuestion(
                    id = "q_da_2",
                    prompt = "Why is cohort retention superior to raw Daily Active Users (DAU) for measuring product health?",
                    options = listOf(
                        "DAU cannot be calculated in SQL",
                        "Heavy ad spend can mask churning users in DAU, whereas cohorts expose whether users actually stick",
                        "Cohorts ignore signup dates",
                        "Retention is always higher than DAU"
                    ),
                    correctIndex = 1,
                    explanation = "Acquiring new users inflates DAU temporarily; cohort curves show true long-term stickiness."
                ),
                QuizQuestion(
                    id = "q_da_3",
                    prompt = "What is the role of a Guardrail Metric during a growth experiment?",
                    options = listOf(
                        "To replace the primary goal",
                        "To ensure optimizing the target metric doesn't harm user trust, latency, or margin",
                        "To increase p-values",
                        "To hide negative results"
                    ),
                    correctIndex = 1,
                    explanation = "Guardrails protect long-term business and user experience against short-sighted metric gaming."
                )
            )
        ),
        CurriculumTopic(
            id = "da_viz_storytelling",
            title = "Visual Storytelling, Executive Decks & BI Modeling",
            subtitle = "Choosing the right chart, semantic layers & Pyramid Principle insights",
            track = LearningTrack.DATA_ANALYST,
            level = SkillLevel.INTERMEDIATE,
            estimatedMinutes = 25,
            keyConcepts = listOf("Pyramid Principle", "Pre-attentive Attributes", "Semantic Layer", "Chart Integrity"),
            lessonMarkdown = """
                An insight only creates value when stakeholders understand and act on it within 30 seconds.
                
                • Pyramid Principle: Lead with the headline recommendation first ("Shift 20% budget to organic SEO for +$420K ARR"), then back it with 3 supporting evidence charts.
                • Chart Selection: Line charts for time trends, sorted horizontal bars for category comparisons, scatter plots for correlations, slope/waterfall charts for variance bridges. Avoid 3D pie charts and truncated bar axes!
                • Semantic Layers (dbt MetricFlow, LookML) define 'Active User' and 'Net Revenue' once so Finance and Marketing dashboards never contradict each other.
            """.trimIndent(),
            codeExample = """
                # Highlight only the focal series in accent color; mute context series in slate gray
                colors = ["#22D3EE" if seg == "Enterprise" else "#475569" for seg in segments]
                ax.barh(segments, net_retention, color=colors)
                ax.set_title("Enterprise NRR surged to 128%, outpacing SMB by 24 pts")
            """.trimIndent(),
            microStudyTip = "5-Min Audit: Rewrite one descriptive chart title ('Q3 Revenue') into an insight title ('Q3 Revenue grew 18% led by Enterprise').",
            quizQuestions = listOf(
                QuizQuestion(
                    id = "q_viz_1",
                    prompt = "Why should bar charts always start their numerical axis at zero?",
                    options = listOf(
                        "Zero is required by Python matplotlib",
                        "Truncating a bar axis distorts visual length proportions and misleads readers",
                        "It reduces file size",
                        "Negative values cannot exist in data"
                    ),
                    correctIndex = 1,
                    explanation = "Readers decode bar charts by bar length; a non-zero baseline exaggerates tiny differences visually."
                ),
                QuizQuestion(
                    id = "q_viz_2",
                    prompt = "What problem does a BI Semantic Layer solve across an organization?",
                    options = listOf(
                        "Speeds up Wi-Fi connectivity",
                        "Centralizes metric definitions so every team reports the exact same revenue and active user counts",
                        "Replaces SQL databases with spreadsheets",
                        "Eliminates the need for data cleaning"
                    ),
                    correctIndex = 1,
                    explanation = "A semantic layer creates a single governed source of truth for metric formulas."
                ),
                QuizQuestion(
                    id = "q_viz_3",
                    prompt = "Following the Pyramid Principle, what should appear at the top of an executive analytics memo?",
                    options = listOf(
                        "Raw SQL query text",
                        "The key decision or takeaway upfront, followed by supporting evidence",
                        "A list of every failed hypothesis first",
                        "Data warehouse schema diagrams"
                    ),
                    correctIndex = 1,
                    explanation = "Executives need the conclusion and recommended action immediately, supported by crisp evidence below."
                )
            )
        )
    )

    fun findTopic(id: String): CurriculumTopic? = topics.firstOrNull { it.id == id }
}
