package com.example.data.catalog

import com.example.data.model.CareerGrowthComparison
import com.example.data.model.ChallengeTestRule
import com.example.data.model.CodingChallenge
import com.example.data.model.CompanyOpportunity
import com.example.data.model.GateQuestion
import com.example.data.model.LearningTrack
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
        ),
        CodingChallenge(
            id = "df_second_largest",
            title = "Second Largest Distinct Value",
            track = LearningTrack.DATA_ANALYST,
            difficulty = "Easy",
            language = "Python",
            xpReward = 60,
            platform = ProblemPlatform.DHITECHNE,
            problemCode = "DhiTechne Original",
            prompt = "Return the second largest distinct number in a list, or None if it does not exist. Use one pass.",
            sampleInput = "nums = [4, 9, 9, 2, 7]",
            expectedOutput = "7",
            starterCode = """
def second_largest(nums):
    largest = second = None
    # one pass yahan likho
    return second
            """.trimIndent(),
            hint = "Track largest and second separately; skip duplicates of largest.",
            referenceSolution = """
def second_largest(nums):
    largest = second = None
    for x in nums:
        if largest is None or x > largest:
            second = largest
            largest = x
        elif x != largest and (second is None or x > second):
            second = x
    return second
            """.trimIndent(),
            testRules = listOf(
                ChallengeTestRule("Uses largest", listOf("largest")),
                ChallengeTestRule("Uses second", listOf("second")),
                ChallengeTestRule("Uses for x in nums", listOf("for x in nums"))
            )
        ),
        CodingChallenge(
            id = "df_move_zeroes",
            title = "Stable Zero Shift",
            track = LearningTrack.DATA_ENGINEER,
            difficulty = "Easy",
            language = "Python",
            xpReward = 60,
            platform = ProblemPlatform.DHITECHNE,
            problemCode = "DhiTechne Original",
            prompt = "Move all zeroes to the end while keeping the relative order of non-zero values. Return a new list.",
            sampleInput = "nums = [0, 3, 0, 5, 1]",
            expectedOutput = "[3, 5, 1, 0, 0]",
            starterCode = """
def move_zeroes(nums):
    # order bigde bina zero peeche bhejo
    return nums
            """.trimIndent(),
            hint = "Collect non-zero values first, then append the counted zeroes.",
            referenceSolution = """
def move_zeroes(nums):
    kept = [x for x in nums if x != 0]
    return kept + [0] * (len(nums) - len(kept))
            """.trimIndent(),
            testRules = listOf(
                ChallengeTestRule("Uses kept", listOf("kept")),
                ChallengeTestRule("Uses len(nums)", listOf("len(nums)"))
            )
        ),
        CodingChallenge(
            id = "df_rotate_array",
            title = "Rotate List by k Places",
            track = LearningTrack.DATA_ENGINEER,
            difficulty = "Easy",
            language = "Python",
            xpReward = 65,
            platform = ProblemPlatform.DHITECHNE,
            problemCode = "DhiTechne Original",
            prompt = "Rotate a list to the right by k places. k may be larger than the list length.",
            sampleInput = "nums = [1, 2, 3, 4], k = 6",
            expectedOutput = "[3, 4, 1, 2]",
            starterCode = """
def rotate(nums, k):
    if not nums:
        return nums
    # k ko chhota karo, phir slice jodo
    return nums
            """.trimIndent(),
            hint = "First reduce k with modulo, then join the two slices.",
            referenceSolution = """
def rotate(nums, k):
    if not nums:
        return nums
    k %= len(nums)
    return nums[-k:] + nums[:-k] if k else nums[:]
            """.trimIndent(),
            testRules = listOf(
                ChallengeTestRule("Uses k %= len(nums)", listOf("k %= len(nums)")),
                ChallengeTestRule("Uses nums[-k:]", listOf("nums[-k:]"))
            )
        ),
        CodingChallenge(
            id = "df_prefix_range",
            title = "Range Sum with Prefix Sums",
            track = LearningTrack.DATA_ANALYST,
            difficulty = "Easy",
            language = "Python",
            xpReward = 70,
            platform = ProblemPlatform.DHITECHNE,
            problemCode = "DhiTechne Original",
            prompt = "Build prefix sums and answer the sum of nums[left:right+1] in O(1) after O(n) preparation.",
            sampleInput = "nums = [2, 5, 1, 4], left = 1, right = 3",
            expectedOutput = "10",
            starterCode = """
def range_sum(nums, left, right):
    prefix = [0]
    # prefix banao
    return 0
            """.trimIndent(),
            hint = "prefix[i+1] = prefix[i] + nums[i]; answer = prefix[right+1] - prefix[left].",
            referenceSolution = """
def range_sum(nums, left, right):
    prefix = [0]
    for x in nums:
        prefix.append(prefix[-1] + x)
    return prefix[right + 1] - prefix[left]
            """.trimIndent(),
            testRules = listOf(
                ChallengeTestRule("Uses prefix.append", listOf("prefix.append")),
                ChallengeTestRule("Uses prefix[right + 1]", listOf("prefix[right + 1]"))
            )
        ),
        CodingChallenge(
            id = "df_longest_unique",
            title = "Longest Window Without Repeats",
            track = LearningTrack.DATA_SCIENTIST,
            difficulty = "Medium",
            language = "Python",
            xpReward = 95,
            platform = ProblemPlatform.DHITECHNE,
            problemCode = "DhiTechne Original",
            prompt = "Find the length of the longest substring without repeating characters using a sliding window.",
            sampleInput = "s = 'abcaefb'",
            expectedOutput = "5",
            starterCode = """
def longest_unique(s):
    seen = {}
    left = best = 0
    # window aage badhao
    return best
            """.trimIndent(),
            hint = "Keep last seen index; move left past a repeat inside the window.",
            referenceSolution = """
def longest_unique(s):
    seen = {}
    left = best = 0
    for right, ch in enumerate(s):
        if ch in seen and seen[ch] >= left:
            left = seen[ch] + 1
        seen[ch] = right
        best = max(best, right - left + 1)
    return best
            """.trimIndent(),
            testRules = listOf(
                ChallengeTestRule("Uses seen[ch]", listOf("seen[ch]")),
                ChallengeTestRule("Uses left = seen[ch] + 1", listOf("left = seen[ch] + 1")),
                ChallengeTestRule("Uses enumerate(s)", listOf("enumerate(s)"))
            )
        ),
        CodingChallenge(
            id = "df_valid_brackets",
            title = "Balanced Brackets Check",
            track = LearningTrack.FULL_STACK_DATA,
            difficulty = "Easy",
            language = "Python",
            xpReward = 70,
            platform = ProblemPlatform.DHITECHNE,
            problemCode = "DhiTechne Original",
            prompt = "Return True if brackets (), [] and {} are correctly opened and closed in order.",
            sampleInput = "s = '{[()]}'",
            expectedOutput = "True",
            starterCode = """
def is_balanced(s):
    stack = []
    pairs = {')': '(', ']': '[', '}': '{'}
    # stack se jaancho
    return not stack
            """.trimIndent(),
            hint = "Push opening brackets; a closing bracket must match the stack top.",
            referenceSolution = """
def is_balanced(s):
    stack = []
    pairs = {')': '(', ']': '[', '}': '{'}
    for ch in s:
        if ch in pairs.values():
            stack.append(ch)
        elif ch in pairs:
            if not stack or stack.pop() != pairs[ch]:
                return False
    return not stack
            """.trimIndent(),
            testRules = listOf(
                ChallengeTestRule("Uses stack.append", listOf("stack.append")),
                ChallengeTestRule("Uses stack.pop()", listOf("stack.pop()")),
                ChallengeTestRule("Uses pairs[ch]", listOf("pairs[ch]"))
            )
        ),
        CodingChallenge(
            id = "df_min_stack",
            title = "Stack That Knows Its Minimum",
            track = LearningTrack.FULL_STACK_DATA,
            difficulty = "Medium",
            language = "Python",
            xpReward = 90,
            platform = ProblemPlatform.DHITECHNE,
            problemCode = "DhiTechne Original",
            prompt = "Implement push, pop, top and get_min so every operation is O(1).",
            sampleInput = "push 5, push 3, push 7, get_min, pop, get_min",
            expectedOutput = "3, then 3",
            starterCode = """
class MinStack:
    def __init__(self):
        self.items = []
    # push, pop, top, get_min likho
            """.trimIndent(),
            hint = "Store pairs of value and minimum-so-far.",
            referenceSolution = """
class MinStack:
    def __init__(self):
        self.items = []
    def push(self, x):
        current_min = x if not self.items else min(x, self.items[-1][1])
        self.items.append((x, current_min))
    def pop(self):
        return self.items.pop()[0]
    def top(self):
        return self.items[-1][0]
    def get_min(self):
        return self.items[-1][1]
            """.trimIndent(),
            testRules = listOf(
                ChallengeTestRule("Uses current_min", listOf("current_min")),
                ChallengeTestRule("Uses self.items.append", listOf("self.items.append")),
                ChallengeTestRule("Uses get_min", listOf("get_min"))
            )
        ),
        CodingChallenge(
            id = "df_first_occurrence",
            title = "First Occurrence by Binary Search",
            track = LearningTrack.DATA_ENGINEER,
            difficulty = "Easy",
            language = "Python",
            xpReward = 70,
            platform = ProblemPlatform.DHITECHNE,
            problemCode = "DhiTechne Original",
            prompt = "In a sorted list, return the first index of target, or -1. Use binary search, not a linear scan.",
            sampleInput = "nums = [1, 2, 2, 2, 5], target = 2",
            expectedOutput = "1",
            starterCode = """
def first_index(nums, target):
    lo, hi, ans = 0, len(nums) - 1, -1
    # beech se jaancho
    return ans
            """.trimIndent(),
            hint = "When you find target, record it and keep searching the left half.",
            referenceSolution = """
def first_index(nums, target):
    lo, hi, ans = 0, len(nums) - 1, -1
    while lo <= hi:
        mid = (lo + hi) // 2
        if nums[mid] == target:
            ans = mid
            hi = mid - 1
        elif nums[mid] < target:
            lo = mid + 1
        else:
            hi = mid - 1
    return ans
            """.trimIndent(),
            testRules = listOf(
                ChallengeTestRule("Uses while lo <= hi", listOf("while lo <= hi")),
                ChallengeTestRule("Uses mid = (lo + hi) // 2", listOf("mid = (lo + hi) // 2")),
                ChallengeTestRule("Uses hi = mid - 1", listOf("hi = mid - 1"))
            )
        ),
        CodingChallenge(
            id = "df_pair_sorted",
            title = "Pair Sum in a Sorted List",
            track = LearningTrack.DATA_ANALYST,
            difficulty = "Easy",
            language = "Python",
            xpReward = 65,
            platform = ProblemPlatform.DHITECHNE,
            problemCode = "DhiTechne Original",
            prompt = "A sorted list is given. Return two values that add to target using two pointers, or an empty list.",
            sampleInput = "nums = [1, 3, 4, 6, 9], target = 10",
            expectedOutput = "[1, 9]",
            starterCode = """
def pair_sum(nums, target):
    left, right = 0, len(nums) - 1
    # dono sire se chalo
    return []
            """.trimIndent(),
            hint = "Sum too small: move left pointer. Sum too big: move right pointer.",
            referenceSolution = """
def pair_sum(nums, target):
    left, right = 0, len(nums) - 1
    while left < right:
        total = nums[left] + nums[right]
        if total == target:
            return [nums[left], nums[right]]
        if total < target:
            left += 1
        else:
            right -= 1
    return []
            """.trimIndent(),
            testRules = listOf(
                ChallengeTestRule("Uses left < right", listOf("left < right")),
                ChallengeTestRule("Uses total = nums[left] + nums[right]", listOf("total = nums[left] + nums[right]"))
            )
        ),
        CodingChallenge(
            id = "df_merge_sorted",
            title = "Merge Two Sorted Lists",
            track = LearningTrack.DATA_ENGINEER,
            difficulty = "Easy",
            language = "Python",
            xpReward = 65,
            platform = ProblemPlatform.DHITECHNE,
            problemCode = "DhiTechne Original",
            prompt = "Merge two sorted lists into one sorted list in linear time without using sort().",
            sampleInput = "a = [1, 4, 7], b = [2, 3, 8]",
            expectedOutput = "[1, 2, 3, 4, 7, 8]",
            starterCode = """
def merge_sorted(a, b):
    i = j = 0
    out = []
    # chhota wala pehle lo
    return out
            """.trimIndent(),
            hint = "Compare both heads and take the smaller one each time.",
            referenceSolution = """
def merge_sorted(a, b):
    i = j = 0
    out = []
    while i < len(a) and j < len(b):
        if a[i] <= b[j]:
            out.append(a[i]); i += 1
        else:
            out.append(b[j]); j += 1
    return out + a[i:] + b[j:]
            """.trimIndent(),
            testRules = listOf(
                ChallengeTestRule("Uses while i < len(a)", listOf("while i < len(a)")),
                ChallengeTestRule("Uses out.append", listOf("out.append"))
            )
        ),
        CodingChallenge(
            id = "df_reverse_words",
            title = "Reverse Word Order, Keep Words Intact",
            track = LearningTrack.DATA_ANALYST,
            difficulty = "Easy",
            language = "Python",
            xpReward = 55,
            platform = ProblemPlatform.DHITECHNE,
            problemCode = "DhiTechne Original",
            prompt = "Reverse the order of words in a sentence. Extra spaces should not create empty words.",
            sampleInput = "s = '  data  forge seekho '",
            expectedOutput = "'seekho forge data'",
            starterCode = """
def reverse_words(s):
    # shabdo ka kram ulta karo
    return s
            """.trimIndent(),
            hint = "split() removes extra spaces; then reverse and join.",
            referenceSolution = """
def reverse_words(s):
    return ' '.join(reversed(s.split()))
            """.trimIndent(),
            testRules = listOf(
                ChallengeTestRule("Uses s.split()", listOf("s.split()")),
                ChallengeTestRule("Uses reversed", listOf("reversed"))
            )
        ),
        CodingChallenge(
            id = "df_anagram_groups",
            title = "Group Words by Their Letters",
            track = LearningTrack.DATA_SCIENTIST,
            difficulty = "Medium",
            language = "Python",
            xpReward = 85,
            platform = ProblemPlatform.DHITECHNE,
            problemCode = "DhiTechne Original",
            prompt = "Group words that are anagrams of each other. Order inside a group follows input order.",
            sampleInput = "words = ['eat', 'tea', 'tan', 'ate', 'nat']",
            expectedOutput = "[['eat', 'tea', 'ate'], ['tan', 'nat']]",
            starterCode = """
def group_anagrams(words):
    groups = {}
    # sorted akshar key banao
    return list(groups.values())
            """.trimIndent(),
            hint = "Sorted letters make a perfect dictionary key.",
            referenceSolution = """
def group_anagrams(words):
    groups = {}
    for word in words:
        key = ''.join(sorted(word))
        groups.setdefault(key, []).append(word)
    return list(groups.values())
            """.trimIndent(),
            testRules = listOf(
                ChallengeTestRule("Uses sorted(word)", listOf("sorted(word)")),
                ChallengeTestRule("Uses setdefault", listOf("setdefault"))
            )
        ),
        CodingChallenge(
            id = "df_top_k_frequent",
            title = "Most Frequent k Values",
            track = LearningTrack.DATA_SCIENTIST,
            difficulty = "Medium",
            language = "Python",
            xpReward = 90,
            platform = ProblemPlatform.DHITECHNE,
            problemCode = "DhiTechne Original",
            prompt = "Return the k most frequent values. If frequencies tie, smaller value comes first.",
            sampleInput = "nums = [4, 4, 2, 2, 2, 7], k = 2",
            expectedOutput = "[2, 4]",
            starterCode = """
from collections import Counter

def top_k(nums, k):
    counts = Counter(nums)
    # frequency ke hisaab se chhanto
    return []
            """.trimIndent(),
            hint = "Count with Counter, then sort by (-frequency, value).",
            referenceSolution = """
from collections import Counter

def top_k(nums, k):
    counts = Counter(nums)
    ranked = sorted(counts, key=lambda x: (-counts[x], x))
    return ranked[:k]
            """.trimIndent(),
            testRules = listOf(
                ChallengeTestRule("Uses Counter(nums)", listOf("Counter(nums)")),
                ChallengeTestRule("Uses -counts[x]", listOf("-counts[x]"))
            )
        ),
        CodingChallenge(
            id = "df_kth_largest",
            title = "k-th Largest with a Small Heap",
            track = LearningTrack.DATA_ENGINEER,
            difficulty = "Medium",
            language = "Python",
            xpReward = 90,
            platform = ProblemPlatform.DHITECHNE,
            problemCode = "DhiTechne Original",
            prompt = "Find the k-th largest value using a heap of size k, not by sorting everything.",
            sampleInput = "nums = [7, 2, 9, 4, 9], k = 2",
            expectedOutput = "9",
            starterCode = """
import heapq

def kth_largest(nums, k):
    heap = []
    # heap ka size k rakho
    return heap[0]
            """.trimIndent(),
            hint = "Keep only k largest in a min-heap; its top is the answer.",
            referenceSolution = """
import heapq

def kth_largest(nums, k):
    heap = []
    for x in nums:
        heapq.heappush(heap, x)
        if len(heap) > k:
            heapq.heappop(heap)
    return heap[0]
            """.trimIndent(),
            testRules = listOf(
                ChallengeTestRule("Uses heappush", listOf("heappush")),
                ChallengeTestRule("Uses heappop", listOf("heappop")),
                ChallengeTestRule("Uses len(heap) > k", listOf("len(heap) > k"))
            )
        ),
        CodingChallenge(
            id = "df_grid_bfs",
            title = "Shortest Path in a Grid Maze",
            track = LearningTrack.FULL_STACK_DATA,
            difficulty = "Medium",
            language = "Python",
            xpReward = 105,
            platform = ProblemPlatform.DHITECHNE,
            problemCode = "DhiTechne Original",
            prompt = "Grid cells: 0 is open, 1 is wall. Return shortest steps from top-left to bottom-right moving 4-directionally, or -1.",
            sampleInput = "grid = [[0,0,1],[1,0,0],[1,1,0]]",
            expectedOutput = "4",
            starterCode = """
from collections import deque

def shortest_path(grid):
    # BFS queue banao
    return -1
            """.trimIndent(),
            hint = "Breadth-first search explores in increasing distance.",
            referenceSolution = """
from collections import deque

def shortest_path(grid):
    rows, cols = len(grid), len(grid[0])
    if grid[0][0] or grid[-1][-1]:
        return -1
    queue = deque([(0, 0, 0)])
    seen = {(0, 0)}
    while queue:
        r, c, dist = queue.popleft()
        if (r, c) == (rows - 1, cols - 1):
            return dist
        for dr, dc in [(1,0),(-1,0),(0,1),(0,-1)]:
            nr, nc = r + dr, c + dc
            if 0 <= nr < rows and 0 <= nc < cols and not grid[nr][nc] and (nr, nc) not in seen:
                seen.add((nr, nc))
                queue.append((nr, nc, dist + 1))
    return -1
            """.trimIndent(),
            testRules = listOf(
                ChallengeTestRule("Uses deque", listOf("deque")),
                ChallengeTestRule("Uses popleft", listOf("popleft")),
                ChallengeTestRule("Uses seen.add", listOf("seen.add"))
            )
        ),
        CodingChallenge(
            id = "df_components",
            title = "Count Connected Groups",
            track = LearningTrack.DATA_ENGINEER,
            difficulty = "Medium",
            language = "Python",
            xpReward = 95,
            platform = ProblemPlatform.DHITECHNE,
            problemCode = "DhiTechne Original",
            prompt = "Given n nodes and undirected edges, count connected components using DFS or BFS.",
            sampleInput = "n = 5, edges = [(0,1),(1,2),(3,4)]",
            expectedOutput = "2",
            starterCode = """
def count_components(n, edges):
    graph = {i: [] for i in range(n)}
    # adjacency banao, phir DFS
    return 0
            """.trimIndent(),
            hint = "Build adjacency, visit each unseen node and flood its group.",
            referenceSolution = """
def count_components(n, edges):
    graph = {i: [] for i in range(n)}
    for a, b in edges:
        graph[a].append(b)
        graph[b].append(a)
    seen = set()
    groups = 0
    for start in range(n):
        if start in seen:
            continue
        groups += 1
        stack = [start]
        while stack:
            node = stack.pop()
            if node in seen:
                continue
            seen.add(node)
            stack.extend(graph[node])
    return groups
            """.trimIndent(),
            testRules = listOf(
                ChallengeTestRule("Uses graph[a].append(b)", listOf("graph[a].append(b)")),
                ChallengeTestRule("Uses stack.pop()", listOf("stack.pop()")),
                ChallengeTestRule("Uses seen.add(node)", listOf("seen.add(node)"))
            )
        ),
        CodingChallenge(
            id = "df_topo_order",
            title = "Course Order Without Cycles",
            track = LearningTrack.FULL_STACK_DATA,
            difficulty = "Hard",
            language = "Python",
            xpReward = 120,
            platform = ProblemPlatform.DHITECHNE,
            problemCode = "DhiTechne Original",
            prompt = "Given prerequisites pairs (before, after), return a valid order of all courses, or an empty list if a cycle exists.",
            sampleInput = "n = 4, pairs = [(0,1),(0,2),(1,3),(2,3)]",
            expectedOutput = "[0, 1, 2, 3] (any valid order)",
            starterCode = """
from collections import deque

def course_order(n, pairs):
    # indegree ginno
    return []
            """.trimIndent(),
            hint = "Kahn method: repeatedly take nodes with indegree zero.",
            referenceSolution = """
from collections import deque

def course_order(n, pairs):
    graph = {i: [] for i in range(n)}
    indegree = [0] * n
    for before, after in pairs:
        graph[before].append(after)
        indegree[after] += 1
    queue = deque([i for i in range(n) if indegree[i] == 0])
    order = []
    while queue:
        node = queue.popleft()
        order.append(node)
        for nxt in graph[node]:
            indegree[nxt] -= 1
            if indegree[nxt] == 0:
                queue.append(nxt)
    return order if len(order) == n else []
            """.trimIndent(),
            testRules = listOf(
                ChallengeTestRule("Uses indegree[after] += 1", listOf("indegree[after] += 1")),
                ChallengeTestRule("Uses popleft", listOf("popleft")),
                ChallengeTestRule("Uses len(order) == n", listOf("len(order) == n"))
            )
        ),
        CodingChallenge(
            id = "df_coin_change",
            title = "Fewest Coins for an Amount",
            track = LearningTrack.DATA_SCIENTIST,
            difficulty = "Medium",
            language = "Python",
            xpReward = 100,
            platform = ProblemPlatform.DHITECHNE,
            problemCode = "DhiTechne Original",
            prompt = "Given coin values and an amount, return the fewest coins needed, or -1 if impossible. Unlimited coins.",
            sampleInput = "coins = [1, 3, 4], amount = 6",
            expectedOutput = "2",
            starterCode = """
def fewest_coins(coins, amount):
    dp = [10**9] * (amount + 1)
    dp[0] = 0
    # har rakam ke liye best bharo
    return -1
            """.trimIndent(),
            hint = "dp[x] = 1 + min(dp[x-coin]) over usable coins.",
            referenceSolution = """
def fewest_coins(coins, amount):
    dp = [10**9] * (amount + 1)
    dp[0] = 0
    for value in range(1, amount + 1):
        for coin in coins:
            if coin <= value:
                dp[value] = min(dp[value], dp[value - coin] + 1)
    return dp[amount] if dp[amount] != 10**9 else -1
            """.trimIndent(),
            testRules = listOf(
                ChallengeTestRule("Uses dp[value - coin]", listOf("dp[value - coin]")),
                ChallengeTestRule("Uses for coin in coins", listOf("for coin in coins"))
            )
        ),
        CodingChallenge(
            id = "df_edit_distance",
            title = "Edit Distance Between Words",
            track = LearningTrack.DATA_SCIENTIST,
            difficulty = "Hard",
            language = "Python",
            xpReward = 125,
            platform = ProblemPlatform.DHITECHNE,
            problemCode = "DhiTechne Original",
            prompt = "Minimum insertions, deletions or replacements to turn word a into word b.",
            sampleInput = "a = 'kitten', b = 'sitting'",
            expectedOutput = "3",
            starterCode = """
def edit_distance(a, b):
    # dp table banao
    return 0
            """.trimIndent(),
            hint = "DP table: equal letters copy diagonal, else 1 + min of three neighbours.",
            referenceSolution = """
def edit_distance(a, b):
    dp = [[0] * (len(b) + 1) for _ in range(len(a) + 1)]
    for i in range(len(a) + 1):
        dp[i][0] = i
    for j in range(len(b) + 1):
        dp[0][j] = j
    for i in range(1, len(a) + 1):
        for j in range(1, len(b) + 1):
            cost = 0 if a[i - 1] == b[j - 1] else 1
            dp[i][j] = min(dp[i-1][j] + 1, dp[i][j-1] + 1, dp[i-1][j-1] + cost)
    return dp[-1][-1]
            """.trimIndent(),
            testRules = listOf(
                ChallengeTestRule("Uses dp[i-1][j-1]", listOf("dp[i-1][j-1]")),
                ChallengeTestRule("Uses cost = 0 if", listOf("cost = 0 if"))
            )
        ),
        CodingChallenge(
            id = "df_lis",
            title = "Longest Increasing Run (Not Necessarily Adjacent)",
            track = LearningTrack.DATA_SCIENTIST,
            difficulty = "Hard",
            language = "Python",
            xpReward = 120,
            platform = ProblemPlatform.DHITECHNE,
            problemCode = "DhiTechne Original",
            prompt = "Length of the longest strictly increasing subsequence. Aim for O(n log n).",
            sampleInput = "nums = [3, 1, 4, 1, 5, 9, 2, 6]",
            expectedOutput = "4",
            starterCode = """
import bisect

def lis_length(nums):
    tails = []
    # har number ko sahi jagah rakho
    return len(tails)
            """.trimIndent(),
            hint = "Keep smallest possible tail for each length; binary search the place.",
            referenceSolution = """
import bisect

def lis_length(nums):
    tails = []
    for x in nums:
        pos = bisect.bisect_left(tails, x)
        if pos == len(tails):
            tails.append(x)
        else:
            tails[pos] = x
    return len(tails)
            """.trimIndent(),
            testRules = listOf(
                ChallengeTestRule("Uses bisect_left", listOf("bisect_left")),
                ChallengeTestRule("Uses tails[pos] = x", listOf("tails[pos] = x"))
            )
        ),
        CodingChallenge(
            id = "df_interval_schedule",
            title = "Maximum Non-Overlapping Meetings",
            track = LearningTrack.DATA_ANALYST,
            difficulty = "Medium",
            language = "Python",
            xpReward = 95,
            platform = ProblemPlatform.DHITECHNE,
            problemCode = "DhiTechne Original",
            prompt = "Given meeting (start, end) pairs, select the maximum number that do not overlap. Touching at endpoints is allowed.",
            sampleInput = "meetings = [(1,3),(2,4),(3,5),(5,6)]",
            expectedOutput = "3",
            starterCode = """
def max_meetings(meetings):
    # end time se sort karo
    return 0
            """.trimIndent(),
            hint = "Sort by end time and greedily take meetings that start after the last taken end.",
            referenceSolution = """
def max_meetings(meetings):
    count = 0
    last_end = None
    for start, end in sorted(meetings, key=lambda m: m[1]):
        if last_end is None or start >= last_end:
            count += 1
            last_end = end
    return count
            """.trimIndent(),
            testRules = listOf(
                ChallengeTestRule("Uses key=lambda m: m[1]", listOf("key=lambda m: m[1]")),
                ChallengeTestRule("Uses start >= last_end", listOf("start >= last_end"))
            )
        ),
        CodingChallenge(
            id = "df_fractional_knapsack",
            title = "Best Value per Kilo (Fractional Bag)",
            track = LearningTrack.DATA_ANALYST,
            difficulty = "Medium",
            language = "Python",
            xpReward = 95,
            platform = ProblemPlatform.DHITECHNE,
            problemCode = "DhiTechne Original",
            prompt = "Items have value and weight; fractions allowed. Fill capacity for maximum value, rounded to 2 decimals.",
            sampleInput = "items = [(60,10),(100,20),(120,30)], capacity = 50",
            expectedOutput = "240.0",
            starterCode = """
def best_value(items, capacity):
    # value/weight ke hisaab se sort karo
    return 0.0
            """.trimIndent(),
            hint = "Sort by value per weight, take greedily.",
            referenceSolution = """
def best_value(items, capacity):
    total = 0.0
    for value, weight in sorted(items, key=lambda x: x[0] / x[1], reverse=True):
        take = min(weight, capacity)
        total += value * take / weight
        capacity -= take
        if capacity == 0:
            break
    return round(total, 2)
            """.trimIndent(),
            testRules = listOf(
                ChallengeTestRule("Uses x[0] / x[1]", listOf("x[0] / x[1]")),
                ChallengeTestRule("Uses take = min(weight, capacity)", listOf("take = min(weight, capacity)"))
            )
        ),
        CodingChallenge(
            id = "df_union_find_cycle",
            title = "Detect a Cycle with Union-Find",
            track = LearningTrack.DATA_ENGINEER,
            difficulty = "Medium",
            language = "Python",
            xpReward = 100,
            platform = ProblemPlatform.DHITECHNE,
            problemCode = "DhiTechne Original",
            prompt = "Given undirected edges, return True if any edge connects nodes already in the same set.",
            sampleInput = "n = 3, edges = [(0,1),(1,2),(2,0)]",
            expectedOutput = "True",
            starterCode = """
def has_cycle(n, edges):
    parent = list(range(n))
    # find aur union likho
    return False
            """.trimIndent(),
            hint = "Find roots with path compression; same root means cycle.",
            referenceSolution = """
def has_cycle(n, edges):
    parent = list(range(n))
    def find(x):
        while parent[x] != x:
            parent[x] = parent[parent[x]]
            x = parent[x]
        return x
    for a, b in edges:
        ra, rb = find(a), find(b)
        if ra == rb:
            return True
        parent[ra] = rb
    return False
            """.trimIndent(),
            testRules = listOf(
                ChallengeTestRule("Uses parent[parent[x]]", listOf("parent[parent[x]]")),
                ChallengeTestRule("Uses ra == rb", listOf("ra == rb"))
            )
        ),
        CodingChallenge(
            id = "df_trie_prefix",
            title = "Count Words with a Prefix",
            track = LearningTrack.FULL_STACK_DATA,
            difficulty = "Medium",
            language = "Python",
            xpReward = 95,
            platform = ProblemPlatform.DHITECHNE,
            problemCode = "DhiTechne Original",
            prompt = "Build a simple trie from words and count how many words start with a given prefix.",
            sampleInput = "words = ['data','database','date','forge'], prefix = 'dat'",
            expectedOutput = "3",
            starterCode = """
class Trie:
    def __init__(self):
        self.root = {}
    # insert aur count_prefix likho
            """.trimIndent(),
            hint = "Each node stores how many words pass through it.",
            referenceSolution = """
class Trie:
    def __init__(self):
        self.root = {'count': 0}
    def insert(self, word):
        node = self.root
        for ch in word:
            node = node.setdefault(ch, {'count': 0})
            node['count'] += 1
    def count_prefix(self, prefix):
        node = self.root
        for ch in prefix:
            if ch not in node:
                return 0
            node = node[ch]
        return node['count']
            """.trimIndent(),
            testRules = listOf(
                ChallengeTestRule("Uses setdefault", listOf("setdefault")),
                ChallengeTestRule("Uses node['count'] += 1", listOf("node['count'] += 1")),
                ChallengeTestRule("Uses count_prefix", listOf("count_prefix"))
            )
        ),
        CodingChallenge(
            id = "df_sql_second_salary",
            title = "SQL: Second Highest Distinct Salary",
            track = LearningTrack.DATA_ANALYST,
            difficulty = "Easy",
            language = "SQL",
            xpReward = 70,
            platform = ProblemPlatform.DHITECHNE,
            problemCode = "DhiTechne Original",
            prompt = "Table employees(id, salary). Write a query returning the second highest distinct salary, or NULL if none.",
            sampleInput = "salaries: 900, 700, 900, 500",
            expectedOutput = "700",
            starterCode = """
-- employees table se dusri sabse badi salary
SELECT NULL;
            """.trimIndent(),
            hint = "Use a subquery for the maximum, then max below it.",
            referenceSolution = """
SELECT MAX(salary) AS second_highest
FROM employees
WHERE salary < (SELECT MAX(salary) FROM employees);
            """.trimIndent(),
            testRules = listOf(
                ChallengeTestRule("Uses MAX(salary)", listOf("MAX(salary)")),
                ChallengeTestRule("Uses salary <", listOf("salary <"))
            )
        ),
        CodingChallenge(
            id = "df_sql_dept_above_avg",
            title = "SQL: Departments Paying Above Overall Average",
            track = LearningTrack.DATA_ANALYST,
            difficulty = "Medium",
            language = "SQL",
            xpReward = 90,
            platform = ProblemPlatform.DHITECHNE,
            problemCode = "DhiTechne Original",
            prompt = "Table employees(id, dept, salary). List departments whose average salary is above the company average, with that average.",
            sampleInput = "dept A avg 800, dept B avg 500, company avg 650",
            expectedOutput = "A | 800",
            starterCode = """
-- department average ko company average se compare karo
SELECT dept FROM employees;
            """.trimIndent(),
            hint = "GROUP BY dept, HAVING AVG(salary) greater than a scalar subquery.",
            referenceSolution = """
SELECT dept, AVG(salary) AS avg_salary
FROM employees
GROUP BY dept
HAVING AVG(salary) > (SELECT AVG(salary) FROM employees);
            """.trimIndent(),
            testRules = listOf(
                ChallengeTestRule("Uses GROUP BY dept", listOf("GROUP BY dept")),
                ChallengeTestRule("Uses HAVING AVG(salary)", listOf("HAVING AVG(salary)"))
            )
        ),
        CodingChallenge(
            id = "df_pandas_group_filter",
            title = "Pandas: City Average Above a Threshold",
            track = LearningTrack.DATA_SCIENTIST,
            difficulty = "Medium",
            language = "Python",
            xpReward = 85,
            platform = ProblemPlatform.DHITECHNE,
            problemCode = "DhiTechne Original",
            prompt = "DataFrame df has city and marks. Return cities whose mean marks exceed 70, sorted by mean descending.",
            sampleInput = "Delhi mean 82, Patna mean 64, Pune mean 76",
            expectedOutput = "Delhi 82, Pune 76",
            starterCode = """
import pandas as pd

def strong_cities(df):
    # city wise mean nikalo
    return df
            """.trimIndent(),
            hint = "groupby mean, filter, then sort_values descending.",
            referenceSolution = """
import pandas as pd

def strong_cities(df):
    means = df.groupby('city')['marks'].mean()
    return means[means > 70].sort_values(ascending=False)
            """.trimIndent(),
            testRules = listOf(
                ChallengeTestRule("Uses groupby('city')", listOf("groupby('city')")),
                ChallengeTestRule("Uses sort_values(ascending=False)", listOf("sort_values(ascending=False)"))
            )
        ),
        CodingChallenge(
            id = "df_binary_tree_height",
            title = "Height of a Binary Tree",
            track = LearningTrack.FULL_STACK_DATA,
            difficulty = "Easy",
            language = "Python",
            xpReward = 70,
            platform = ProblemPlatform.DHITECHNE,
            problemCode = "DhiTechne Original",
            prompt = "Node has left and right children or None. Return tree height in nodes; empty tree is 0.",
            sampleInput = "root with left child only",
            expectedOutput = "2",
            starterCode = """
def height(node):
    if node is None:
        return 0
    # dono taraf ki unchai lo
    return 1
            """.trimIndent(),
            hint = "Height = 1 + max(height of children).",
            referenceSolution = """
def height(node):
    if node is None:
        return 0
    return 1 + max(height(node.left), height(node.right))
            """.trimIndent(),
            testRules = listOf(
                ChallengeTestRule("Uses height(node.left)", listOf("height(node.left)")),
                ChallengeTestRule("Uses height(node.right)", listOf("height(node.right)"))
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
        ),
        GateQuestion(
            id = "gate_os_1",
            subject = "Operating Systems (GATE CS)",
            yearTag = "DhiTechne Original Drill",
            marks = 1,
            prompt = "A process in the ready queue is selected by the scheduler to run on the CPU. Which state transition is this?",
            options = listOf("Ready to Running", "Running to Waiting", "Waiting to Ready", "New to Ready"),
            correctIndex = 0,
            explanation = "Dispatching moves a ready process to running."
        ),
        GateQuestion(
            id = "gate_os_2",
            subject = "Operating Systems (GATE CS)",
            yearTag = "DhiTechne Original Drill",
            marks = 2,
            prompt = "Frames initially contain pages 1,2,3,4 with 1 least recently used, then 2,3,4 in that order. References are 1,2,5,3 under LRU. How many page faults occur?",
            options = listOf("1", "2", "3", "4"),
            correctIndex = 1,
            explanation = "1 and 2 hit and become recent; LRU order becomes 3,4,1,2, so 5 faults and evicts 3; then 3 faults and evicts 4. That is 2 faults."
        ),
        GateQuestion(
            id = "gate_cn_1",
            subject = "Computer Networks (GATE CS)",
            yearTag = "DhiTechne Original Drill",
            marks = 1,
            prompt = "Which layer is responsible for end-to-end delivery and port addressing in the TCP/IP model?",
            options = listOf("Network", "Transport", "Data Link", "Physical"),
            correctIndex = 1,
            explanation = "Transport layer (TCP/UDP) uses port numbers for process-to-process delivery."
        ),
        GateQuestion(
            id = "gate_cn_2",
            subject = "Computer Networks (GATE CS)",
            yearTag = "DhiTechne Original Drill",
            marks = 2,
            prompt = "A channel has bandwidth 10 MHz and signal-to-noise ratio 1023 (linear). By Shannon capacity, the maximum data rate is approximately:",
            options = listOf("10 Mbps", "50 Mbps", "100 Mbps", "1023 Mbps"),
            correctIndex = 2,
            explanation = "Capacity = B log2(1+SNR) = 10 MHz x log2(1024) = 10 x 10 = 100 Mbps."
        ),
        GateQuestion(
            id = "gate_toc_1",
            subject = "Theory of Computation (GATE CS)",
            yearTag = "DhiTechne Original Drill",
            marks = 1,
            prompt = "The language of strings over {a,b} with an even number of a's is:",
            options = listOf("Regular", "Context-free but not regular", "Context-sensitive only", "Undecidable"),
            correctIndex = 0,
            explanation = "A two-state DFA tracking parity of a's accepts it, so it is regular."
        ),
        GateQuestion(
            id = "gate_toc_2",
            subject = "Theory of Computation (GATE CS)",
            yearTag = "DhiTechne Original Drill",
            marks = 2,
            prompt = "Which statement about the halting problem is correct?",
            options = listOf("It is decidable by a DFA", "It is undecidable for Turing machines", "It is solvable in polynomial time", "It applies only to finite automata"),
            correctIndex = 1,
            explanation = "No Turing machine can decide halting for all program-input pairs."
        ),
        GateQuestion(
            id = "gate_coa_1",
            subject = "Computer Organization (GATE CS)",
            yearTag = "DhiTechne Original Drill",
            marks = 2,
            prompt = "A 5-stage pipeline has stage delays 2,3,2,4,2 ns and pipeline register delay 1 ns. The clock period must be at least:",
            options = listOf("3 ns", "4 ns", "5 ns", "13 ns"),
            correctIndex = 2,
            explanation = "Clock period = max stage delay + register delay = 4 + 1 = 5 ns."
        ),
        GateQuestion(
            id = "gate_coa_2",
            subject = "Computer Organization (GATE CS)",
            yearTag = "DhiTechne Original Drill",
            marks = 1,
            prompt = "In a direct-mapped cache, two memory blocks that map to the same line will:",
            options = listOf("Always coexist", "Cause conflict misses when alternately accessed", "Increase associativity", "Be stored in registers"),
            correctIndex = 1,
            explanation = "Same line mapping means each access can evict the other: conflict misses."
        ),
        GateQuestion(
            id = "gate_ds_1",
            subject = "Data Structures (GATE CS)",
            yearTag = "DhiTechne Original Drill",
            marks = 1,
            prompt = "A binary search tree is built by inserting 10,5,15,3,7 in order. The inorder traversal is:",
            options = listOf("10,5,3,7,15", "3,5,7,10,15", "3,7,5,15,10", "15,10,7,5,3"),
            correctIndex = 1,
            explanation = "Inorder traversal of a BST gives keys in sorted order."
        ),
        GateQuestion(
            id = "gate_ds_2",
            subject = "Data Structures (GATE CS)",
            yearTag = "DhiTechne Original Drill",
            marks = 2,
            prompt = "A hash table uses open addressing with linear probing and load factor 0.5. Compared with chaining at the same load, linear probing mainly suffers from:",
            options = listOf("Primary clustering", "Pointer chasing only", "No deletions possible", "Quadratic space"),
            correctIndex = 0,
            explanation = "Linear probing forms primary clusters that grow and slow searches."
        ),
        GateQuestion(
            id = "gate_algo_1",
            subject = "Algorithms (GATE CS)",
            yearTag = "DhiTechne Original Drill",
            marks = 2,
            prompt = "The recurrence T(n) = 2T(n/2) + n log n, with T(1)=1, solves to:",
            options = listOf("Theta(n log n)", "Theta(n log^2 n)", "Theta(n^2)", "Theta(log n)"),
            correctIndex = 1,
            explanation = "At each of log n levels total work is n log n at top decreasing; master theorem case with log factor gives Theta(n log^2 n)."
        ),
        GateQuestion(
            id = "gate_dbms_1",
            subject = "DBMS (GATE CS/DA)",
            yearTag = "DhiTechne Original Drill",
            marks = 2,
            prompt = "Relation R(A,B,C) has functional dependencies A->B and B->C. The candidate key is:",
            options = listOf("A", "B", "C", "AB"),
            correctIndex = 0,
            explanation = "A determines B and through B determines C, so A is a key; no smaller nonempty set works."
        ),
        GateQuestion(
            id = "gate_dbms_2",
            subject = "DBMS (GATE CS/DA)",
            yearTag = "DhiTechne Original Drill",
            marks = 1,
            prompt = "In SQL, which clause filters groups after GROUP BY aggregation?",
            options = listOf("WHERE", "HAVING", "ORDER BY", "LIMIT"),
            correctIndex = 1,
            explanation = "HAVING filters aggregated groups; WHERE filters rows before grouping."
        ),
        GateQuestion(
            id = "gate_la_1",
            subject = "Linear Algebra (GATE DA)",
            yearTag = "DhiTechne Original Drill",
            marks = 2,
            prompt = "If a 3x3 matrix has rank 2, the dimension of its null space is:",
            options = listOf("0", "1", "2", "3"),
            correctIndex = 1,
            explanation = "Rank-nullity: rank + nullity = number of columns = 3, so nullity = 1."
        ),
        GateQuestion(
            id = "gate_la_2",
            subject = "Linear Algebra (GATE DA)",
            yearTag = "DhiTechne Original Drill",
            marks = 1,
            prompt = "Vectors (1,2) and (2,4) in R2 are:",
            options = listOf("Linearly independent", "Linearly dependent", "Orthogonal", "A basis of R2"),
            correctIndex = 1,
            explanation = "Second vector is twice the first, so they are dependent and not orthogonal."
        ),
        GateQuestion(
            id = "gate_prob_1",
            subject = "Probability (GATE DA)",
            yearTag = "DhiTechne Original Drill",
            marks = 2,
            prompt = "X is Poisson with mean 3. E[X(X-1)] equals:",
            options = listOf("3", "6", "9", "12"),
            correctIndex = 2,
            explanation = "For Poisson, factorial moment E[X(X-1)] = lambda^2 = 9."
        ),
        GateQuestion(
            id = "gate_prob_2",
            subject = "Probability (GATE DA)",
            yearTag = "DhiTechne Original Drill",
            marks = 2,
            prompt = "Events A and B are independent with P(A)=0.4 and P(B)=0.5. P(A union B) is:",
            options = listOf("0.7", "0.9", "0.2", "0.6"),
            correctIndex = 0,
            explanation = "P(A)+P(B)-P(A)P(B)=0.4+0.5-0.2=0.7."
        ),
        GateQuestion(
            id = "gate_calc_1",
            subject = "Calculus (GATE DA)",
            yearTag = "DhiTechne Original Drill",
            marks = 1,
            prompt = "The derivative of x^x for x>0 is:",
            options = listOf("x^x", "x^x (ln x + 1)", "x^(x-1)", "ln x"),
            correctIndex = 1,
            explanation = "Take logs: ln y = x ln x, so y'/y = ln x + 1."
        ),
        GateQuestion(
            id = "gate_stats_1",
            subject = "Statistics (GATE DA)",
            yearTag = "DhiTechne Original Drill",
            marks = 2,
            prompt = "A sample of size 100 has standard deviation 20. The standard error of the sample mean is:",
            options = listOf("0.2", "2", "20", "200"),
            correctIndex = 1,
            explanation = "Standard error = sigma/sqrt(n) = 20/10 = 2."
        ),
        GateQuestion(
            id = "gate_ml_1",
            subject = "Machine Learning (GATE DA)",
            yearTag = "DhiTechne Original Drill",
            marks = 1,
            prompt = "In logistic regression, the sigmoid output is interpreted as:",
            options = listOf("A class label only", "Probability of the positive class", "A distance", "A cluster centre"),
            correctIndex = 1,
            explanation = "Sigmoid maps the linear score to a probability between 0 and 1."
        ),
        GateQuestion(
            id = "gate_ml_2",
            subject = "Machine Learning (GATE DA)",
            yearTag = "DhiTechne Original Drill",
            marks = 2,
            prompt = "A model has very low training error but high test error. This most directly indicates:",
            options = listOf("Underfitting", "Overfitting", "Perfect generalisation", "Label leakage is impossible"),
            correctIndex = 1,
            explanation = "Memorising training data while failing on unseen data is overfitting."
        ),
        GateQuestion(
            id = "gate_ml_3",
            subject = "Machine Learning (GATE DA)",
            yearTag = "DhiTechne Original Drill",
            marks = 2,
            prompt = "For k-means clustering, the objective minimised is:",
            options = listOf("Cross-entropy", "Sum of squared distances to assigned centroids", "Margin width", "Log-likelihood of labels"),
            correctIndex = 1,
            explanation = "K-means minimises within-cluster sum of squared Euclidean distances."
        ),
        GateQuestion(
            id = "gate_disc_1",
            subject = "Discrete Mathematics (GATE CS)",
            yearTag = "DhiTechne Original Drill",
            marks = 2,
            prompt = "Number of ways to choose a committee of 3 from 10 people where one specified person must be included:",
            options = listOf("36", "84", "120", "720"),
            correctIndex = 0,
            explanation = "Fix the specified person, choose other 2 from 9: C(9,2)=36."
        ),
        GateQuestion(
            id = "gate_digital_1",
            subject = "Digital Logic (GATE CS)",
            yearTag = "DhiTechne Original Drill",
            marks = 1,
            prompt = "A 4-to-1 multiplexer needs how many select lines?",
            options = listOf("1", "2", "3", "4"),
            correctIndex = 1,
            explanation = "2 select lines choose among 2^2 = 4 inputs."
        ),
        GateQuestion(
            id = "gate_compiler_1",
            subject = "Compiler Design (GATE CS)",
            yearTag = "DhiTechne Original Drill",
            marks = 1,
            prompt = "Which phase checks type correctness of expressions?",
            options = listOf("Lexical analysis", "Semantic analysis", "Code generation", "Register allocation"),
            correctIndex = 1,
            explanation = "Semantic analysis performs type checking and scope resolution."
        ),
        GateQuestion(
            id = "gate_ai_1",
            subject = "Artificial Intelligence (GATE DA)",
            yearTag = "DhiTechne Original Drill",
            marks = 2,
            prompt = "In A* search, if heuristic h(n) never overestimates true remaining cost, it is called:",
            options = listOf("Inadmissible", "Admissible", "Consistent only if zero", "Greedy"),
            correctIndex = 1,
            explanation = "An admissible heuristic never overestimates, guaranteeing optimal A* with tree search."
        ),
        GateQuestion(
            id = "gate_extra_1",
            subject = "Algorithms (GATE CS)",
            yearTag = "DhiTechne Original Drill",
            marks = 1,
            prompt = "What is the worst-case time to search in a balanced binary search tree with n keys?",
            options = listOf("O(1)", "O(log n)", "O(n)", "O(n log n)"),
            correctIndex = 1,
            explanation = "Height of a balanced BST is O(log n), and search follows one root-to-leaf path."
        ),
        GateQuestion(
            id = "gate_extra_2",
            subject = "Data Structures (GATE CS)",
            yearTag = "DhiTechne Original Drill",
            marks = 1,
            prompt = "Which structure gives amortized O(1) enqueue and dequeue?",
            options = listOf("Stack only", "Queue using two stacks", "Sorted array", "Binary heap"),
            correctIndex = 1,
            explanation = "Each element moves between the two stacks at most once, so operations are amortized O(1)."
        ),
        GateQuestion(
            id = "gate_extra_3",
            subject = "Operating Systems (GATE CS)",
            yearTag = "DhiTechne Original Drill",
            marks = 2,
            prompt = "A system has 3 processes each needing at most 2 units of a resource. Minimum total units that guarantee no deadlock is:",
            options = listOf("3", "4", "5", "6"),
            correctIndex = 1,
            explanation = "With 4 units, by pigeonhole at least one process can get 2 units and finish; 3 units can leave each holding 1."
        ),
        GateQuestion(
            id = "gate_extra_4",
            subject = "DBMS & SQL (GATE CS/DA)",
            yearTag = "DhiTechne Original Drill",
            marks = 1,
            prompt = "In SQL, which clause filters groups after GROUP BY?",
            options = listOf("WHERE", "HAVING", "ORDER BY", "LIMIT"),
            correctIndex = 1,
            explanation = "HAVING filters aggregated groups; WHERE filters rows before grouping."
        ),
        GateQuestion(
            id = "gate_extra_5",
            subject = "Computer Networks (GATE CS)",
            yearTag = "DhiTechne Original Drill",
            marks = 2,
            prompt = "A link has bandwidth 20 Mbps and propagation delay 10 ms. Bandwidth-delay product is:",
            options = listOf("20 kbit", "200 kbit", "2 Mbit", "200 Mbit"),
            correctIndex = 1,
            explanation = "20 x 10^6 bits/s x 0.01 s = 200,000 bits = 200 kbit."
        ),
        GateQuestion(
            id = "gate_extra_6",
            subject = "Theory of Computation (GATE CS)",
            yearTag = "DhiTechne Original Drill",
            marks = 1,
            prompt = "Which language is context-free but not regular?",
            options = listOf("a^n b^n for n>=0", "All strings over {a,b}", "Strings with even length", "Strings ending with a"),
            correctIndex = 0,
            explanation = "a^n b^n needs counting memory, a pushdown automaton can do it, a finite automaton cannot."
        ),
        GateQuestion(
            id = "gate_extra_7",
            subject = "Linear Algebra (GATE DA)",
            yearTag = "DhiTechne Original Drill",
            marks = 2,
            prompt = "If A is invertible, rank(A) for an n x n matrix is:",
            options = listOf("0", "1", "n-1", "n"),
            correctIndex = 3,
            explanation = "An invertible n x n matrix has full rank n."
        ),
        GateQuestion(
            id = "gate_extra_8",
            subject = "Probability & Statistics (GATE DA)",
            yearTag = "DhiTechne Original Drill",
            marks = 2,
            prompt = "If X and Y are independent with Var(X)=4 and Var(Y)=9, Var(X-Y) is:",
            options = listOf("5", "13", "1", "36"),
            correctIndex = 1,
            explanation = "For independent variables variances add even for difference: 4+9=13."
        ),
        GateQuestion(
            id = "gate_extra_9",
            subject = "Machine Learning (GATE DA)",
            yearTag = "DhiTechne Original Drill",
            marks = 1,
            prompt = "Which metric is best when false negatives are very costly in screening?",
            options = listOf("Precision", "Recall", "Accuracy only", "Specificity only"),
            correctIndex = 1,
            explanation = "Recall measures how many actual positives are caught, so high recall reduces missed cases."
        ),
        GateQuestion(
            id = "gate_extra_10",
            subject = "Machine Learning (GATE DA)",
            yearTag = "DhiTechne Original Drill",
            marks = 2,
            prompt = "L1 regularization mainly encourages:",
            options = listOf("Dense weights", "Sparse weights", "Larger learning rate", "No bias term"),
            correctIndex = 1,
            explanation = "L1 penalty pushes many coefficients exactly to zero, giving sparsity."
        ),
        GateQuestion(
            id = "gate_extra_11",
            subject = "Calculus & Optimization (GATE DA)",
            yearTag = "DhiTechne Original Drill",
            marks = 2,
            prompt = "Gradient descent on f(x)=x^2 from x=3 with learning rate 0.1 gives next x:",
            options = listOf("2.4", "2.7", "3.6", "0.6"),
            correctIndex = 0,
            explanation = "f'(3)=6, so x=3-0.1x6=2.4."
        ),
        GateQuestion(
            id = "gate_extra_12",
            subject = "Discrete Mathematics (GATE CS)",
            yearTag = "DhiTechne Original Drill",
            marks = 1,
            prompt = "Number of edges in a tree with 15 vertices is:",
            options = listOf("14", "15", "16", "105"),
            correctIndex = 0,
            explanation = "A tree on n vertices has n-1 edges."
        ),
        GateQuestion(
            id = "gate_extra_13",
            subject = "Computer Organization (GATE CS)",
            yearTag = "DhiTechne Original Drill",
            marks = 2,
            prompt = "A cache has hit time 1 ns, miss penalty 100 ns, miss rate 2%. Average access time is about:",
            options = listOf("1 ns", "3 ns", "21 ns", "100 ns"),
            correctIndex = 1,
            explanation = "AMAT = 1 + 0.02 x 100 = 3 ns."
        ),
        GateQuestion(
            id = "gate_extra_14",
            subject = "Compiler Design (GATE CS)",
            yearTag = "DhiTechne Original Drill",
            marks = 1,
            prompt = "Which grammar class is parsed by LR parsers most generally?",
            options = listOf("Regular only", "Context-free deterministic", "Unrestricted", "Context-sensitive only"),
            correctIndex = 1,
            explanation = "LR parsers handle deterministic context-free grammars."
        ),
        GateQuestion(
            id = "gate_extra_15",
            subject = "Artificial Intelligence (GATE DA)",
            yearTag = "DhiTechne Original Drill",
            marks = 1,
            prompt = "In minimax, MAX node chooses:",
            options = listOf("Minimum child value", "Maximum child value", "Average child value", "Random child"),
            correctIndex = 1,
            explanation = "MAX picks the move with maximum utility assuming optimal opponent."
        ),
        GateQuestion(
            id = "gate_extra_16",
            subject = "Data Structures (GATE CS)",
            yearTag = "DhiTechne Original Drill",
            marks = 2,
            prompt = "Building a binary heap bottom-up is O(n) because:",
            options = listOf("Every node is leaf", "Most nodes are near leaves with small height", "Sorting is O(n)", "Heap height is constant"),
            correctIndex = 1,
            explanation = "Most nodes sit near bottom, so total heapify work sums to O(n)."
        ),
        GateQuestion(
            id = "gate_extra_17",
            subject = "Operating Systems (GATE CS)",
            yearTag = "DhiTechne Original Drill",
            marks = 1,
            prompt = "Thrashing mainly happens when:",
            options = listOf("CPU is idle", "Working set exceeds available frames", "Disk is empty", "Only one process runs"),
            correctIndex = 1,
            explanation = "Too many page faults from insufficient frames cause thrashing."
        ),
        GateQuestion(
            id = "gate_extra_18",
            subject = "DBMS & SQL (GATE CS/DA)",
            yearTag = "DhiTechne Original Drill",
            marks = 2,
            prompt = "A transaction schedule that is conflict serializable is guaranteed to be:",
            options = listOf("Recoverable always", "Equivalent to some serial schedule", "Deadlock free", "Strict"),
            correctIndex = 1,
            explanation = "Conflict serializability means precedence graph is acyclic and schedule equals a serial order."
        ),
        GateQuestion(
            id = "gate_extra_19",
            subject = "Probability & Statistics (GATE DA)",
            yearTag = "DhiTechne Original Drill",
            marks = 1,
            prompt = "For a fair coin tossed twice, probability of exactly one head is:",
            options = listOf("1/4", "1/2", "3/4", "1"),
            correctIndex = 1,
            explanation = "Outcomes HT and TH out of 4 give 2/4 = 1/2."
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
