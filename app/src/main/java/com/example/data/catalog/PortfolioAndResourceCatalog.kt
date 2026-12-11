package com.example.data.catalog

import com.example.data.model.FrontierResearchTemplate
import com.example.data.model.LearningTrack
import com.example.data.model.PortfolioProject
import com.example.data.model.ResearchDomain
import com.example.data.model.ResearchStatus
import com.example.data.model.ResourceType
import com.example.data.model.SkillLevel
import com.example.data.model.StudyResource

object PortfolioAndResourceCatalog {

    val portfolioProjects: List<PortfolioProject> = listOf(
        PortfolioProject(
            id = "proj_churn_uplift",
            title = "Telecom Churn & Uplift Modeling Engine",
            track = LearningTrack.DATA_SCIENTIST,
            difficulty = SkillLevel.INTERMEDIATE,
            durationWeeks = 2,
            problemStatement = "Predict not only which subscribers will churn, but which ones are persuadable by targeted retention offers using uplift modeling and SHAP explainability.",
            datasetSource = "Telco Customer Churn + Synthetic Campaign Uplift Logs",
            techStack = listOf("Python", "LightGBM", "SHAP", "Optuna", "FastAPI", "MLflow"),
            deliverables = listOf(
                "Leak-free temporal train/validation pipeline with stratified folds",
                "SHAP global & per-customer churn driver notebook",
                "Cost-benefit profit curve showing ROI of top-20% retention targeting",
                "Containerized inference endpoint with drift logging"
            ),
            resumeImpact = "Designed uplift-driven churn model improving simulated retention ROI by 23% while cutting unnecessary discount spend."
        ),
        PortfolioProject(
            id = "proj_lakehouse_cdc",
            title = "Real-Time E-Commerce Lakehouse & dbt Mart",
            track = LearningTrack.DATA_ENGINEER,
            difficulty = SkillLevel.INTERMEDIATE,
            durationWeeks = 3,
            problemStatement = "Ingest simulated Postgres order CDC streams through Kafka into an Apache Iceberg lakehouse with automated dbt data quality tests and lineage.",
            datasetSource = "Olist Brazilian E-Commerce Dataset (100K+ orders)",
            techStack = listOf("Kafka", "PySpark", "Apache Iceberg", "dbt Core", "Airflow", "Docker"),
            deliverables = listOf(
                "Bronze/Silver/Gold Iceberg tables with partition evolution",
                "Idempotent daily backfill DAG with SLA alerting",
                "dbt tests enforcing uniqueness, referential integrity, and freshness",
                "Architecture README with latency & cost benchmarks"
            ),
            resumeImpact = "Built end-to-end CDC Lakehouse processing 100K+ events with 99.9% dbt test pass rate and 60% scan reduction."
        ),
        PortfolioProject(
            id = "proj_saas_growth",
            title = "SaaS Growth, Funnel & Cohort Executive Dashboard",
            track = LearningTrack.DATA_ANALYST,
            difficulty = SkillLevel.BEGINNER,
            durationWeeks = 1,
            problemStatement = "Diagnose a sudden 14% drop in trial-to-paid conversion across channels, isolate Simpson's paradox effects, and deliver an executive memo.",
            datasetSource = "Simulated B2B SaaS Product Events & Billing Ledger",
            techStack = listOf("PostgreSQL", "Window Functions", "Python", "Plotly", "Looker Studio"),
            deliverables = listOf(
                "SQL cohort retention matrix & funnel drop-off queries",
                "Channel-mix decomposition uncovering hidden segment shifts",
                "Interactive executive dashboard with North Star + guardrail KPIs",
                "1-page Pyramid Principle recommendation brief"
            ),
            resumeImpact = "Identified mobile onboarding bottleneck driving 62% of trial drop-off and projected +$310K annualized recovery."
        ),
        PortfolioProject(
            id = "proj_rag_eval",
            title = "Domain-Grounded Scientific RAG & Hallucination Bench",
            track = LearningTrack.DATA_SCIENTIST,
            difficulty = SkillLevel.ADVANCED,
            durationWeeks = 3,
            problemStatement = "Build a hybrid BM25 + dense vector retrieval system over arXiv ML papers with automated faithfulness and citation precision benchmarks.",
            datasetSource = "arXiv CS.LG / Stat.ML Open Abstracts Subset",
            techStack = listOf("Python", "FAISS", "BM25", "Cross-Encoder Reranker", "Evaluation Harness"),
            deliverables = listOf(
                "Chunking & hybrid retrieval ablation study (Recall@5 vs Recall@20)",
                "Automated LLM-as-a-Judge faithfulness scoring pipeline",
                "Latency vs accuracy trade-off chart for reranking models"
            ),
            resumeImpact = "Lifted scientific QA citation faithfulness from 71% to 94% via hybrid retrieval and cross-encoder reranking."
        ),
        PortfolioProject(
            id = "proj_feature_store",
            title = "Low-Latency Fraud Feature Pipeline",
            track = LearningTrack.DATA_ENGINEER,
            difficulty = SkillLevel.ADVANCED,
            durationWeeks = 2,
            problemStatement = "Compute 5-minute and 24-hour card velocity features in streaming mode while guaranteeing point-in-time parity for offline model training.",
            datasetSource = "PaySim Synthetic Financial Transactions",
            techStack = listOf("Flink / Spark Streaming", "Feast", "Redis", "Parquet", "Python"),
            deliverables = listOf(
                "Event-time windowed aggregations with late-event watermarks",
                "Offline point-in-time join script eliminating label leakage",
                "Sub-15ms online feature lookup benchmark"
            ),
            resumeImpact = "Eliminated training-serving skew across 18 real-time fraud velocity features at p99 latency under 12ms."
        )
    )

    val studyResources: List<StudyResource> = listOf(
        // GitHub Repos
        StudyResource(
            id = "res_gh_de_zoomcamp",
            title = "Data Engineering Zoomcamp",
            authorOrOrg = "DataTalksClub (GitHub)",
            type = ResourceType.GITHUB,
            track = LearningTrack.DATA_ENGINEER,
            description = "Free end-to-end engineering curriculum covering Docker, Terraform, Spark, Kafka, dbt, and warehouse modeling.",
            url = "https://github.com/DataTalksClub/data-engineering-zoomcamp",
            tag = "Hands-On Pipeline"
        ),
        StudyResource(
            id = "res_gh_madewithml",
            title = "Made With ML — Production MLOps",
            authorOrOrg = "GokuMohandas (GitHub)",
            type = ResourceType.GITHUB,
            track = LearningTrack.DATA_SCIENTIST,
            description = "Design, develop, test, deploy, and monitor production ML systems with clean engineering standards.",
            url = "https://github.com/GokuMohandas/Made-With-ML",
            tag = "MLOps Gold Standard"
        ),
        StudyResource(
            id = "res_gh_scikit",
            title = "scikit-learn Official Repository & Examples",
            authorOrOrg = "scikit-learn (GitHub)",
            type = ResourceType.GITHUB,
            track = LearningTrack.DATA_SCIENTIST,
            description = "Study canonical implementations of pipelines, cross-validation, calibration, and ensemble algorithms.",
            url = "https://github.com/scikit-learn/scikit-learn",
            tag = "Core ML Library"
        ),
        StudyResource(
            id = "res_gh_dbt",
            title = "dbt Core — Analytics Engineering",
            authorOrOrg = "dbt-labs (GitHub)",
            type = ResourceType.GITHUB,
            track = LearningTrack.DATA_ENGINEER,
            description = "SQL-first transformation framework with automated testing, lineage graphs, and modular data marts.",
            url = "https://github.com/dbt-labs/dbt-core",
            tag = "Analytics Eng"
        ),
        StudyResource(
            id = "res_gh_ml_interviews",
            title = "Awesome Data Science & ML Systems",
            authorOrOrg = "chiphuyen / ml-interviews (GitHub)",
            type = ResourceType.GITHUB,
            track = LearningTrack.FULL_STACK_DATA,
            description = "Deep system design case studies, probability drills, and real-world ML engineering interview guides.",
            url = "https://github.com/chiphuyen/machine-learning-systems-design",
            tag = "System Design"
        ),

        // Books
        StudyResource(
            id = "res_bk_ddia",
            title = "Designing Data-Intensive Applications",
            authorOrOrg = "Martin Kleppmann",
            type = ResourceType.BOOK,
            track = LearningTrack.DATA_ENGINEER,
            description = "The definitive reference on storage engines, replication, partitioning, batch & stream processing, and distributed consensus.",
            url = "https://dataintensive.net/",
            tag = "Must-Read Classic"
        ),
        StudyResource(
            id = "res_bk_homl",
            title = "Hands-On Machine Learning with Scikit-Learn, Keras & TF",
            authorOrOrg = "Aurélien Géron",
            type = ResourceType.BOOK,
            track = LearningTrack.DATA_SCIENTIST,
            description = "Practical end-to-end projects bridging intuition, math, classical ML, and deep neural networks.",
            url = "https://www.oreilly.com/library/view/hands-on-machine-learning/9781098125967/",
            tag = "Applied ML Bible"
        ),
        StudyResource(
            id = "res_bk_islp",
            title = "An Introduction to Statistical Learning (ISLP)",
            authorOrOrg = "James, Witten, Hastie, Tibshirani",
            type = ResourceType.BOOK,
            track = LearningTrack.DATA_SCIENTIST,
            description = "Free Python edition covering regression, resampling, tree ensembles, survival analysis, and unsupervised methods.",
            url = "https://www.statlearning.com/",
            tag = "Free PDF + Python"
        ),
        StudyResource(
            id = "res_bk_storytelling",
            title = "Storytelling with Data",
            authorOrOrg = "Cole Nussbaumer Knaflic",
            type = ResourceType.BOOK,
            track = LearningTrack.DATA_ANALYST,
            description = "Master clutter reduction, visual hierarchy, and executive narrative craft for high-impact dashboards.",
            url = "https://www.storytellingwithdata.com/books",
            tag = "Visualization"
        ),
        StudyResource(
            id = "res_bk_fode",
            title = "Fundamentals of Data Engineering",
            authorOrOrg = "Joe Reis & Matt Housley",
            type = ResourceType.BOOK,
            track = LearningTrack.DATA_ENGINEER,
            description = "Modern lifecycle guide covering ingestion, orchestration, storage, governance, and serving architectures.",
            url = "https://www.oreilly.com/library/view/fundamentals-of-data/9781098108298/",
            tag = "Architecture"
        ),

        // Websites & Interactive Platforms
        StudyResource(
            id = "res_web_kaggle",
            title = "Kaggle Learn & Competitions",
            authorOrOrg = "Kaggle",
            type = ResourceType.WEBSITE,
            track = LearningTrack.DATA_SCIENTIST,
            description = "Bite-sized micro-courses in Pandas, SQL, Feature Engineering, and real tabular/NLP competitions.",
            url = "https://www.kaggle.com/learn",
            tag = "Interactive"
        ),
        StudyResource(
            id = "res_web_pwc",
            title = "Papers With Code — State of the Art",
            authorOrOrg = "Papers With Code",
            type = ResourceType.WEBSITE,
            track = LearningTrack.DATA_SCIENTIST,
            description = "Track live SOTA benchmarks, datasets, and reproducible PyTorch/JAX implementations across ML.",
            url = "https://paperswithcode.com/",
            tag = "Research SOTA"
        ),
        StudyResource(
            id = "res_web_fastai",
            title = "fast.ai — Practical Deep Learning for Coders",
            authorOrOrg = "Jeremy Howard & Rachel Thomas",
            type = ResourceType.WEBSITE,
            track = LearningTrack.DATA_SCIENTIST,
            description = "Top-down practical deep learning course taking you from training vision & NLP models to research internals.",
            url = "https://course.fast.ai/",
            tag = "Free Course"
        ),
        StudyResource(
            id = "res_web_mode_sql",
            title = "Mode SQL Analytics Tutorial",
            authorOrOrg = "Mode Analytics",
            type = ResourceType.WEBSITE,
            track = LearningTrack.DATA_ANALYST,
            description = "Hands-on SQL lessons covering aggregations, joins, window functions, and real business case studies.",
            url = "https://mode.com/sql-tutorial/",
            tag = "SQL Practice"
        ),
        StudyResource(
            id = "res_web_distill",
            title = "Distill.pub — Visual ML Research Essays",
            authorOrOrg = "Distill Editorial",
            type = ResourceType.WEBSITE,
            track = LearningTrack.FULL_STACK_DATA,
            description = "Interactive visual explanations of attention, feature visualization, momentum, and graph neural networks.",
            url = "https://distill.pub/",
            tag = "Visual Intuition"
        )
    )

    val frontierTemplates: List<FrontierResearchTemplate> = listOf(
        FrontierResearchTemplate(
            id = "front_causal_shift",
            title = "Causal Discovery Under Non-Stationary Distribution Shift (CS & AI)",
            summary = "Standard ML models rely on spurious correlations that collapse when environments change. How can we learn causal graphs reliably from observational time-series when latent confounders drift?",
            domain = ResearchDomain.CAUSAL_AI,
            status = ResearchStatus.OPEN_PROBLEM,
            paperUrl = "https://arxiv.org/abs/2306.05836"
        ),
        FrontierResearchTemplate(
            id = "front_civil_self_healing",
            title = "Self-Healing Concrete & AI Seismic Early Warning (Civil Engineering)",
            summary = "Cement production emits ~8% of global CO2 while aging bridges crack rapidly. Scaling bio-mineralizing self-healing concrete paired with low-cost IoT seismic anomaly sensors remains an urgent structural frontier.",
            domain = ResearchDomain.CIVIL_MECHANICAL,
            status = ResearchStatus.ACTIVE_RESEARCH,
            paperUrl = "https://scholar.google.com/scholar?q=self+healing+concrete+microbial+civil+engineering"
        ),
        FrontierResearchTemplate(
            id = "front_mech_robotics",
            title = "Dexterous Soft-Robotic Manipulation & Solid-State Thermal Cooling (Mechanical)",
            summary = "Robots still struggle with human-level tactile dexterity on deformable objects, while AI chips hit thermal walls. Co-designing tactile soft actuators and micro-fluidic phase-change cooling is wide open.",
            domain = ResearchDomain.CIVIL_MECHANICAL,
            status = ResearchStatus.TECH_BREAKTHROUGH,
            paperUrl = "https://arxiv.org/abs/2402.10329"
        ),
        FrontierResearchTemplate(
            id = "front_energy_grid",
            title = "Grid-Scale Long-Duration Storage & AI Microgrid Stabilization (Electrical)",
            summary = "As solar and wind exceed 50% grid penetration, millisecond inverter frequency control and ultra-low-cost iron-air/sodium-ion seasonal batteries are critical unsolved energy engineering challenges.",
            domain = ResearchDomain.ENERGY_AEROSPACE,
            status = ResearchStatus.OPEN_PROBLEM,
            paperUrl = "https://scholar.google.com/scholar?q=grid+scale+long+duration+energy+storage+microgrid+AI"
        ),
        FrontierResearchTemplate(
            id = "front_aero_reusable",
            title = "Reusable Hypersonic Thermal Shielding & Orbital Debris Capture (Aerospace)",
            summary = "Low-Earth orbit congestion threatens satellite infrastructure while rapid spacecraft reuse demands ultra-high-temperature ceramic composites capable of surviving repeated atmospheric reentry.",
            domain = ResearchDomain.ENERGY_AEROSPACE,
            status = ResearchStatus.ACTIVE_RESEARCH,
            paperUrl = "https://scholar.google.com/scholar?q=reusable+thermal+protection+orbital+debris+removal"
        ),
        FrontierResearchTemplate(
            id = "front_biomed_mrna",
            title = "De Novo Protein Design & Closed-Loop Neural Prosthetics (Biomedical)",
            summary = "Generative protein models predict folding, yet designing non-immunogenic personalized cancer vaccines and drift-free brain-computer interfaces that work safely for decades remains unsolved.",
            domain = ResearchDomain.BIOMEDICAL,
            status = ResearchStatus.TECH_BREAKTHROUGH,
            paperUrl = "https://scholar.google.com/scholar?q=generative+protein+design+closed+loop+neural+interface"
        ),
        FrontierResearchTemplate(
            id = "front_climate_dac",
            title = "Sub-$100/Ton Direct Air Carbon Capture & 1km Flood Diffusion Models (Climate)",
            summary = "Pairing physics-informed weather diffusion with novel low-energy sorbent materials to slash direct air capture energy demand and forecast flash floods hours earlier.",
            domain = ResearchDomain.CLIMATE_HEALTH,
            status = ResearchStatus.OPEN_PROBLEM,
            paperUrl = "https://arxiv.org/abs/2309.15214"
        ),
        FrontierResearchTemplate(
            id = "front_zero_copy_lake",
            title = "Sub-Second Streaming Joins Across Multi-Engine Iceberg Lakehouses (Data Systems)",
            summary = "Unifying low-latency operational state with petabyte analytical open table formats without duplicating storage or suffering from compaction write-amplification.",
            domain = ResearchDomain.DATA_SYSTEMS,
            status = ResearchStatus.TECH_BREAKTHROUGH,
            paperUrl = "https://iceberg.apache.org/"
        )
    )
}
