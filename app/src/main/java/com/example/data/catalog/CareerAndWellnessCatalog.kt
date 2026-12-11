package com.example.data.catalog

import com.example.data.model.CareerGrowthComparison
import com.example.data.model.ChallengeTestRule
import com.example.data.model.CodingChallenge
import com.example.data.model.CompanyOpportunity
import com.example.data.model.GateQuestion
import com.example.data.model.LearningTrack
import com.example.data.model.LegendQuote
import com.example.data.model.MindPeaceSong
import com.example.data.model.ProblemPlatform
import com.example.data.model.SkillDescriptor
import com.example.data.model.SocialMentor

object CareerAndWellnessCatalog {

    val leetCodeAndHackerRankProblems: List<CodingChallenge> = listOf(
        CodingChallenge(
            id = "lc_two_sum",
            title = "Two Sum (Hash Map O(n))",
            track = LearningTrack.DATA_SCIENTIST,
            difficulty = "Easy",
            language = "Python",
            xpReward = 70,
            platform = ProblemPlatform.LEETCODE,
            problemCode = "LC #1",
            sourceUrl = "https://leetcode.com/problems/two-sum/",
            shortTermGrowthTip = "Short-Term (Today • 15m): Contrast O(n²) nested loops vs O(n) hash lookup; memorize the complement pattern for 3Sum and Subarray Sum Equals K.",
            longTermGrowthTip = "Long-Term (Career Scale): Hash indexing powers in-memory feature stores, distributed hash joins in Apache Spark, and duplicate-event suppression at 5,000+ req/sec.",
            prompt = "Given an integer list `nums` and integer `target`, return indices of the two numbers that add up to `target` in O(n) time using a dictionary.",
            sampleInput = "nums = [2, 7, 11, 15], target = 9",
            expectedOutput = "[0, 1]",
            starterCode = """
                def two_sum(nums, target):
                    seen = {}
                    for i, num in enumerate(nums):
                        # Check if complement exists in seen
                        pass
                    return []
            """.trimIndent(),
            hint = "Compute comp = target - num. If comp in seen, return [seen[comp], i], else set seen[num] = i.",
            referenceSolution = """
                def two_sum(nums, target):
                    seen = {}
                    for i, num in enumerate(nums):
                        comp = target - num
                        if comp in seen:
                            return [seen[comp], i]
                        seen[num] = i
                    return []
            """.trimIndent(),
            testRules = listOf(
                ChallengeTestRule("Uses hash map / dict lookup", listOf("seen", "in seen")),
                ChallengeTestRule("Computes complement target - num", listOf("target -")),
                ChallengeTestRule("Iterates with enumerate(nums)", listOf("enumerate")),
                ChallengeTestRule("Returns pair of indices", listOf("return ["))
            )
        ),
        CodingChallenge(
            id = "lc_max_subarray",
            title = "Maximum Subarray — Kadane's Algorithm",
            track = LearningTrack.DATA_SCIENTIST,
            difficulty = "Medium",
            language = "Python",
            xpReward = 95,
            platform = ProblemPlatform.LEETCODE,
            problemCode = "LC #53",
            sourceUrl = "https://leetcode.com/problems/maximum-subarray/",
            shortTermGrowthTip = "Short-Term (This Week • 20m): Trace Kadane's recurrence on all-negative arrays and unlock Maximum Product Subarray (LC #152).",
            longTermGrowthTip = "Long-Term (Career Scale): Online streaming DP (O(1) state) is the foundation for real-time financial drawdown monitors, anomaly burst detectors, and signal segmentation.",
            prompt = "Find the contiguous subarray within `nums` which has the largest sum and return its sum in O(n) time.",
            sampleInput = "nums = [-2, 1, -3, 4, -1, 2, 1, -5, 4]",
            expectedOutput = "6 (subarray [4, -1, 2, 1])",
            starterCode = """
                def max_subarray(nums):
                    curr = best = nums[0]
                    for x in nums[1:]:
                        # Apply Kadane recurrence
                        pass
                    return best
            """.trimIndent(),
            hint = "curr = max(x, curr + x) and best = max(best, curr).",
            referenceSolution = """
                def max_subarray(nums):
                    curr = best = nums[0]
                    for x in nums[1:]:
                        curr = max(x, curr + x)
                        best = max(best, curr)
                    return best
            """.trimIndent(),
            testRules = listOf(
                ChallengeTestRule("Tracks running curr sum with max(x, curr + x)", listOf("max(", "curr +")),
                ChallengeTestRule("Updates global best sum", listOf("best", "max(")),
                ChallengeTestRule("Loops once over nums[1:]", listOf("for", "nums[1:]"))
            )
        ),
        CodingChallenge(
            id = "lc_buy_sell_stock",
            title = "Best Time to Buy & Sell Stock (Greedy)",
            track = LearningTrack.DATA_ANALYST,
            difficulty = "Easy",
            language = "Python",
            xpReward = 75,
            platform = ProblemPlatform.LEETCODE,
            problemCode = "LC #121",
            sourceUrl = "https://leetcode.com/problems/best-time-to-buy-and-sell-stock/",
            shortTermGrowthTip = "Short-Term (Today • 15m): Maintain `min_price` in a single left-to-right pass instead of comparing every future pair; next try LC #122.",
            longTermGrowthTip = "Long-Term (Career Scale): Causal single-pass state tracking prevents look-ahead leakage in quantitative finance backtests and time-series feature pipelines.",
            prompt = "Given daily stock `prices`, return the maximum profit achievable from one buy followed by one later sell (or 0 if no profit is possible).",
            sampleInput = "prices = [7, 1, 5, 3, 6, 4]",
            expectedOutput = "5 (Buy at 1, Sell at 6)",
            starterCode = """
                def max_profit(prices):
                    min_price = float('inf')
                    best = 0
                    for p in prices:
                        # Update min_price and best profit
                        pass
                    return best
            """.trimIndent(),
            hint = "min_price = min(min_price, p); best = max(best, p - min_price).",
            referenceSolution = """
                def max_profit(prices):
                    min_price = float('inf')
                    best = 0
                    for p in prices:
                        min_price = min(min_price, p)
                        best = max(best, p - min_price)
                    return best
            """.trimIndent(),
            testRules = listOf(
                ChallengeTestRule("Updates running min_price", listOf("min_price", "min(")),
                ChallengeTestRule("Computes candidate profit p - min_price", listOf("- min_price")),
                ChallengeTestRule("Tracks global best profit with max()", listOf("best", "max("))
            )
        ),
        CodingChallenge(
            id = "lc_dept_top3_salaries",
            title = "Department Top Three Salaries (SQL)",
            track = LearningTrack.DATA_ENGINEER,
            difficulty = "Hard",
            language = "SQL",
            xpReward = 120,
            platform = ProblemPlatform.LEETCODE,
            problemCode = "LC #185",
            sourceUrl = "https://leetcode.com/problems/department-top-three-salaries/",
            shortTermGrowthTip = "Short-Term (Interview Ready • 25m): Know the exact difference between ROW_NUMBER(), RANK(), and DENSE_RANK() when ties appear.",
            longTermGrowthTip = "Long-Term (Career Scale): Partitioned window functions power Top-K leaderboards, warehouse deduplication, and multi-terabyte Snowflake/BigQuery marts.",
            prompt = "Find employees who are high earners (top 3 unique salaries) in each department from `Employee(id, name, salary, departmentId)` joined with `Department(id, name)`.",
            sampleInput = "Employee + Department tables",
            expectedOutput = "Department, Employee, Salary for DENSE_RANK() <= 3",
            starterCode = """
                WITH ranked AS (
                  SELECT d.name AS Department, e.name AS Employee, e.salary AS Salary,
                    -- Rank unique salaries per department
                  FROM Employee e
                  JOIN Department d ON e.departmentId = d.id
                )
                SELECT Department, Employee, Salary
                FROM ranked
                WHERE rnk <= 3;
            """.trimIndent(),
            hint = "Use DENSE_RANK() OVER (PARTITION BY d.id ORDER BY e.salary DESC) AS rnk.",
            referenceSolution = """
                WITH ranked AS (
                  SELECT d.name AS Department, e.name AS Employee, e.salary AS Salary,
                    DENSE_RANK() OVER (PARTITION BY d.id ORDER BY e.salary DESC) AS rnk
                  FROM Employee e
                  JOIN Department d ON e.departmentId = d.id
                )
                SELECT Department, Employee, Salary
                FROM ranked
                WHERE rnk <= 3;
            """.trimIndent(),
            testRules = listOf(
                ChallengeTestRule("Uses DENSE_RANK() for unique salary ties", listOf("dense_rank", "over")),
                ChallengeTestRule("Partitions by department", listOf("partition by")),
                ChallengeTestRule("Orders salary descending", listOf("order by", "salary", "desc")),
                ChallengeTestRule("Filters top 3 ranks", listOf("<= 3"))
            )
        ),
        CodingChallenge(
            id = "lc_num_islands",
            title = "Number of Islands (Grid DFS/BFS)",
            track = LearningTrack.DATA_SCIENTIST,
            difficulty = "Medium",
            language = "Python",
            xpReward = 110,
            platform = ProblemPlatform.LEETCODE,
            problemCode = "LC #200",
            sourceUrl = "https://leetcode.com/problems/number-of-islands/",
            shortTermGrowthTip = "Short-Term (This Week • 30m): Practice marking visited cells in-place ('0') during DFS/BFS to avoid extra O(M×N) visited sets.",
            longTermGrowthTip = "Long-Term (Career Scale): Connected-component traversal underpins satellite image segmentation, fraud-ring graph detection, and social network clustering.",
            prompt = "Given a 2D binary grid of `'1'` (land) and `'0'` (water), count the total number of disconnected islands (4-directional adjacency).",
            sampleInput = "grid = [['1','1','0'],['1','0','0'],['0','0','1']]",
            expectedOutput = "2",
            starterCode = """
                def num_islands(grid):
                    rows, cols = len(grid), len(grid[0])
                    def dfs(r, c):
                        # Guard bounds, mark visited, recurse 4 neighbors
                        pass
                    islands = 0
                    for r in range(rows):
                        for c in range(cols):
                            if grid[r][c] == '1':
                                islands += 1
                                dfs(r, c)
                    return islands
            """.trimIndent(),
            hint = "If r < 0 or c < 0 or r >= rows or c >= cols or grid[r][c] != '1': return. Set grid[r][c] = '0' and call dfs on (r+1,c), (r-1,c), (r,c+1), (r,c-1).",
            referenceSolution = """
                def num_islands(grid):
                    rows, cols = len(grid), len(grid[0])
                    def dfs(r, c):
                        if r < 0 or c < 0 or r >= rows or c >= cols or grid[r][c] != '1':
                            return
                        grid[r][c] = '0'
                        dfs(r + 1, c)
                        dfs(r - 1, c)
                        dfs(r, c + 1)
                        dfs(r, c - 1)
                    islands = 0
                    for r in range(rows):
                        for c in range(cols):
                            if grid[r][c] == '1':
                                islands += 1
                                dfs(r, c)
                    return islands
            """.trimIndent(),
            testRules = listOf(
                ChallengeTestRule("Checks grid boundaries and land cell", listOf("rows", "cols", "'1'")),
                ChallengeTestRule("Marks cell visited as '0'", listOf("grid[r][c] = '0'")),
                ChallengeTestRule("Recurses on 4-directional neighbors", listOf("dfs(r + 1", "dfs(r - 1"))
            )
        ),
        CodingChallenge(
            id = "hr_top_competitors",
            title = "Top Competitors Multi-Join (SQL)",
            track = LearningTrack.DATA_ANALYST,
            difficulty = "Medium",
            language = "SQL",
            xpReward = 90,
            platform = ProblemPlatform.HACKERRANK,
            problemCode = "HR SQL",
            sourceUrl = "https://www.hackerrank.com/challenges/full-score/problem",
            shortTermGrowthTip = "Short-Term (Today • 20m): Remember SQL execution order (FROM → JOIN → WHERE → GROUP BY → HAVING → ORDER BY) so aggregate filters go in HAVING.",
            longTermGrowthTip = "Long-Term (Career Scale): Multi-table normalized joins and HAVING filters are daily bread for SaaS revenue attribution and enterprise BI reporting.",
            prompt = "Print `hacker_id` and `name` of hackers who achieved full scores for more than one challenge, ordered by descending count of full-score challenges and ascending `hacker_id`.",
            sampleInput = "Hackers, Submissions, Challenges, Difficulty tables",
            expectedOutput = "hacker_id, name HAVING COUNT(*) > 1",
            starterCode = """
                SELECT h.hacker_id, h.name
                FROM Submissions s
                JOIN Challenges c ON s.challenge_id = c.challenge_id
                JOIN Difficulty d ON c.difficulty_level = d.difficulty_level
                JOIN Hackers h ON s.hacker_id = h.hacker_id
                WHERE s.score = d.score
                -- Group, filter > 1 full scores, and order properly
                ;
            """.trimIndent(),
            hint = "GROUP BY h.hacker_id, h.name HAVING COUNT(DISTINCT s.challenge_id) > 1 ORDER BY COUNT(DISTINCT s.challenge_id) DESC, h.hacker_id ASC.",
            referenceSolution = """
                SELECT h.hacker_id, h.name
                FROM Submissions s
                JOIN Challenges c ON s.challenge_id = c.challenge_id
                JOIN Difficulty d ON c.difficulty_level = d.difficulty_level
                JOIN Hackers h ON s.hacker_id = h.hacker_id
                WHERE s.score = d.score
                GROUP BY h.hacker_id, h.name
                HAVING COUNT(DISTINCT s.challenge_id) > 1
                ORDER BY COUNT(DISTINCT s.challenge_id) DESC, h.hacker_id ASC;
            """.trimIndent(),
            testRules = listOf(
                ChallengeTestRule("Groups by hacker_id and name", listOf("group by", "hacker_id")),
                ChallengeTestRule("Filters full scores > 1 with HAVING", listOf("having", "count", "> 1")),
                ChallengeTestRule("Orders by count DESC then hacker_id ASC", listOf("order by", "desc"))
            )
        ),
        CodingChallenge(
            id = "hr_matrix_diagonal",
            title = "Diagonal Difference (NumPy / Python)",
            track = LearningTrack.DATA_ANALYST,
            difficulty = "Easy",
            language = "Python",
            xpReward = 65,
            platform = ProblemPlatform.HACKERRANK,
            problemCode = "HR Algo",
            sourceUrl = "https://www.hackerrank.com/challenges/diagonal-difference/problem",
            shortTermGrowthTip = "Short-Term (Today • 10m): Practice index mirroring `n - 1 - i` cleanly; then rewrite it as a 1-line NumPy `np.trace` & `np.fliplr`.",
            longTermGrowthTip = "Long-Term (Career Scale): Matrix trace and diagonal indexing are core to covariance matrices, confusion matrices, and neural network tensor operations.",
            prompt = "Given a square matrix `arr` of size n x n, calculate the absolute difference between the sums of its primary and secondary diagonals.",
            sampleInput = "arr = [[11, 2, 4], [4, 5, 6], [10, 8, -12]]",
            expectedOutput = "15 (|4 - 19|)",
            starterCode = """
                def diagonal_difference(arr):
                    n = len(arr)
                    # Sum primary arr[i][i] and secondary arr[i][n - 1 - i]
                    return 0
            """.trimIndent(),
            hint = "primary = sum(arr[i][i] for i in range(n)); secondary = sum(arr[i][n - 1 - i] for i in range(n)); return abs(primary - secondary).",
            referenceSolution = """
                def diagonal_difference(arr):
                    n = len(arr)
                    primary = sum(arr[i][i] for i in range(n))
                    secondary = sum(arr[i][n - 1 - i] for i in range(n))
                    return abs(primary - secondary)
            """.trimIndent(),
            testRules = listOf(
                ChallengeTestRule("Indexes primary diagonal arr[i][i]", listOf("[i][i]")),
                ChallengeTestRule("Indexes secondary diagonal n - 1 - i", listOf("n - 1 - i")),
                ChallengeTestRule("Returns absolute difference with abs()", listOf("abs("))
            )
        ),
        CodingChallenge(
            id = "hr_coin_change_dp",
            title = "The Coin Change Problem (Dynamic Programming)",
            track = LearningTrack.DATA_SCIENTIST,
            difficulty = "Medium",
            language = "Python",
            xpReward = 115,
            platform = ProblemPlatform.HACKERRANK,
            problemCode = "HR DP",
            sourceUrl = "https://www.hackerrank.com/challenges/coin-change/problem",
            shortTermGrowthTip = "Short-Term (This Week • 25m): Loop outer over `coins` and inner over `amount` to count combinations (not permutations) in O(N × M) time and O(N) space.",
            longTermGrowthTip = "Long-Term (Career Scale): Unbounded knapsack DP generalizes directly to ad-budget allocation, cloud bin-packing, and resource optimization engines.",
            prompt = "Given an integer `amount` and list of unique `coins`, return the number of distinct combinations of coins that sum up to `amount`.",
            sampleInput = "amount = 4, coins = [1, 2, 3]",
            expectedOutput = "4 ({1,1,1,1}, {1,1,2}, {2,2}, {1,3})",
            starterCode = """
                def count_ways(amount, coins):
                    dp = [0] * (amount + 1)
                    dp[0] = 1
                    for coin in coins:
                        # Update dp[a] += dp[a - coin]
                        pass
                    return dp[amount]
            """.trimIndent(),
            hint = "For each coin in coins, iterate for a in range(coin, amount + 1): dp[a] += dp[a - coin].",
            referenceSolution = """
                def count_ways(amount, coins):
                    dp = [0] * (amount + 1)
                    dp[0] = 1
                    for coin in coins:
                        for a in range(coin, amount + 1):
                            dp[a] += dp[a - coin]
                    return dp[amount]
            """.trimIndent(),
            testRules = listOf(
                ChallengeTestRule("Initializes base case dp[0] = 1", listOf("dp[0] = 1")),
                ChallengeTestRule("Iterates amount starting from coin", listOf("range(coin")),
                ChallengeTestRule("Applies DP transition dp[a] += dp[a - coin]", listOf("dp[a - coin]"))
            )
        ),
        CodingChallenge(
            id = "gfg_subarray_given_sum",
            title = "Indexes of Subarray Sum (Sliding Window)",
            track = LearningTrack.DATA_ENGINEER,
            difficulty = "Medium",
            language = "Python",
            xpReward = 95,
            platform = ProblemPlatform.GEEKSFORGEEKS,
            problemCode = "GFG Top-50",
            sourceUrl = "https://www.geeksforgeeks.org/problems/subarray-with-given-sum-1587115621/1",
            shortTermGrowthTip = "Short-Term (Today • 20m): Expand `right` to grow window sum and shrink `left` while `curr > target`; return 1-based `[left+1, right+1]`.",
            longTermGrowthTip = "Long-Term (Career Scale): Two-pointer sliding windows power real-time Kafka rolling-window aggregations and network traffic burst detection in O(n) time.",
            prompt = "Given a non-negative integer array `arr` and `target`, find the first contiguous subarray whose sum equals `target` and return its 1-based `[start, end]` indices (or `[-1]`).",
            sampleInput = "arr = [1, 2, 3, 7, 5], target = 12",
            expectedOutput = "[2, 4] (2 + 3 + 7 = 12)",
            starterCode = """
                def subarray_sum(arr, target):
                    left = 0
                    curr = 0
                    for right, val in enumerate(arr):
                        curr += val
                        # Shrink window while curr > target
                        pass
                    return [-1]
            """.trimIndent(),
            hint = "While curr > target and left <= right: curr -= arr[left]; left += 1. If curr == target: return [left + 1, right + 1].",
            referenceSolution = """
                def subarray_sum(arr, target):
                    left = 0
                    curr = 0
                    for right, val in enumerate(arr):
                        curr += val
                        while curr > target and left <= right:
                            curr -= arr[left]
                            left += 1
                        if curr == target:
                            return [left + 1, right + 1]
                    return [-1]
            """.trimIndent(),
            testRules = listOf(
                ChallengeTestRule("Shrinks left pointer while curr > target", listOf("while", "curr > target", "left += 1")),
                ChallengeTestRule("Checks curr == target", listOf("curr == target")),
                ChallengeTestRule("Returns 1-based [left + 1, right + 1]", listOf("left + 1", "right + 1"))
            )
        ),
        CodingChallenge(
            id = "gfg_missing_in_array",
            title = "Missing in Array (Gauss Sum / XOR)",
            track = LearningTrack.DATA_ANALYST,
            difficulty = "Easy",
            language = "Python",
            xpReward = 65,
            platform = ProblemPlatform.GEEKSFORGEEKS,
            problemCode = "GFG Must-Do",
            sourceUrl = "https://www.geeksforgeeks.org/problems/missing-number-in-array1416/1",
            shortTermGrowthTip = "Short-Term (Today • 10m): Use expected sum `n * (n + 1) // 2 - sum(arr)` for O(n) time and O(1) space without sorting.",
            longTermGrowthTip = "Long-Term (Career Scale): Checksum & sequence-gap invariants detect dropped log partitions and missing transaction IDs in financial ETL pipelines.",
            prompt = "Given an array `arr` containing `n - 1` distinct integers in the range `1..n`, return the single missing integer in O(n) time and O(1) space.",
            sampleInput = "arr = [1, 2, 3, 5] (n = 5)",
            expectedOutput = "4",
            starterCode = """
                def missing_number(arr):
                    n = len(arr) + 1
                    # Return expected Gauss sum minus actual sum
                    return 0
            """.trimIndent(),
            hint = "expected = n * (n + 1) // 2; return expected - sum(arr).",
            referenceSolution = """
                def missing_number(arr):
                    n = len(arr) + 1
                    expected = n * (n + 1) // 2
                    return expected - sum(arr)
            """.trimIndent(),
            testRules = listOf(
                ChallengeTestRule("Computes n * (n + 1) // 2", listOf("n + 1", "// 2")),
                ChallengeTestRule("Subtracts sum(arr)", listOf("sum(arr)"))
            )
        ),
        CodingChallenge(
            id = "gfg_detect_loop_ll",
            title = "Detect Cycle in Linked List (Floyd's)",
            track = LearningTrack.DATA_SCIENTIST,
            difficulty = "Medium",
            language = "Python",
            xpReward = 90,
            platform = ProblemPlatform.GEEKSFORGEEKS,
            problemCode = "GFG DSA",
            sourceUrl = "https://www.geeksforgeeks.org/problems/detect-loop-in-linked-list/1",
            shortTermGrowthTip = "Short-Term (Interview Core • 15m): Advance `slow = slow.next` and `fast = fast.next.next`; if they meet, a cycle exists in O(1) extra memory.",
            longTermGrowthTip = "Long-Term (Career Scale): Cycle detection prevents infinite DAG loops in Airflow/dbt dependency graphs and detects circular references in graph databases.",
            prompt = "Given the `head` of a singly linked list, return `True` if there is a loop/cycle in the list, otherwise `False`, using O(1) space.",
            sampleInput = "1 -> 3 -> 4 -> (back to 3)",
            expectedOutput = "True",
            starterCode = """
                def has_cycle(head):
                    slow = fast = head
                    while fast and fast.next:
                        # Move slow by 1 and fast by 2
                        pass
                    return False
            """.trimIndent(),
            hint = "slow = slow.next; fast = fast.next.next; if slow == fast: return True.",
            referenceSolution = """
                def has_cycle(head):
                    slow = fast = head
                    while fast and fast.next:
                        slow = slow.next
                        fast = fast.next.next
                        if slow == fast:
                            return True
                    return False
            """.trimIndent(),
            testRules = listOf(
                ChallengeTestRule("Moves slow pointer 1 step", listOf("slow = slow.next")),
                ChallengeTestRule("Moves fast pointer 2 steps", listOf("fast = fast.next.next")),
                ChallengeTestRule("Returns True when slow == fast", listOf("slow == fast", "return True"))
            )
        ),
        CodingChallenge(
            id = "cf_watermelon_4a",
            title = "Watermelon — Parity & Edge Case (CF #4A)",
            track = LearningTrack.DATA_ANALYST,
            difficulty = "Easy",
            language = "Python",
            xpReward = 60,
            platform = ProblemPlatform.CODEFORCES,
            problemCode = "CF 4A • 800",
            sourceUrl = "https://codeforces.com/problemset/problem/4/A",
            shortTermGrowthTip = "Short-Term (Warmup • 5m): Never forget edge case `w == 2` (splits into 1+1, which are odd)! Check `w > 2 and w % 2 == 0`.",
            longTermGrowthTip = "Long-Term (Career Scale): Boundary-condition discipline prevents subtle off-by-one and edge-case bugs in production data validation rules.",
            prompt = "Given an integer weight `w` of a watermelon, return `'YES'` if it can be divided into two positive even-weight parts, else `'NO'`.",
            sampleInput = "w = 8 (and edge case w = 2)",
            expectedOutput = "'YES' for 8, 'NO' for 2",
            starterCode = """
                def can_split_even(w):
                    # Return 'YES' if w can split into two positive even parts
                    return 'NO'
            """.trimIndent(),
            hint = "Return 'YES' if w > 2 and w % 2 == 0 else 'NO'.",
            referenceSolution = """
                def can_split_even(w):
                    return 'YES' if w > 2 and w % 2 == 0 else 'NO'
            """.trimIndent(),
            testRules = listOf(
                ChallengeTestRule("Guards boundary w > 2", listOf("w > 2")),
                ChallengeTestRule("Checks even parity w % 2 == 0", listOf("w % 2 == 0")),
                ChallengeTestRule("Returns YES / NO", listOf("YES", "NO"))
            )
        ),
        CodingChallenge(
            id = "cf_boredom_455a",
            title = "Boredom — House Robber on Values (CF #455A)",
            track = LearningTrack.DATA_SCIENTIST,
            difficulty = "Hard",
            language = "Python",
            xpReward = 130,
            platform = ProblemPlatform.CODEFORCES,
            problemCode = "CF 455A • 1500",
            sourceUrl = "https://codeforces.com/problemset/problem/455/A",
            shortTermGrowthTip = "Short-Term (CP Jump • 30m): Aggregate total points per value `pts[x] = x * freq[x]`, then run House Robber DP: `dp[i] = max(dp[i-1], dp[i-2] + pts[i])`.",
            longTermGrowthTip = "Long-Term (Career Scale): Transforming raw event streams into value-frequency histograms before optimization solves scheduling & ad-slot conflicts cleanly.",
            prompt = "Picking value `x` earns `x` points and deletes all `x-1` and `x+1`. Given array `nums`, return the maximum points achievable.",
            sampleInput = "nums = [1, 2, 1, 3, 2, 2, 2, 2, 3]",
            expectedOutput = "10 (pick all five 2s)",
            starterCode = """
                from collections import Counter
                def max_boredom_points(nums):
                    if not nums:
                        return 0
                    freq = Counter(nums)
                    mx = max(nums)
                    prev2, prev1 = 0, freq[1]
                    for v in range(2, mx + 1):
                        # DP transition: skip v or take v * freq[v] + prev2
                        pass
                    return prev1
            """.trimIndent(),
            hint = "curr = max(prev1, prev2 + v * freq[v]); prev2, prev1 = prev1, curr.",
            referenceSolution = """
                from collections import Counter
                def max_boredom_points(nums):
                    if not nums:
                        return 0
                    freq = Counter(nums)
                    mx = max(nums)
                    prev2, prev1 = 0, freq[1]
                    for v in range(2, mx + 1):
                        curr = max(prev1, prev2 + v * freq[v])
                        prev2, prev1 = prev1, curr
                    return prev1
            """.trimIndent(),
            testRules = listOf(
                ChallengeTestRule("Counts value frequencies", listOf("Counter", "freq")),
                ChallengeTestRule("Uses O(1) space DP transition", listOf("max(prev1", "v * freq[v]")),
                ChallengeTestRule("Shifts prev2 and prev1", listOf("prev2"))
            )
        ),
        CodingChallenge(
            id = "cc_chef_subarrays",
            title = "Chef and Subarrays — Sum Equals Product",
            track = LearningTrack.DATA_ANALYST,
            difficulty = "Medium",
            language = "Python",
            xpReward = 85,
            platform = ProblemPlatform.CODECHEF,
            problemCode = "CC CHEFARRP",
            sourceUrl = "https://www.codechef.com/problems/CHEFARRP",
            shortTermGrowthTip = "Short-Term (Today • 15m): Maintain running `s` and `p` inside the inner loop from `i` to `n-1` so you avoid recomputing subarrays in O(n³).",
            longTermGrowthTip = "Long-Term (Career Scale): Incremental prefix/running-state updates speed up feature generation across millions of tabular windows.",
            prompt = "Count the number of contiguous subarrays of positive integers `arr` whose sum equals their product.",
            sampleInput = "arr = [1, 3, 2]",
            expectedOutput = "4 ([1], [3], [2], [1,3,2])",
            starterCode = """
                def count_equal_sum_product(arr):
                    n = len(arr)
                    count = 0
                    for i in range(n):
                        s, p = 0, 1
                        for j in range(i, n):
                            # Update s and p, increment count when equal
                            pass
                    return count
            """.trimIndent(),
            hint = "s += arr[j]; p *= arr[j]; if s == p: count += 1.",
            referenceSolution = """
                def count_equal_sum_product(arr):
                    n = len(arr)
                    count = 0
                    for i in range(n):
                        s, p = 0, 1
                        for j in range(i, n):
                            s += arr[j]
                            p *= arr[j]
                            if s == p:
                                count += 1
                    return count
            """.trimIndent(),
            testRules = listOf(
                ChallengeTestRule("Accumulates running sum s += arr[j]", listOf("s += arr[j]")),
                ChallengeTestRule("Accumulates running product p *= arr[j]", listOf("p *= arr[j]")),
                ChallengeTestRule("Counts matches when s == p", listOf("s == p", "count += 1"))
            )
        ),
        CodingChallenge(
            id = "ib_merge_intervals",
            title = "Merge Overlapping Intervals (Greedy Sort)",
            track = LearningTrack.DATA_ENGINEER,
            difficulty = "Medium",
            language = "Python",
            xpReward = 100,
            platform = ProblemPlatform.INTERVIEWBIT,
            problemCode = "IB Arrays",
            sourceUrl = "https://www.interviewbit.com/problems/merge-overlapping-intervals/",
            shortTermGrowthTip = "Short-Term (FAANG Favorite • 20m): Sort intervals by start time first; if `start <= merged[-1][1]`, extend the end with `max()`, else append.",
            longTermGrowthTip = "Long-Term (Career Scale): Interval merging powers user sessionization, cloud billing uptime windows, and time-range partition compaction.",
            prompt = "Given a list of `[start, end]` intervals, merge all overlapping intervals and return a sorted list of non-overlapping intervals.",
            sampleInput = "intervals = [[1,3],[2,6],[8,10],[15,18]]",
            expectedOutput = "[[1,6],[8,10],[15,18]]",
            starterCode = """
                def merge_intervals(intervals):
                    intervals.sort(key=lambda x: x[0])
                    merged = []
                    for start, end in intervals:
                        # Merge if overlapping with merged[-1], else append
                        pass
                    return merged
            """.trimIndent(),
            hint = "If not merged or start > merged[-1][1]: merged.append([start, end]) else: merged[-1][1] = max(merged[-1][1], end).",
            referenceSolution = """
                def merge_intervals(intervals):
                    intervals.sort(key=lambda x: x[0])
                    merged = []
                    for start, end in intervals:
                        if not merged or start > merged[-1][1]:
                            merged.append([start, end])
                        else:
                            merged[-1][1] = max(merged[-1][1], end)
                    return merged
            """.trimIndent(),
            testRules = listOf(
                ChallengeTestRule("Sorts intervals by start time", listOf("sort")),
                ChallengeTestRule("Checks overlap against merged[-1][1]", listOf("merged[-1][1]")),
                ChallengeTestRule("Extends end using max()", listOf("max("))
            )
        ),
        CodingChallenge(
            id = "kaggle_stratified_cv",
            title = "Leakage-Free Stratified K-Fold Pipeline",
            track = LearningTrack.DATA_SCIENTIST,
            difficulty = "Medium",
            language = "Python",
            xpReward = 115,
            platform = ProblemPlatform.KAGGLE,
            problemCode = "Kaggle ML",
            sourceUrl = "https://www.kaggle.com/competitions/titanic",
            shortTermGrowthTip = "Short-Term (ML Interviews • 20m): ALWAYS wrap scalers/imputers inside `sklearn.pipeline.Pipeline` BEFORE `cross_val_score` so validation folds never leak statistics.",
            longTermGrowthTip = "Long-Term (Career Scale): Leakage-free CV pipelines separate Kaggle Grandmasters & Staff ML Engineers from models that fail in production.",
            prompt = "Build a leak-free `Pipeline` with `StandardScaler` and `LogisticRegression` and evaluate ROC-AUC with `StratifiedKFold(n_splits=5)`.",
            sampleInput = "X (features), y (binary survival target)",
            expectedOutput = "Mean 5-fold Stratified ROC-AUC score",
            starterCode = """
                from sklearn.model_selection import StratifiedKFold, cross_val_score
                from sklearn.pipeline import Pipeline
                from sklearn.preprocessing import StandardScaler
                from sklearn.linear_model import LogisticRegression

                def evaluate_cv(X, y):
                    pipe = Pipeline([
                        # Add StandardScaler and LogisticRegression
                    ])
                    cv = StratifiedKFold(n_splits=5, shuffle=True, random_state=42)
                    scores = cross_val_score(pipe, X, y, cv=cv, scoring='roc_auc')
                    return scores.mean()
            """.trimIndent(),
            hint = "Pipeline([('scaler', StandardScaler()), ('clf', LogisticRegression(max_iter=1000))]).",
            referenceSolution = """
                from sklearn.model_selection import StratifiedKFold, cross_val_score
                from sklearn.pipeline import Pipeline
                from sklearn.preprocessing import StandardScaler
                from sklearn.linear_model import LogisticRegression

                def evaluate_cv(X, y):
                    pipe = Pipeline([
                        ('scaler', StandardScaler()),
                        ('clf', LogisticRegression(max_iter=1000))
                    ])
                    cv = StratifiedKFold(n_splits=5, shuffle=True, random_state=42)
                    scores = cross_val_score(pipe, X, y, cv=cv, scoring='roc_auc')
                    return scores.mean()
            """.trimIndent(),
            testRules = listOf(
                ChallengeTestRule("Includes StandardScaler inside Pipeline", listOf("StandardScaler")),
                ChallengeTestRule("Includes LogisticRegression inside Pipeline", listOf("LogisticRegression")),
                ChallengeTestRule("Uses StratifiedKFold with roc_auc", listOf("StratifiedKFold", "roc_auc"))
            )
        )
    )

    val gateQuestions: List<GateQuestion> = listOf(
        GateQuestion(
            id = "gate_da_1",
            subject = "Linear Algebra (GATE DA)",
            yearTag = "GATE DA 2024 Pattern",
            marks = 2,
            prompt = "If A is a 3×3 real symmetric matrix with eigenvalues 2, 5, and -1, what are the trace and determinant of A²?",
            options = listOf(
                "Trace = 6, Det = -10",
                "Trace = 30, Det = 100",
                "Trace = 36, Det = 100",
                "Trace = 30, Det = -100"
            ),
            correctIndex = 1,
            explanation = "Eigenvalues of A² are 2²=4, 5²=25, (-1)²=1. Trace(A²) = 4 + 25 + 1 = 30, and Det(A²) = 4 × 25 × 1 = 100."
        ),
        GateQuestion(
            id = "gate_da_2",
            subject = "Probability & Statistics (GATE DA)",
            yearTag = "GATE DA 2025 Pattern",
            marks = 2,
            prompt = "A fair die is rolled repeatedly until a 6 appears. What is the expected number of rolls required?",
            options = listOf("3", "5", "6", "12"),
            correctIndex = 2,
            explanation = "This follows a Geometric distribution with p = 1/6. The expected value E[X] = 1/p = 6 rolls."
        ),
        GateQuestion(
            id = "gate_cs_3",
            subject = "Algorithms (GATE CS)",
            yearTag = "GATE CS Core",
            marks = 2,
            prompt = "What is the tight asymptotic time complexity of building a binary max-heap from an unsorted array of n elements using bottom-up heapify?",
            options = listOf("O(n log n)", "O(n)", "O(log n)", "O(n²)"),
            correctIndex = 1,
            explanation = "Bottom-up Floyd heap construction sums work over heights: Σ (n / 2^(h+1)) · h = O(n)."
        ),
        GateQuestion(
            id = "gate_cs_4",
            subject = "DBMS & SQL (GATE CS/DA)",
            yearTag = "GATE CS Core",
            marks = 1,
            prompt = "Which normal form eliminates partial functional dependencies of non-prime attributes on a candidate key?",
            options = listOf("1NF", "2NF", "3NF", "BCNF"),
            correctIndex = 1,
            explanation = "Second Normal Form (2NF) removes partial dependencies on any proper subset of a candidate key."
        ),
        GateQuestion(
            id = "gate_da_5",
            subject = "Machine Learning (GATE DA)",
            yearTag = "GATE DA 2024 Pattern",
            marks = 2,
            prompt = "In Principal Component Analysis (PCA) on a centered data matrix X, the first principal component direction maximizes:",
            options = listOf(
                "The L1 norm of the projected points",
                "The variance of the projections along a unit vector w (wᵀΣw)",
                "The number of non-zero feature weights",
                "The cross-entropy loss with class labels"
            ),
            correctIndex = 1,
            explanation = "PCA selects the unit eigenvector of the covariance matrix Σ corresponding to the largest eigenvalue, maximizing projected variance wᵀΣw."
        )
    )

    val companiesDirectory: List<CompanyOpportunity> = listOf(
        CompanyOpportunity(
            id = "comp_google",
            companyName = "Google / DeepMind",
            industry = "Big Tech & AI Research",
            roles = listOf("Data Scientist", "ML Engineer", "Analytics Engineer"),
            requiredSkills = listOf("Python", "SQL", "Causal Inference", "JAX/PyTorch", "A/B Experimentation"),
            growthOutlook = "High global impact, L3 → Staff L6 IC ladder, world-class research & cloud data scale.",
            careersUrl = "https://www.google.com/about/careers/applications/"
        ),
        CompanyOpportunity(
            id = "comp_nvidia",
            companyName = "NVIDIA",
            industry = "AI Hardware & Accelerated Computing",
            roles = listOf("Deep Learning Data Scientist", "GPU Data Pipeline Engineer", "Systems ML Engineer"),
            requiredSkills = listOf("CUDA / RAPIDS", "PyTorch", "Distributed Training", "C++ / Python"),
            growthOutlook = "Rapidly expanding AI infrastructure demand across autonomous vehicles, LLMs & robotics.",
            careersUrl = "https://www.nvidia.com/en-us/about-nvidia/careers/"
        ),
        CompanyOpportunity(
            id = "comp_databricks",
            companyName = "Databricks",
            industry = "Data Lakehouse & Cloud Platforms",
            roles = listOf("Solutions Architect", "Data Platform Engineer", "Applied AI Scientist"),
            requiredSkills = listOf("Apache Spark", "Delta Lake / Iceberg", "SQL Optimization", "MLflow"),
            growthOutlook = "Category leader in modern Lakehouse engineering and enterprise generative AI.",
            careersUrl = "https://www.databricks.com/company/careers"
        ),
        CompanyOpportunity(
            id = "comp_isro",
            companyName = "ISRO / DRDO",
            industry = "Aerospace, Defense & National Research",
            roles = listOf("Scientist/Engineer 'SC'", "Remote Sensing Data Analyst", "Flight Control ML Engineer"),
            requiredSkills = listOf("GATE CS/DA/EC/ME", "Signal Processing", "GIS & Satellite Imagery", "Embedded C/Python"),
            growthOutlook = "Prestigious national R&D missions in space launch, earth observation, and autonomous systems.",
            careersUrl = "https://www.isro.gov.in/Careers.html"
        ),
        CompanyOpportunity(
            id = "comp_stripe",
            companyName = "Stripe",
            industry = "FinTech & Global Payments",
            roles = listOf("Risk & Fraud Data Scientist", "Data Infrastructure Engineer", "Product Analyst"),
            requiredSkills = listOf("Real-time Fraud ML", "Kafka/Flink", "Experimentation", "SQL & Financial Modeling"),
            growthOutlook = "High-bar engineering culture solving real-time anomaly detection at global payment scale.",
            careersUrl = "https://stripe.com/jobs"
        ),
        CompanyOpportunity(
            id = "comp_siemens",
            companyName = "Siemens & Bosch Industrial AI",
            industry = "Industrial IoT, Energy & Manufacturing",
            roles = listOf("Industrial Data Scientist", "Digital Twin Engineer", "Predictive Maintenance Analyst"),
            requiredSkills = listOf("Time-Series Forecasting", "IoT Telemetry", "Edge ML", "Mechanical/Electrical Domain"),
            growthOutlook = "Bridges core engineering (Mechanical/Electrical/Civil) with high-value AI automation.",
            careersUrl = "https://jobs.siemens.com/"
        )
    )

    val socialMentors: List<SocialMentor> = listOf(
        SocialMentor(
            id = "soc_andrew",
            name = "Andrew Ng",
            platform = "LinkedIn",
            specialty = "AI Strategy, Deep Learning & Agentic Workflows",
            whyFollow = "Weekly practical AI breakthroughs, career advice, and DeepLearning.AI short courses.",
            profileUrl = "https://www.linkedin.com/in/andrewyng/"
        ),
        SocialMentor(
            id = "soc_zach",
            name = "Zach Wilson (EcZachly)",
            platform = "LinkedIn",
            specialty = "Data Engineering, Spark, Iceberg & System Design",
            whyFollow = "Production-grade data modeling patterns, salary negotiation, and free DE bootcamps.",
            profileUrl = "https://www.linkedin.com/in/eczachly/"
        ),
        SocialMentor(
            id = "soc_chip",
            name = "Chip Huyen",
            platform = "LinkedIn",
            specialty = "ML Systems Design & AI Engineering",
            whyFollow = "Author of AI Engineering; shares crisp architectures for RAG, evaluation, and real-world ML.",
            profileUrl = "https://www.linkedin.com/in/chiphuyen/"
        ),
        SocialMentor(
            id = "soc_cassie",
            name = "Cassie Kozyrkov",
            platform = "LinkedIn",
            specialty = "Decision Intelligence & Applied Statistics",
            whyFollow = "Makes statistical thinking, bias, and executive data leadership crystal clear.",
            profileUrl = "https://www.linkedin.com/in/kozyrkov/"
        ),
        SocialMentor(
            id = "soc_striver",
            name = "Raj Vikramaditya (Striver / takeUforward)",
            platform = "Instagram & YouTube",
            specialty = "DSA, LeetCode Patterns & Placement Prep",
            whyFollow = "Structured A2Z DSA sheets and interview breakdown reels for product tech roles.",
            profileUrl = "https://takeuforward.org/"
        ),
        SocialMentor(
            id = "soc_krish",
            name = "Krish Naik",
            platform = "YouTube & LinkedIn",
            specialty = "End-to-End Data Science, MLOps & GenAI",
            whyFollow = "Full open-source project walkthroughs tailored for learners transitioning into DS/AI.",
            profileUrl = "https://www.linkedin.com/in/naikkrish/"
        ),
        SocialMentor(
            id = "soc_alex",
            name = "Alex Freberg (Alex The Analyst)",
            platform = "YouTube & Instagram",
            specialty = "Data Analytics, SQL, Power BI & Portfolio Building",
            whyFollow = "Practical step-by-step roadmaps for landing your first Data Analyst job.",
            profileUrl = "https://www.youtube.com/@AlexTheAnalyst"
        )
    )

    val skillDescriptors: List<SkillDescriptor> = listOf(
        SkillDescriptor(
            id = "sk_python_ml",
            skillName = "Python, NumPy, Pandas & Scikit-Learn",
            stream = "Data Science & AI",
            description = "Core computational stack for cleaning messy datasets, vectorizing math operations, and training calibrated predictive models without leakage.",
            masteryChecklist = listOf("Vectorized operations over loops", "Custom sklearn Pipelines", "Memory-safe chunked DataFrames")
        ),
        SkillDescriptor(
            id = "sk_sql_warehouse",
            skillName = "Analytical SQL, Modeling & Query Tuning",
            stream = "Data Engineering & Analytics",
            description = "Writing window functions, star-schema dimensional models, and partition-pruned queries that scale to terabytes efficiently.",
            masteryChecklist = listOf("ROW_NUMBER / LAG / Rolling windows", "EXPLAIN plan tuning", "dbt tests & lineage")
        ),
        SkillDescriptor(
            id = "sk_distributed",
            skillName = "Distributed Systems (Spark, Kafka & Iceberg)",
            stream = "Data Engineering",
            description = "Architecting fault-tolerant batch and streaming pipelines with ACID guarantees and sub-second freshness.",
            masteryChecklist = listOf("Broadcast vs Shuffle joins", "Idempotent partition backfills", "Event-time watermarks")
        ),
        SkillDescriptor(
            id = "sk_business_story",
            skillName = "Experimentation, Product Sense & Storytelling",
            stream = "Data Analyst & Leadership",
            description = "Translating ambiguous business problems into testable hypotheses, guardrail KPIs, and persuasive executive decisions.",
            masteryChecklist = listOf("A/B power & CUPED", "Cohort & funnel diagnostics", "Pyramid Principle decks")
        )
    )

    val careerGrowthPaths: List<CareerGrowthComparison> = listOf(
        CareerGrowthComparison(
            streamTitle = "Data Science & Applied AI",
            bestFor = "Builders who love math, predictive modeling, LLMs, and measurable product lift.",
            jobLadderPath = "Junior DS → Data Scientist → Senior DS → Staff / Principal Scientist → VP of AI (High R&D impact + equity).",
            businessStartupPath = "Vertical AI SaaS (healthcare/legal/finops copilots), niche predictive analytics API, or specialized AI consulting agency.",
            coreSkills = listOf("Python", "Statistics", "ML/DL", "RAG & Eval", "Product Experimentation")
        ),
        CareerGrowthComparison(
            streamTitle = "Data Engineering & Cloud Infrastructure",
            bestFor = "Systems thinkers who enjoy scalable pipelines, SQL internals, and reliability engineering.",
            jobLadderPath = "Analytics Engineer → Data Engineer → Senior DE → Staff Data Architect → Head of Data Platform.",
            businessStartupPath = "Data pipeline modernization consultancy, managed ETL/observability micro-SaaS, or FinOps cloud cost optimizer.",
            coreSkills = listOf("SQL", "Spark/Iceberg", "Kafka", "dbt/Airflow", "Cloud IaC")
        ),
        CareerGrowthComparison(
            streamTitle = "Data Analytics & Decision Intelligence",
            bestFor = "Strategists who connect raw numbers directly to revenue growth, marketing ROI, and UX.",
            jobLadderPath = "Business Analyst → Senior Product Analyst → Analytics Manager → Director of BI / Chief Data Officer.",
            businessStartupPath = "Fractional Head of Analytics for D2C/SaaS brands, automated BI template studio, or conversion-rate optimization agency.",
            coreSkills = listOf("SQL", "BI & Dashboards", "Cohort Retention", "Pricing/Revenue Strategy")
        ),
        CareerGrowthComparison(
            streamTitle = "Core Engineering + AI (GATE / Industrial R&D)",
            bestFor = "Mechanical, Civil, Electrical, and Aerospace engineers combining physics with AI digital twins.",
            jobLadderPath = "GATE → M.Tech/IIT or PSU/ISRO Scientist → Lead R&D Engineer → Chief Technology Architect.",
            businessStartupPath = "Industrial IoT predictive maintenance startup, drone/GIS structural inspection service, or smart microgrid energy analytics.",
            coreSkills = listOf("GATE Fundamentals", "IoT Sensors", "Digital Twins", "Edge AI", "Domain Physics")
        )
    )

    val legendaryQuotes: List<LegendQuote> = listOf(
        LegendQuote(
            id = "q_kalam",
            figureName = "Dr. A.P.J. Abdul Kalam",
            eraAndTitle = "Missile Man of India • Aerospace Scientist & 11th President",
            quote = "Dream is not that which you see while sleeping; it is something that does not let you sleep.",
            takeaway = "Pair relentless daily skill-building with a bold mission larger than yourself."
        ),
        LegendQuote(
            id = "q_vivekananda",
            figureName = "Swami Vivekananda",
            eraAndTitle = "Philosopher & Youth Visionary",
            quote = "Arise, awake, and stop not till the goal is reached. Take up one idea. Make that one idea your life.",
            takeaway = "Deep focus on one skill block every day outperforms scattered effort."
        ),
        LegendQuote(
            id = "q_ramanujan",
            figureName = "Srinivasa Ramanujan",
            eraAndTitle = "Mathematical Genius • Number Theory & Infinite Series",
            quote = "An equation for me has no meaning unless it expresses a thought of God.",
            takeaway = "Curiosity and self-taught mastery can break every barrier of background or resources."
        ),
        LegendQuote(
            id = "q_aryabhata",
            figureName = "Aryabhata",
            eraAndTitle = "Ancient Mathematician & Astronomer (476–550 CE)",
            quote = "Just as a person in a boat moving forward sees stationary objects moving backward, so the stationary stars appear to move westward as Earth rotates.",
            takeaway = "Question assumptions with first-principles observation and mathematical proof."
        ),
        LegendQuote(
            id = "q_cv_raman",
            figureName = "Sir C.V. Raman",
            eraAndTitle = "Nobel Laureate in Physics • Discoverer of the Raman Effect",
            quote = "Ask the right questions, and nature will open the doors to her secrets.",
            takeaway = "Great science begins with sharper questions, not just expensive equipment."
        ),
        LegendQuote(
            id = "q_einstein",
            figureName = "Albert Einstein",
            eraAndTitle = "Theoretical Physicist • Relativity",
            quote = "It is not that I'm so smart, it's just that I stay with problems longer.",
            takeaway = "Persistence through difficult bugs, proofs, and models is the ultimate superpower."
        ),
        LegendQuote(
            id = "q_curie",
            figureName = "Marie Curie",
            eraAndTitle = "Two-Time Nobel Laureate • Physics & Chemistry",
            quote = "Nothing in life is to be feared, it is only to be understood. Now is the time to understand more, so that we may fear less.",
            takeaway = "Turn intimidating exams, math, or interviews into structured systems you understand."
        ),
        LegendQuote(
            id = "q_tesla",
            figureName = "Nikola Tesla",
            eraAndTitle = "Electrical Engineer & Inventor • AC Power Systems",
            quote = "The present is theirs; the future, for which I really worked, is mine.",
            takeaway = "Build foundational engineering capabilities that compound over decades."
        )
    )

    val mindPeaceSongs: List<MindPeaceSong> = listOf(
        MindPeaceSong(
            id = "mp_raag_yaman",
            title = "Raag Yaman — Evening Bansuri Flute",
            vibeCategory = "Indian Classical Calm",
            artistOrStyle = "Bamboo Flute & Tanpura Drone",
            moodBenefit = "Slows heart rate and brings serene clarity before deep coding or GATE revision.",
            listenUrl = "https://www.youtube.com/results?search_query=raag+yaman+bansuri+flute+peaceful+study"
        ),
        MindPeaceSong(
            id = "mp_lofi_coding",
            title = "Midnight Lo-Fi — Deep Flow Coding Beats",
            vibeCategory = "Focus & Flow",
            artistOrStyle = "Warm Vinyl Lo-Fi Instrumental",
            moodBenefit = "Steady 75 BPM rhythm helps sustain focus during Python notebooks & SQL practice.",
            listenUrl = "https://www.youtube.com/results?search_query=lofi+hip+hop+radio+beats+to+relax+study+to"
        ),
        MindPeaceSong(
            id = "mp_rain_piano",
            title = "Gentle Monsoon Rain & Soft Piano",
            vibeCategory = "Stress Relief",
            artistOrStyle = "Acoustic Piano + Rain Ambience",
            moodBenefit = "Masks background noise and dissolves interview or exam anxiety.",
            listenUrl = "https://www.youtube.com/results?search_query=gentle+rain+soft+piano+study+peace"
        ),
        MindPeaceSong(
            id = "mp_alpha_waves",
            title = "40Hz Gamma / Alpha Focus Soundscape",
            vibeCategory = "Deep Concentration",
            artistOrStyle = "Ambient Binaural Synthesizer",
            moodBenefit = "Ideal for reading dense research papers and deriving mathematical proofs.",
            listenUrl = "https://www.youtube.com/results?search_query=alpha+waves+study+focus+music+ambient"
        ),
        MindPeaceSong(
            id = "mp_uplift_sunrise",
            title = "Morning Positivity Acoustic Strings",
            vibeCategory = "Good Vibes & Energy",
            artistOrStyle = "Uplifting Guitar & Ambient Pads",
            moodBenefit = "Starts your study block with optimism, gratitude, and calm momentum.",
            listenUrl = "https://www.youtube.com/results?search_query=uplifting+morning+acoustic+good+vibes+instrumental"
        )
    )

    val mindPeaceAffirmations: List<String> = listOf(
        "I do not need to master everything today; one focused hour builds unstoppable momentum.",
        "Every tough bug, failed quiz, or tough interview question is data making me sharper.",
        "My mind is calm, analytical, and creative. I learn deeply at my own steady pace.",
        "Small daily consistency beats bursts of burnout. Breathe, focus, and build."
    )

    val interviewSectors: List<String> = listOf(
        "Big Tech & AI",
        "FinTech & Quant",
        "Core Engineering & IoT",
        "Healthcare & Biotech",
        "Startup & Product SaaS",
        "PSU / Research (ISRO/DRDO)"
    )

    val sampleInterviewQuestions: Map<String, List<String>> = mapOf(
        "Big Tech & AI" to listOf(
            "How would you detect and fix data leakage in a time-series churn model?",
            "Design an A/B test when network effects exist between users in control and treatment."
        ),
        "FinTech & Quant" to listOf(
            "Your fraud detection dataset has 0.15% positive labels. Which metrics and threshold strategy will you use?",
            "How do you guarantee sub-20ms feature lookup latency without training-serving skew?"
        ),
        "Core Engineering & IoT" to listOf(
            "How would you build a predictive maintenance pipeline for 10,000 factory vibration sensors?",
            "Explain how physics constraints improve ML forecasting when labeled failure events are scarce."
        ),
        "Healthcare & Biotech" to listOf(
            "How do you evaluate calibration and fairness of a clinical triage model across hospital populations?",
            "How do you handle missing lab measurements that are Not Missing At Random (MNAR)?"
        ),
        "Startup & Product SaaS" to listOf(
            "D7 retention dropped 12% after a redesign. Walk through your exact SQL & cohort diagnostic plan.",
            "How do you prioritize building a simple heuristic vs a complex ML model on a 3-person team?"
        ),
        "PSU / Research (ISRO/DRDO)" to listOf(
            "Compare SVD and PCA mathematically, and explain how you handle noisy sensor telemetry.",
            "How do you validate safety-critical estimation algorithms under out-of-distribution conditions?"
        )
    )
}
