# Company Question Bank

**176 problems, each listed once**, with the companies that are reported to ask it. Every link opens the problem in this sheet with hints, an approach and a tested Java solution.

!!! quip "Commentary"
    Every company says its interview is unique. Then they all ask Number of Islands. There are a lot of islands out there, apparently.

!!! warning "How this list was made"
    Compiled from public company-tag trackers and candidate reports (2025–2026). Frequencies change every quarter, so treat these as *likely*, not guaranteed. A problem asked at many companies is a safer bet than one company's favorite.

**Pick a company** to see only its problems. 🔥 marks the 50 problems reported most often overall. What each company emphasizes is [at the bottom](#what-each-company-emphasizes). The **Status** column shows ✅ for problems you ticked on their topic page (saved in this browser).

<div class="bank-filter">
<a id="google"></a><a id="meta"></a><a id="amazon"></a><a id="microsoft"></a><a id="apple"></a><a id="bloomberg"></a><a id="uber-airbnb"></a><a id="ai-labs"></a><a id="databricks"></a><a id="replit"></a>
<button type="button" data-co="" class="on">All (176)</button>
<button type="button" data-co="google">Google (40)</button>
<button type="button" data-co="meta">Meta (43)</button>
<button type="button" data-co="amazon">Amazon (45)</button>
<button type="button" data-co="microsoft">Microsoft (37)</button>
<button type="button" data-co="apple">Apple (22)</button>
<button type="button" data-co="bloomberg">Bloomberg (24)</button>
<button type="button" data-co="uber-airbnb">Uber/Airbnb (20)</button>
<button type="button" data-co="ai-labs">AI labs (22)</button>
<button type="button" data-co="databricks">Databricks (44)</button>
<button type="button" data-co="replit">Replit (6)</button>
<label><input type="checkbox" class="bank-hide-done"> Hide done</label>
<span class="bank-count"></span>
</div>

<div class="bank-tier" markdown>

## Most asked: 4 or more companies

If you do nothing else, do these. They come up almost everywhere.

| # | Problem | Difficulty | Pattern | Asked at | Status |
|---|---|---|---|---|---|
| 1 | [Merge Intervals](10-intervals.md#1-merge-intervals) 🔥 | 🟡 Medium | sort by start | <span class="co" data-co="google">Google</span> <span class="co" data-co="meta">Meta</span> <span class="co" data-co="amazon">Amazon</span> <span class="co" data-co="apple">Apple</span> <span class="co" data-co="bloomberg">Bloomberg</span> <span class="co" data-co="uber-airbnb">Uber/Airbnb</span> <span class="co" data-co="databricks">Databricks</span> | <span data-sheet-ref="iv:merge"></span> |
| 2 | [Number of Islands](12-graphs.md#1-number-of-islands) 🔥 | 🟡 Medium | flood fill | <span class="co" data-co="google">Google</span> <span class="co" data-co="meta">Meta</span> <span class="co" data-co="amazon">Amazon</span> <span class="co" data-co="microsoft">Microsoft</span> <span class="co" data-co="apple">Apple</span> <span class="co" data-co="bloomberg">Bloomberg</span> <span class="co" data-co="uber-airbnb">Uber/Airbnb</span> | <span data-sheet-ref="gr:islands"></span> |
| 3 | [LRU Cache](19-design.md#1-lru-cache) 🔥 | 🟡 Medium | HashMap + doubly linked list | <span class="co" data-co="meta">Meta</span> <span class="co" data-co="amazon">Amazon</span> <span class="co" data-co="microsoft">Microsoft</span> <span class="co" data-co="apple">Apple</span> <span class="co" data-co="bloomberg">Bloomberg</span> <span class="co" data-co="uber-airbnb">Uber/Airbnb</span> <span class="co" data-co="ai-labs">AI labs</span> | <span data-sheet-ref="ds:lru-cache"></span> |
| 4 | [Insert Delete GetRandom O(1)](19-design.md#3-insert-delete-getrandom-o1) 🔥 | 🟡 Medium | array + index map, swap-remove | <span class="co" data-co="google">Google</span> <span class="co" data-co="meta">Meta</span> <span class="co" data-co="apple">Apple</span> <span class="co" data-co="bloomberg">Bloomberg</span> <span class="co" data-co="uber-airbnb">Uber/Airbnb</span> <span class="co" data-co="ai-labs">AI labs</span> <span class="co" data-co="databricks">Databricks</span> | <span data-sheet-ref="ds:randomized-set"></span> |
| 5 | [Two Sum](01-arrays-hashing.md#3-two-sum) 🔥 | 🟢 Easy | HashMap complement | <span class="co" data-co="meta">Meta</span> <span class="co" data-co="amazon">Amazon</span> <span class="co" data-co="apple">Apple</span> <span class="co" data-co="bloomberg">Bloomberg</span> <span class="co" data-co="databricks">Databricks</span> | <span data-sheet-ref="ah:two-sum"></span> |
| 6 | [Design Hit Counter](19-design.md#4-design-hit-counter) | 🟡 Medium | circular buckets | <span class="co" data-co="google">Google</span> <span class="co" data-co="apple">Apple</span> <span class="co" data-co="uber-airbnb">Uber/Airbnb</span> <span class="co" data-co="ai-labs">AI labs</span> <span class="co" data-co="databricks">Databricks</span> | <span data-sheet-ref="ds:hit-counter"></span> |
| 7 | [Trapping Rain Water](02-two-pointers.md#9-trapping-rain-water) 🔥 | 🔴 Hard | two pointers with running max | <span class="co" data-co="google">Google</span> <span class="co" data-co="amazon">Amazon</span> <span class="co" data-co="bloomberg">Bloomberg</span> <span class="co" data-co="databricks">Databricks</span> | <span data-sheet-ref="tp:trapping-rain-water"></span> |
| 8 | [Time Based Key-Value Store](06-binary-search.md#7-time-based-key-value-store) 🔥 | 🟡 Medium | TreeMap floor / binary search | <span class="co" data-co="google">Google</span> <span class="co" data-co="uber-airbnb">Uber/Airbnb</span> <span class="co" data-co="ai-labs">AI labs</span> <span class="co" data-co="databricks">Databricks</span> | <span data-sheet-ref="bs:time-kv"></span> |
| 9 | [Merge k Sorted Lists](07-linked-list.md#8-merge-k-sorted-lists) 🔥 | 🔴 Hard | min-heap of heads | <span class="co" data-co="meta">Meta</span> <span class="co" data-co="amazon">Amazon</span> <span class="co" data-co="apple">Apple</span> <span class="co" data-co="ai-labs">AI labs</span> | <span data-sheet-ref="ll:merge-k"></span> |
| 10 | [Find Median from Data Stream](09-heaps.md#6-find-median-from-data-stream) 🔥 | 🔴 Hard | two heaps | <span class="co" data-co="google">Google</span> <span class="co" data-co="amazon">Amazon</span> <span class="co" data-co="bloomberg">Bloomberg</span> <span class="co" data-co="ai-labs">AI labs</span> | <span data-sheet-ref="hp:median-stream"></span> |

</div>

<div class="bank-tier" markdown>

## Asked at 3 companies

Very likely to show up somewhere in your loop.

| # | Problem | Difficulty | Pattern | Asked at | Status |
|---|---|---|---|---|---|
| 11 | [Best Time to Buy and Sell Stock](03-sliding-window.md#1-best-time-to-buy-and-sell-stock) 🔥 | 🟢 Easy | running minimum | <span class="co" data-co="amazon">Amazon</span> <span class="co" data-co="apple">Apple</span> <span class="co" data-co="bloomberg">Bloomberg</span> | <span data-sheet-ref="sw:best-time-stock"></span> |
| 12 | [Longest Substring Without Repeating Characters](03-sliding-window.md#2-longest-substring-without-repeating-characters) 🔥 | 🟡 Medium | variable window + last index | <span class="co" data-co="google">Google</span> <span class="co" data-co="amazon">Amazon</span> <span class="co" data-co="apple">Apple</span> | <span data-sheet-ref="sw:longest-no-repeat"></span> |
| 13 | [Sliding Window Maximum](03-sliding-window.md#7-sliding-window-maximum) 🔥 | 🔴 Hard | monotonic deque | <span class="co" data-co="google">Google</span> <span class="co" data-co="amazon">Amazon</span> <span class="co" data-co="databricks">Databricks</span> | <span data-sheet-ref="sw:window-max"></span> |
| 14 | [Valid Parentheses](05-stack.md#1-valid-parentheses) 🔥 | 🟢 Easy | matching stack | <span class="co" data-co="amazon">Amazon</span> <span class="co" data-co="apple">Apple</span> <span class="co" data-co="bloomberg">Bloomberg</span> | <span data-sheet-ref="st:valid-parentheses"></span> |
| 15 | [Decode String](05-stack.md#6-decode-string) 🔥 | 🟡 Medium | stack of contexts | <span class="co" data-co="google">Google</span> <span class="co" data-co="amazon">Amazon</span> <span class="co" data-co="bloomberg">Bloomberg</span> | <span data-sheet-ref="st:decode-string"></span> |
| 16 | [Add Two Numbers](07-linked-list.md#6-add-two-numbers) 🔥 | 🟡 Medium | digit-by-digit with carry | <span class="co" data-co="amazon">Amazon</span> <span class="co" data-co="microsoft">Microsoft</span> <span class="co" data-co="bloomberg">Bloomberg</span> | <span data-sheet-ref="ll:add-two-numbers"></span> |
| 17 | [Copy List with Random Pointer](07-linked-list.md#7-copy-list-with-random-pointer) 🔥 | 🟡 Medium | old → new map | <span class="co" data-co="meta">Meta</span> <span class="co" data-co="amazon">Amazon</span> <span class="co" data-co="microsoft">Microsoft</span> | <span data-sheet-ref="ll:copy-random"></span> |
| 18 | [Lowest Common Ancestor of a Binary Tree](08-trees.md#13-lowest-common-ancestor-of-a-binary-tree) 🔥 | 🟡 Medium | bottom-up search | <span class="co" data-co="meta">Meta</span> <span class="co" data-co="amazon">Amazon</span> <span class="co" data-co="microsoft">Microsoft</span> | <span data-sheet-ref="tr:lca"></span> |
| 19 | [Kth Largest Element in an Array](09-heaps.md#4-kth-largest-element-in-an-array) 🔥 | 🟡 Medium | quickselect | <span class="co" data-co="meta">Meta</span> <span class="co" data-co="amazon">Amazon</span> <span class="co" data-co="apple">Apple</span> | <span data-sheet-ref="hp:kth-largest-array"></span> |
| 20 | [Meeting Rooms II](10-intervals.md#5-meeting-rooms-ii) 🔥 | 🟡 Medium | sweep line / heap of ends | <span class="co" data-co="amazon">Amazon</span> <span class="co" data-co="bloomberg">Bloomberg</span> <span class="co" data-co="uber-airbnb">Uber/Airbnb</span> | <span data-sheet-ref="iv:meeting-rooms-ii"></span> |
| 21 | [Course Schedule](12-graphs.md#7-course-schedule) 🔥 | 🟡 Medium | cycle detection (Kahn) | <span class="co" data-co="amazon">Amazon</span> <span class="co" data-co="microsoft">Microsoft</span> <span class="co" data-co="uber-airbnb">Uber/Airbnb</span> | <span data-sheet-ref="gr:course-schedule"></span> |
| 22 | [Word Ladder](12-graphs.md#12-word-ladder) 🔥 | 🔴 Hard | implicit graph BFS | <span class="co" data-co="google">Google</span> <span class="co" data-co="amazon">Amazon</span> <span class="co" data-co="uber-airbnb">Uber/Airbnb</span> | <span data-sheet-ref="gr:word-ladder"></span> |
| 23 | [Spiral Matrix](18-bits-math.md#9-spiral-matrix) 🔥 | 🟡 Medium | shrinking boundaries | <span class="co" data-co="amazon">Amazon</span> <span class="co" data-co="microsoft">Microsoft</span> <span class="co" data-co="apple">Apple</span> | <span data-sheet-ref="bm:spiral-matrix"></span> |
| 24 | [Basic Calculator](05-stack.md#18-basic-calculator) | 🔴 Hard | stack of (result, sign) | <span class="co" data-co="meta">Meta</span> <span class="co" data-co="uber-airbnb">Uber/Airbnb</span> <span class="co" data-co="ai-labs">AI labs</span> | <span data-sheet-ref="st:basic-calculator"></span> |
| 25 | [Shortest Path in Binary Matrix](12-graphs.md#11-shortest-path-in-binary-matrix) | 🟡 Medium | BFS, 8 directions | <span class="co" data-co="meta">Meta</span> <span class="co" data-co="amazon">Amazon</span> <span class="co" data-co="databricks">Databricks</span> | <span data-sheet-ref="gr:shortest-path-binary"></span> |
| 26 | [Snapshot Array](19-design.md#5-snapshot-array) | 🟡 Medium | per-index history + floor lookup | <span class="co" data-co="google">Google</span> <span class="co" data-co="ai-labs">AI labs</span> <span class="co" data-co="databricks">Databricks</span> | <span data-sheet-ref="ds:snapshot-array"></span> |
| 27 | [Text Justification](20-strings.md#9-text-justification) | 🔴 Hard | greedy lines + careful spacing | <span class="co" data-co="google">Google</span> <span class="co" data-co="uber-airbnb">Uber/Airbnb</span> <span class="co" data-co="ai-labs">AI labs</span> | <span data-sheet-ref="sg:text-justification"></span> |

</div>

<div class="bank-tier" markdown>

## Asked at 2 companies

Common, but more tied to particular companies.

| # | Problem | Difficulty | Pattern | Asked at | Status |
|---|---|---|---|---|---|
| 28 | [Group Anagrams](01-arrays-hashing.md#4-group-anagrams) 🔥 | 🟡 Medium | canonical key | <span class="co" data-co="amazon">Amazon</span> <span class="co" data-co="apple">Apple</span> | <span data-sheet-ref="ah:group-anagrams"></span> |
| 29 | [Top K Frequent Elements](01-arrays-hashing.md#5-top-k-frequent-elements) 🔥 | 🟡 Medium | bucket sort | <span class="co" data-co="meta">Meta</span> <span class="co" data-co="amazon">Amazon</span> | <span data-sheet-ref="ah:top-k-frequent"></span> |
| 30 | [Product of Array Except Self](01-arrays-hashing.md#6-product-of-array-except-self) 🔥 | 🟡 Medium | prefix × suffix | <span class="co" data-co="amazon">Amazon</span> <span class="co" data-co="apple">Apple</span> | <span data-sheet-ref="ah:product-except-self"></span> |
| 31 | [3Sum](02-two-pointers.md#3-3sum) 🔥 | 🟡 Medium | sort + fix one + two pointers | <span class="co" data-co="meta">Meta</span> <span class="co" data-co="amazon">Amazon</span> | <span data-sheet-ref="tp:3sum"></span> |
| 32 | [Container With Most Water](02-two-pointers.md#4-container-with-most-water) 🔥 | 🟡 Medium | greedy squeeze | <span class="co" data-co="amazon">Amazon</span> <span class="co" data-co="apple">Apple</span> | <span data-sheet-ref="tp:container-water"></span> |
| 33 | [Next Permutation](02-two-pointers.md#8-next-permutation) 🔥 | 🟡 Medium | scan from right + reverse | <span class="co" data-co="google">Google</span> <span class="co" data-co="meta">Meta</span> | <span data-sheet-ref="tp:next-permutation"></span> |
| 34 | [Minimum Window Substring](03-sliding-window.md#6-minimum-window-substring) 🔥 | 🔴 Hard | shortest valid window | <span class="co" data-co="google">Google</span> <span class="co" data-co="meta">Meta</span> | <span data-sheet-ref="sw:min-window"></span> |
| 35 | [Asteroid Collision](05-stack.md#7-asteroid-collision) 🔥 | 🟡 Medium | simulation stack | <span class="co" data-co="amazon">Amazon</span> <span class="co" data-co="bloomberg">Bloomberg</span> | <span data-sheet-ref="st:asteroid-collision"></span> |
| 36 | [Search in Rotated Sorted Array](06-binary-search.md#5-search-in-rotated-sorted-array) 🔥 | 🟡 Medium | which half is sorted? | <span class="co" data-co="microsoft">Microsoft</span> <span class="co" data-co="apple">Apple</span> | <span data-sheet-ref="bs:search-rotated"></span> |
| 37 | [Median of Two Sorted Arrays](06-binary-search.md#9-median-of-two-sorted-arrays) 🔥 | 🔴 Hard | binary search a partition | <span class="co" data-co="google">Google</span> <span class="co" data-co="microsoft">Microsoft</span> | <span data-sheet-ref="bs:median-two-arrays"></span> |
| 38 | [Reverse Linked List](07-linked-list.md#1-reverse-linked-list) 🔥 | 🟢 Easy | in-place reversal | <span class="co" data-co="microsoft">Microsoft</span> <span class="co" data-co="apple">Apple</span> | <span data-sheet-ref="ll:reverse"></span> |
| 39 | [Binary Tree Level Order Traversal](08-trees.md#7-binary-tree-level-order-traversal) 🔥 | 🟡 Medium | BFS by level | <span class="co" data-co="amazon">Amazon</span> <span class="co" data-co="microsoft">Microsoft</span> | <span data-sheet-ref="tr:level-order"></span> |
| 40 | [Serialize and Deserialize Binary Tree](08-trees.md#17-serialize-and-deserialize-binary-tree) 🔥 | 🔴 Hard | preorder with null markers | <span class="co" data-co="amazon">Amazon</span> <span class="co" data-co="microsoft">Microsoft</span> | <span data-sheet-ref="tr:serialize"></span> |
| 41 | [Clone Graph](12-graphs.md#3-clone-graph) 🔥 | 🟡 Medium | DFS + old→new map | <span class="co" data-co="meta">Meta</span> <span class="co" data-co="microsoft">Microsoft</span> | <span data-sheet-ref="gr:clone-graph"></span> |
| 42 | [Rotting Oranges](12-graphs.md#4-rotting-oranges) 🔥 | 🟡 Medium | multi-source BFS | <span class="co" data-co="amazon">Amazon</span> <span class="co" data-co="databricks">Databricks</span> | <span data-sheet-ref="gr:rotting-oranges"></span> |
| 43 | [Alien Dictionary](13-advanced-graphs.md#7-alien-dictionary) 🔥 | 🔴 Hard | build graph + topological sort | <span class="co" data-co="google">Google</span> <span class="co" data-co="uber-airbnb">Uber/Airbnb</span> | <span data-sheet-ref="ag:alien-dictionary"></span> |
| 44 | [Word Break](14-dp-1d.md#8-word-break) 🔥 | 🟡 Medium | prefix reachable | <span class="co" data-co="amazon">Amazon</span> <span class="co" data-co="apple">Apple</span> | <span data-sheet-ref="d1:word-break"></span> |
| 45 | [Longest Palindromic Substring](14-dp-1d.md#11-longest-palindromic-substring) 🔥 | 🟡 Medium | expand around center | <span class="co" data-co="amazon">Amazon</span> <span class="co" data-co="microsoft">Microsoft</span> | <span data-sheet-ref="d1:longest-palindromic-substring"></span> |
| 46 | [Edit Distance](15-dp-2d.md#7-edit-distance) 🔥 | 🟡 Medium | insert / delete / replace | <span class="co" data-co="google">Google</span> <span class="co" data-co="microsoft">Microsoft</span> | <span data-sheet-ref="d2:edit-distance"></span> |
| 47 | [Jump Game](16-greedy.md#2-jump-game) 🔥 | 🟡 Medium | farthest reach | <span class="co" data-co="amazon">Amazon</span> <span class="co" data-co="bloomberg">Bloomberg</span> | <span data-sheet-ref="gd:jump-game"></span> |
| 48 | [Rotate Image](18-bits-math.md#8-rotate-image) 🔥 | 🟡 Medium | transpose + reverse rows | <span class="co" data-co="microsoft">Microsoft</span> <span class="co" data-co="apple">Apple</span> | <span data-sheet-ref="bm:rotate-image"></span> |
| 49 | [First Missing Positive](01-arrays-hashing.md#11-first-missing-positive) | 🔴 Hard | index as hash (cyclic sort) | <span class="co" data-co="microsoft">Microsoft</span> <span class="co" data-co="databricks">Databricks</span> | <span data-sheet-ref="ah:first-missing-positive"></span> |
| 50 | [Random Pick with Weight](04-prefix-sums.md#5-random-pick-with-weight) | 🟡 Medium | prefix + binary search | <span class="co" data-co="google">Google</span> <span class="co" data-co="meta">Meta</span> | <span data-sheet-ref="ps:random-pick-weight"></span> |
| 51 | [Min Stack](05-stack.md#2-min-stack) | 🟡 Medium | store state with each element | <span class="co" data-co="microsoft">Microsoft</span> <span class="co" data-co="bloomberg">Bloomberg</span> | <span data-sheet-ref="st:min-stack"></span> |
| 52 | [Basic Calculator II](05-stack.md#9-basic-calculator-ii) | 🟡 Medium | precedence with a stack | <span class="co" data-co="meta">Meta</span> <span class="co" data-co="bloomberg">Bloomberg</span> | <span data-sheet-ref="st:basic-calculator-ii"></span> |
| 53 | [Simplify Path](05-stack.md#15-simplify-path) | 🟡 Medium | stack of directory names | <span class="co" data-co="meta">Meta</span> <span class="co" data-co="bloomberg">Bloomberg</span> | <span data-sheet-ref="st:simplify-path"></span> |
| 54 | [Find Peak Element](06-binary-search.md#6-find-peak-element) | 🟡 Medium | binary search on slope | <span class="co" data-co="meta">Meta</span> <span class="co" data-co="microsoft">Microsoft</span> | <span data-sheet-ref="bs:find-peak"></span> |
| 55 | [Binary Tree Vertical Order Traversal](08-trees.md#14-binary-tree-vertical-order-traversal) | 🟡 Medium | BFS + column index | <span class="co" data-co="meta">Meta</span> <span class="co" data-co="databricks">Databricks</span> | <span data-sheet-ref="tr:vertical-order"></span> |
| 56 | [All Nodes Distance K in Binary Tree](08-trees.md#24-all-nodes-distance-k-in-binary-tree) | 🟡 Medium | tree → graph, then BFS | <span class="co" data-co="meta">Meta</span> <span class="co" data-co="amazon">Amazon</span> | <span data-sheet-ref="tr:distance-k"></span> |
| 57 | [K Closest Points to Origin](09-heaps.md#3-k-closest-points-to-origin) | 🟡 Medium | max-heap of size k | <span class="co" data-co="meta">Meta</span> <span class="co" data-co="amazon">Amazon</span> | <span data-sheet-ref="hp:k-closest"></span> |
| 58 | [Task Scheduler](09-heaps.md#5-task-scheduler) | 🟡 Medium | counting / greedy | <span class="co" data-co="amazon">Amazon</span> <span class="co" data-co="ai-labs">AI labs</span> | <span data-sheet-ref="hp:task-scheduler"></span> |
| 59 | [Top K Frequent Words](09-heaps.md#7-top-k-frequent-words) | 🟡 Medium | size-k heap with a tie-break | <span class="co" data-co="amazon">Amazon</span> <span class="co" data-co="ai-labs">AI labs</span> | <span data-sheet-ref="hp:top-k-frequent-words"></span> |
| 60 | [Single-Threaded CPU](09-heaps.md#10-single-threaded-cpu) | 🟡 Medium | event simulation with two orders | <span class="co" data-co="amazon">Amazon</span> <span class="co" data-co="ai-labs">AI labs</span> | <span data-sheet-ref="hp:single-threaded-cpu"></span> |
| 61 | [Course Schedule II](12-graphs.md#8-course-schedule-ii) | 🟡 Medium | topological order | <span class="co" data-co="google">Google</span> <span class="co" data-co="ai-labs">AI labs</span> | <span data-sheet-ref="gr:course-schedule-ii"></span> |
| 62 | [Evaluate Division](12-graphs.md#18-evaluate-division) | 🟡 Medium | weighted graph search | <span class="co" data-co="google">Google</span> <span class="co" data-co="uber-airbnb">Uber/Airbnb</span> | <span data-sheet-ref="gr:evaluate-division"></span> |
| 63 | [Network Delay Time](13-advanced-graphs.md#1-network-delay-time) | 🟡 Medium | Dijkstra | <span class="co" data-co="google">Google</span> <span class="co" data-co="uber-airbnb">Uber/Airbnb</span> | <span data-sheet-ref="ag:network-delay"></span> |
| 64 | [Cheapest Flights Within K Stops](13-advanced-graphs.md#3-cheapest-flights-within-k-stops) | 🟡 Medium | Bellman-Ford, k+1 rounds | <span class="co" data-co="google">Google</span> <span class="co" data-co="uber-airbnb">Uber/Airbnb</span> | <span data-sheet-ref="ag:cheapest-flights"></span> |
| 65 | [Accounts Merge](13-advanced-graphs.md#6-accounts-merge) | 🟡 Medium | Union-Find on emails | <span class="co" data-co="meta">Meta</span> <span class="co" data-co="ai-labs">AI labs</span> | <span data-sheet-ref="ag:accounts-merge"></span> |
| 66 | [Path With Minimum Effort](13-advanced-graphs.md#8-path-with-minimum-effort) | 🟡 Medium | Dijkstra with max instead of sum | <span class="co" data-co="google">Google</span> <span class="co" data-co="uber-airbnb">Uber/Airbnb</span> | <span data-sheet-ref="ag:path-minimum-effort"></span> |
| 67 | [Bus Routes](13-advanced-graphs.md#10-bus-routes) | 🔴 Hard | BFS over routes, not stops | <span class="co" data-co="google">Google</span> <span class="co" data-co="uber-airbnb">Uber/Airbnb</span> | <span data-sheet-ref="ag:bus-routes"></span> |
| 68 | [Reconstruct Itinerary](13-advanced-graphs.md#11-reconstruct-itinerary) | 🔴 Hard | Eulerian path (Hierholzer) | <span class="co" data-co="google">Google</span> <span class="co" data-co="uber-airbnb">Uber/Airbnb</span> | <span data-sheet-ref="ag:reconstruct-itinerary"></span> |
| 69 | [Word Search II](17-tries.md#3-word-search-ii) | 🔴 Hard | trie-guided grid DFS | <span class="co" data-co="google">Google</span> <span class="co" data-co="ai-labs">AI labs</span> | <span data-sheet-ref="tt:word-search-ii"></span> |
| 70 | [Game of Life](18-bits-math.md#17-game-of-life) | 🟡 Medium | in-place with 2-bit states | <span class="co" data-co="google">Google</span> <span class="co" data-co="microsoft">Microsoft</span> | <span data-sheet-ref="bm:game-of-life"></span> |
| 71 | [Flatten Nested List Iterator](19-design.md#6-flatten-nested-list-iterator) | 🟡 Medium | lazy iterator with a stack | <span class="co" data-co="meta">Meta</span> <span class="co" data-co="ai-labs">AI labs</span> | <span data-sheet-ref="ds:nested-iterator"></span> |
| 72 | [Design Circular Queue](19-design.md#8-design-circular-queue) | 🟡 Medium | ring buffer | <span class="co" data-co="apple">Apple</span> <span class="co" data-co="ai-labs">AI labs</span> | <span data-sheet-ref="ds:circular-queue"></span> |
| 73 | [Logger Rate Limiter](19-design.md#9-logger-rate-limiter) | 🟢 Easy | last-allowed timestamp | <span class="co" data-co="google">Google</span> <span class="co" data-co="ai-labs">AI labs</span> | <span data-sheet-ref="ds:logger-rate-limiter"></span> |
| 74 | [Design Underground System](19-design.md#11-design-underground-system) | 🟡 Medium | two maps | <span class="co" data-co="amazon">Amazon</span> <span class="co" data-co="bloomberg">Bloomberg</span> | <span data-sheet-ref="ds:underground-system"></span> |
| 75 | [Design Tic-Tac-Toe](19-design.md#12-design-tic-tac-toe) | 🟡 Medium | running line sums | <span class="co" data-co="microsoft">Microsoft</span> <span class="co" data-co="databricks">Databricks</span> | <span data-sheet-ref="ds:tic-tac-toe"></span> |
| 76 | [Design In-Memory File System](19-design.md#14-design-in-memory-file-system) | 🔴 Hard | trie of path parts | <span class="co" data-co="microsoft">Microsoft</span> <span class="co" data-co="ai-labs">AI labs</span> | <span data-sheet-ref="ds:in-memory-file-system"></span> |

</div>

!!! quip "Meanwhile"
    Company-specific favorites: like inside jokes, but with hidden test cases.

<div class="bank-tier" markdown>

## Company-specific: 1 company

Favorites of one company. Do these when you're targeting that company.

| # | Problem | Difficulty | Pattern | Asked at | Status |
|---|---|---|---|---|---|
| 77 | [Subarray Sum Equals K](04-prefix-sums.md#2-subarray-sum-equals-k) 🔥 | 🟡 Medium | prefix + count map | <span class="co" data-co="meta">Meta</span> | <span data-sheet-ref="ps:subarray-sum-k"></span> |
| 78 | [Daily Temperatures](05-stack.md#4-daily-temperatures) 🔥 | 🟡 Medium | monotonic stack: next greater | <span class="co" data-co="bloomberg">Bloomberg</span> | <span data-sheet-ref="st:daily-temperatures"></span> |
| 79 | [Merge Two Sorted Lists](07-linked-list.md#2-merge-two-sorted-lists) 🔥 | 🟢 Easy | dummy head | <span class="co" data-co="microsoft">Microsoft</span> | <span data-sheet-ref="ll:merge-two"></span> |
| 80 | [Validate Binary Search Tree](08-trees.md#10-validate-binary-search-tree) 🔥 | 🟡 Medium | top-down range | <span class="co" data-co="microsoft">Microsoft</span> | <span data-sheet-ref="tr:validate-bst"></span> |
| 81 | [Generate Parentheses](11-backtracking.md#7-generate-parentheses) 🔥 | 🟡 Medium | constrained choices | <span class="co" data-co="microsoft">Microsoft</span> | <span data-sheet-ref="bt:generate-parentheses"></span> |
| 82 | [Coin Change](14-dp-1d.md#6-coin-change) 🔥 | 🟡 Medium | unbounded knapsack (min) | <span class="co" data-co="amazon">Amazon</span> | <span data-sheet-ref="d1:coin-change"></span> |
| 83 | [Maximum Subarray](16-greedy.md#1-maximum-subarray) 🔥 | 🟡 Medium | Kadane | <span class="co" data-co="apple">Apple</span> | <span data-sheet-ref="gd:max-subarray"></span> |
| 84 | [Custom Sort String](01-arrays-hashing.md#18-custom-sort-string) | 🟡 Medium | counting sort | <span class="co" data-co="meta">Meta</span> | <span data-sheet-ref="ah:custom-sort-string"></span> |
| 85 | [Dot Product of Two Sparse Vectors](01-arrays-hashing.md#19-dot-product-of-two-sparse-vectors) | 🟡 Medium | store non-zeros only | <span class="co" data-co="meta">Meta</span> | <span data-sheet-ref="ah:sparse-vector-dot"></span> |
| 86 | [Valid Palindrome](02-two-pointers.md#1-valid-palindrome) | 🟢 Easy | converging pointers | <span class="co" data-co="meta">Meta</span> | <span data-sheet-ref="tp:valid-palindrome"></span> |
| 87 | [Valid Palindrome II](02-two-pointers.md#7-valid-palindrome-ii) | 🟢 Easy | two pointers + one skip | <span class="co" data-co="meta">Meta</span> | <span data-sheet-ref="tp:valid-palindrome-ii"></span> |
| 88 | [Valid Word Abbreviation](02-two-pointers.md#13-valid-word-abbreviation) | 🟢 Easy | two pointers + parsing | <span class="co" data-co="meta">Meta</span> | <span data-sheet-ref="tp:valid-word-abbreviation"></span> |
| 89 | [Permutation in String](03-sliding-window.md#4-permutation-in-string) | 🟡 Medium | fixed-size window | <span class="co" data-co="databricks">Databricks</span> | <span data-sheet-ref="sw:permutation-in-string"></span> |
| 90 | [Max Consecutive Ones III](03-sliding-window.md#5-max-consecutive-ones-iii) | 🟡 Medium | window with ≤ k bad items | <span class="co" data-co="google">Google</span> | <span data-sheet-ref="sw:max-ones-iii"></span> |
| 91 | [Find All Anagrams in a String](03-sliding-window.md#10-find-all-anagrams-in-a-string) | 🟡 Medium | fixed window + counts | <span class="co" data-co="databricks">Databricks</span> | <span data-sheet-ref="sw:find-all-anagrams"></span> |
| 92 | [Continuous Subarray Sum](04-prefix-sums.md#3-continuous-subarray-sum) | 🟡 Medium | prefix mod k | <span class="co" data-co="meta">Meta</span> | <span data-sheet-ref="ps:continuous-subarray-sum"></span> |
| 93 | [Range Sum Query 2D – Immutable](04-prefix-sums.md#6-range-sum-query-2d-immutable) | 🟡 Medium | 2D prefix / inclusion-exclusion | <span class="co" data-co="google">Google</span> | <span data-sheet-ref="ps:range-sum-2d"></span> |
| 94 | [Minimum Remove to Make Valid Parentheses](05-stack.md#8-minimum-remove-to-make-valid-parentheses) | 🟡 Medium | index stack | <span class="co" data-co="meta">Meta</span> | <span data-sheet-ref="st:min-remove-parens"></span> |
| 95 | [Online Stock Span](05-stack.md#13-online-stock-span) | 🟡 Medium | stack of (price, span) | <span class="co" data-co="bloomberg">Bloomberg</span> | <span data-sheet-ref="st:online-stock-span"></span> |
| 96 | [Remove K Digits](05-stack.md#14-remove-k-digits) | 🟡 Medium | greedy monotonic stack | <span class="co" data-co="bloomberg">Bloomberg</span> | <span data-sheet-ref="st:remove-k-digits"></span> |
| 97 | [Exclusive Time of Functions](05-stack.md#16-exclusive-time-of-functions) | 🟡 Medium | call stack simulation | <span class="co" data-co="meta">Meta</span> | <span data-sheet-ref="st:exclusive-time"></span> |
| 98 | [Split Array Largest Sum](06-binary-search.md#8-split-array-largest-sum) | 🔴 Hard | minimize the max | <span class="co" data-co="google">Google</span> | <span data-sheet-ref="bs:split-array"></span> |
| 99 | [Find First and Last Position of Element in Sorted Array](06-binary-search.md#11-find-first-and-last-position-of-element-in-sorted-array) | 🟡 Medium | two lower bounds | <span class="co" data-co="meta">Meta</span> | <span data-sheet-ref="bs:first-last-position"></span> |
| 100 | [Find K Closest Elements](06-binary-search.md#14-find-k-closest-elements) | 🟡 Medium | binary search the window start | <span class="co" data-co="google">Google</span> | <span data-sheet-ref="bs:k-closest-elements"></span> |
| 101 | [Kth Smallest Element in a Sorted Matrix](06-binary-search.md#15-kth-smallest-element-in-a-sorted-matrix) | 🟡 Medium | binary search on value | <span class="co" data-co="google">Google</span> | <span data-sheet-ref="bs:kth-smallest-matrix"></span> |
| 102 | [Reverse Nodes in k-Group](07-linked-list.md#9-reverse-nodes-in-k-group) | 🔴 Hard | reverse segments | <span class="co" data-co="microsoft">Microsoft</span> | <span data-sheet-ref="ll:reverse-k-group"></span> |
| 103 | [Palindrome Linked List](07-linked-list.md#11-palindrome-linked-list) | 🟢 Easy | middle + reverse | <span class="co" data-co="microsoft">Microsoft</span> | <span data-sheet-ref="ll:palindrome-list"></span> |
| 104 | [Intersection of Two Linked Lists](07-linked-list.md#12-intersection-of-two-linked-lists) | 🟢 Easy | switch heads | <span class="co" data-co="microsoft">Microsoft</span> | <span data-sheet-ref="ll:intersection-two-lists"></span> |
| 105 | [Diameter of Binary Tree](08-trees.md#5-diameter-of-binary-tree) | 🟢 Easy | return one thing, record another | <span class="co" data-co="meta">Meta</span> | <span data-sheet-ref="tr:diameter"></span> |
| 106 | [Binary Tree Right Side View](08-trees.md#8-binary-tree-right-side-view) | 🟡 Medium | last node per level | <span class="co" data-co="meta">Meta</span> | <span data-sheet-ref="tr:right-side-view"></span> |
| 107 | [Range Sum of BST](08-trees.md#20-range-sum-of-bst) | 🟢 Easy | prune with BST order | <span class="co" data-co="meta">Meta</span> | <span data-sheet-ref="tr:range-sum-bst"></span> |
| 108 | [Binary Tree Zigzag Level Order Traversal](08-trees.md#21-binary-tree-zigzag-level-order-traversal) | 🟡 Medium | BFS + alternate direction | <span class="co" data-co="amazon">Amazon</span> | <span data-sheet-ref="tr:zigzag-level-order"></span> |
| 109 | [Flatten Binary Tree to Linked List](08-trees.md#25-flatten-binary-tree-to-linked-list) | 🟡 Medium | Morris-style rewiring | <span class="co" data-co="databricks">Databricks</span> | <span data-sheet-ref="tr:flatten-tree"></span> |
| 110 | [Binary Search Tree Iterator](08-trees.md#27-binary-search-tree-iterator) | 🟡 Medium | controlled inorder | <span class="co" data-co="ai-labs">AI labs</span> | <span data-sheet-ref="tr:bst-iterator"></span> |
| 111 | [Reorganize String](09-heaps.md#8-reorganize-string) | 🟡 Medium |  | <span class="co" data-co="amazon">Amazon</span> | <span data-sheet-ref="hp:reorganize-string"></span> |
| 112 | [Interval List Intersections](10-intervals.md#7-interval-list-intersections) | 🟡 Medium | two pointers over two lists | <span class="co" data-co="meta">Meta</span> | <span data-sheet-ref="iv:interval-intersections"></span> |
| 113 | [My Calendar I](10-intervals.md#9-my-calendar-i) | 🟡 Medium | TreeMap floor / ceiling | <span class="co" data-co="uber-airbnb">Uber/Airbnb</span> | <span data-sheet-ref="iv:my-calendar-i"></span> |
| 114 | [Employee Free Time](10-intervals.md#10-employee-free-time) | 🔴 Hard | merge all, then find gaps | <span class="co" data-co="uber-airbnb">Uber/Airbnb</span> | <span data-sheet-ref="iv:employee-free-time"></span> |
| 115 | [Letter Combinations of a Phone Number](11-backtracking.md#6-letter-combinations-of-a-phone-number) | 🟡 Medium | one choice per position | <span class="co" data-co="microsoft">Microsoft</span> | <span data-sheet-ref="bt:letter-combinations"></span> |
| 116 | [Word Search](11-backtracking.md#8-word-search) | 🟡 Medium | grid DFS + mark/unmark | <span class="co" data-co="microsoft">Microsoft</span> | <span data-sheet-ref="bt:word-search"></span> |
| 117 | [Expression Add Operators](11-backtracking.md#14-expression-add-operators) | 🔴 Hard | backtracking with "last term" | <span class="co" data-co="meta">Meta</span> | <span data-sheet-ref="bt:expression-add-operators"></span> |
| 118 | [Open the Lock](12-graphs.md#16-open-the-lock) | 🟡 Medium | BFS over states | <span class="co" data-co="google">Google</span> | <span data-sheet-ref="gr:open-the-lock"></span> |
| 119 | [Making A Large Island](12-graphs.md#19-making-a-large-island) | 🔴 Hard | label islands, then try each 0 | <span class="co" data-co="meta">Meta</span> | <span data-sheet-ref="gr:making-large-island"></span> |
| 120 | [Swim in Rising Water](13-advanced-graphs.md#2-swim-in-rising-water) | 🔴 Hard | Dijkstra on max-of-path | <span class="co" data-co="google">Google</span> | <span data-sheet-ref="ag:swim-rising-water"></span> |
| 121 | [Min Cost to Connect All Points](13-advanced-graphs.md#4-min-cost-to-connect-all-points) | 🟡 Medium | Prim's MST (dense) | <span class="co" data-co="amazon">Amazon</span> | <span data-sheet-ref="ag:min-cost-connect"></span> |
| 122 | [Critical Connections in a Network](13-advanced-graphs.md#12-critical-connections-in-a-network) | 🔴 Hard | bridges (Tarjan low-link) | <span class="co" data-co="amazon">Amazon</span> | <span data-sheet-ref="ag:critical-connections"></span> |
| 123 | [House Robber](14-dp-1d.md#3-house-robber) | 🟡 Medium | take / skip | <span class="co" data-co="databricks">Databricks</span> | <span data-sheet-ref="d1:house-robber"></span> |
| 124 | [House Robber II](14-dp-1d.md#4-house-robber-ii) | 🟡 Medium | break the circle | <span class="co" data-co="databricks">Databricks</span> | <span data-sheet-ref="d1:house-robber-ii"></span> |
| 125 | [Decode Ways](14-dp-1d.md#5-decode-ways) | 🟡 Medium | count ways, 1 or 2 chars | <span class="co" data-co="databricks">Databricks</span> | <span data-sheet-ref="d1:decode-ways"></span> |
| 126 | [Russian Doll Envelopes](14-dp-1d.md#18-russian-doll-envelopes) | 🔴 Hard | sort trick + LIS in n log n | <span class="co" data-co="google">Google</span> | <span data-sheet-ref="d1:russian-doll-envelopes"></span> |
| 127 | [Longest Increasing Path in a Matrix](15-dp-2d.md#8-longest-increasing-path-in-a-matrix) | 🔴 Hard | DFS + memo on a DAG | <span class="co" data-co="google">Google</span> | <span data-sheet-ref="d2:longest-increasing-path"></span> |
| 128 | [Burst Balloons](15-dp-2d.md#9-burst-balloons) | 🔴 Hard | interval DP: last action | <span class="co" data-co="google">Google</span> | <span data-sheet-ref="d2:burst-balloons"></span> |
| 129 | [Regular Expression Matching](15-dp-2d.md#10-regular-expression-matching) | 🔴 Hard | two-string DP with `*` | <span class="co" data-co="databricks">Databricks</span> | <span data-sheet-ref="d2:regex"></span> |
| 130 | [Maximal Square](15-dp-2d.md#13-maximal-square) | 🟡 Medium | min of three neighbors | <span class="co" data-co="google">Google</span> | <span data-sheet-ref="d2:maximal-square"></span> |
| 131 | [Candy](16-greedy.md#13-candy) | 🔴 Hard | two passes | <span class="co" data-co="bloomberg">Bloomberg</span> | <span data-sheet-ref="gd:candy"></span> |
| 132 | [Search Suggestions System](17-tries.md#6-search-suggestions-system) | 🟡 Medium | sorted + binary search (or trie) | <span class="co" data-co="amazon">Amazon</span> | <span data-sheet-ref="tt:search-suggestions"></span> |
| 133 | [Missing Number](18-bits-math.md#5-missing-number) | 🟢 Easy | XOR with indices | <span class="co" data-co="microsoft">Microsoft</span> | <span data-sheet-ref="bm:missing-number"></span> |
| 134 | [Pow(x, n)](18-bits-math.md#7-powx-n) | 🟡 Medium | fast exponentiation | <span class="co" data-co="meta">Meta</span> | <span data-sheet-ref="bm:pow"></span> |
| 135 | [Set Matrix Zeroes](18-bits-math.md#10-set-matrix-zeroes) | 🟡 Medium | use row 0 / col 0 as markers | <span class="co" data-co="microsoft">Microsoft</span> | <span data-sheet-ref="bm:set-matrix-zeroes"></span> |
| 136 | [Add Binary](18-bits-math.md#11-add-binary) | 🟢 Easy | digit-by-digit with carry | <span class="co" data-co="meta">Meta</span> | <span data-sheet-ref="bm:add-binary"></span> |
| 137 | [Count Primes](18-bits-math.md#15-count-primes) | 🟡 Medium | Sieve of Eratosthenes | <span class="co" data-co="apple">Apple</span> | <span data-sheet-ref="bm:count-primes"></span> |
| 138 | [Multiply Strings](18-bits-math.md#16-multiply-strings) | 🟡 Medium | grade-school multiplication | <span class="co" data-co="microsoft">Microsoft</span> | <span data-sheet-ref="bm:multiply-strings"></span> |
| 139 | [LFU Cache](19-design.md#2-lfu-cache) | 🔴 Hard | frequency buckets of LRU lists | <span class="co" data-co="ai-labs">AI labs</span> | <span data-sheet-ref="ds:lfu-cache"></span> |
| 140 | [In-Memory Database (progressive, 4 levels)](19-design.md#7-in-memory-database-progressive-4-levels) | 🔴 Hard | multi-level OA format | <span class="co" data-co="ai-labs">AI labs</span> | <span data-sheet-ref="ds:in-memory-db"></span> |
| 141 | [Design Browser History](19-design.md#10-design-browser-history) | 🟡 Medium | array + cursor + logical end | <span class="co" data-co="bloomberg">Bloomberg</span> | <span data-sheet-ref="ds:browser-history"></span> |
| 142 | [Design Twitter](19-design.md#13-design-twitter) | 🟡 Medium | k-way merge of feeds | <span class="co" data-co="bloomberg">Bloomberg</span> | <span data-sheet-ref="ds:design-twitter"></span> |
| 143 | [Roman to Integer](20-strings.md#1-roman-to-integer) | 🟢 Easy | look one ahead | <span class="co" data-co="microsoft">Microsoft</span> | <span data-sheet-ref="sg:roman-to-integer"></span> |
| 144 | [Integer to Roman](20-strings.md#2-integer-to-roman) | 🟡 Medium | greedy over a value table | <span class="co" data-co="microsoft">Microsoft</span> | <span data-sheet-ref="sg:integer-to-roman"></span> |
| 145 | [Reverse Words in a String](20-strings.md#3-reverse-words-in-a-string) | 🟡 Medium | manual tokenizing | <span class="co" data-co="microsoft">Microsoft</span> | <span data-sheet-ref="sg:reverse-words"></span> |
| 146 | [String to Integer (atoi)](20-strings.md#6-string-to-integer-atoi) | 🟡 Medium | parsing + overflow clamp | <span class="co" data-co="microsoft">Microsoft</span> | <span data-sheet-ref="sg:atoi"></span> |
| 147 | [IP to CIDR](21-databricks-replit.md#1-ip-to-cidr) | 🟡 Medium | lowest set bit = largest aligned block | <span class="co" data-co="databricks">Databricks</span> | <span data-sheet-ref="dr:ip-to-cidr"></span> |
| 148 | [Step-By-Step Directions From a Binary Tree Node to Another](21-databricks-replit.md#2-step-by-step-directions-from-a-binary-tree-node-to-another) | 🟡 Medium | two root paths, drop the shared prefix | <span class="co" data-co="databricks">Databricks</span> | <span data-sheet-ref="dr:step-directions"></span> |
| 149 | [Longest Palindrome by Concatenating Two Letter Words](21-databricks-replit.md#3-longest-palindrome-by-concatenating-two-letter-words) | 🟡 Medium | pair each word with its reverse | <span class="co" data-co="databricks">Databricks</span> | <span data-sheet-ref="dr:two-letter-palindrome"></span> |
| 150 | [Closest Leaf in a Binary Tree](21-databricks-replit.md#4-closest-leaf-in-a-binary-tree) | 🟡 Medium | tree → graph, then BFS | <span class="co" data-co="databricks">Databricks</span> | <span data-sheet-ref="dr:closest-leaf"></span> |
| 151 | [RLE Iterator](21-databricks-replit.md#5-rle-iterator) | 🟡 Medium | consume counts in place | <span class="co" data-co="databricks">Databricks</span> | <span data-sheet-ref="dr:rle-iterator"></span> |
| 152 | [Shortest Path in a Grid with Obstacles Elimination](21-databricks-replit.md#6-shortest-path-in-a-grid-with-obstacles-elimination) | 🔴 Hard | BFS over (cell, eliminations left) | <span class="co" data-co="databricks">Databricks</span> | <span data-sheet-ref="dr:obstacles-elimination"></span> |
| 153 | [Count Integers in Intervals](21-databricks-replit.md#7-count-integers-in-intervals) | 🔴 Hard | TreeMap of disjoint intervals | <span class="co" data-co="databricks">Databricks</span> | <span data-sheet-ref="dr:count-intervals"></span> |
| 154 | [Number of Recent Calls](21-databricks-replit.md#8-number-of-recent-calls) | 🟢 Easy | queue of timestamps | <span class="co" data-co="databricks">Databricks</span> | <span data-sheet-ref="dr:recent-calls"></span> |
| 155 | [Unique Paths III](21-databricks-replit.md#9-unique-paths-iii) | 🔴 Hard | backtracking that must visit every cell | <span class="co" data-co="databricks">Databricks</span> | <span data-sheet-ref="dr:unique-paths-iii"></span> |
| 156 | [Minimum Knight Moves](21-databricks-replit.md#10-minimum-knight-moves) | 🟡 Medium | BFS + symmetry pruning | <span class="co" data-co="databricks">Databricks</span> | <span data-sheet-ref="dr:knight-moves"></span> |
| 157 | [Minimum Cost to Reach Destination in Time](21-databricks-replit.md#11-minimum-cost-to-reach-destination-in-time) | 🔴 Hard | DP over (time, city) | <span class="co" data-co="databricks">Databricks</span> | <span data-sheet-ref="dr:cost-in-time"></span> |
| 158 | [Web Crawler Multithreaded](21-databricks-replit.md#12-web-crawler-multithreaded) | 🟡 Medium | BFS in waves on a thread pool | <span class="co" data-co="databricks">Databricks</span> | <span data-sheet-ref="dr:web-crawler-mt"></span> |
| 159 | [Remove Comments](21-databricks-replit.md#13-remove-comments) | 🟡 Medium | character state machine | <span class="co" data-co="databricks">Databricks</span> | <span data-sheet-ref="dr:remove-comments"></span> |
| 160 | [Sparse Matrix Multiplication](21-databricks-replit.md#14-sparse-matrix-multiplication) | 🟡 Medium | skip the zeros | <span class="co" data-co="databricks">Databricks</span> | <span data-sheet-ref="dr:sparse-matrix"></span> |
| 161 | [The Skyline Problem](21-databricks-replit.md#15-the-skyline-problem) | 🔴 Hard | sweep line + multiset of heights | <span class="co" data-co="databricks">Databricks</span> | <span data-sheet-ref="dr:skyline"></span> |
| 162 | [Convert Binary Search Tree to Sorted Doubly Linked List](21-databricks-replit.md#16-convert-binary-search-tree-to-sorted-doubly-linked-list) | 🟡 Medium | inorder with a "last" pointer | <span class="co" data-co="databricks">Databricks</span> | <span data-sheet-ref="dr:bst-to-dll"></span> |
| 163 | [Vertical Order Traversal of a Binary Tree](21-databricks-replit.md#17-vertical-order-traversal-of-a-binary-tree) | 🔴 Hard | sort by (column, row, value) | <span class="co" data-co="databricks">Databricks</span> | <span data-sheet-ref="dr:vertical-traversal"></span> |
| 164 | [Insert Delete GetRandom O(1) - Duplicates allowed](21-databricks-replit.md#18-insert-delete-getrandom-o1-duplicates-allowed) | 🔴 Hard | array + value → set of indexes | <span class="co" data-co="databricks">Databricks</span> | <span data-sheet-ref="dr:randomized-collection"></span> |
| 165 | [Intersection of Two Arrays II](21-databricks-replit.md#19-intersection-of-two-arrays-ii) | 🟢 Easy | count the smaller array | <span class="co" data-co="databricks">Databricks</span> | <span data-sheet-ref="dr:intersect-ii"></span> |
| 166 | [Key-value store with load metrics](21-databricks-replit.md#20-key-value-store-with-load-metrics) | 🟡 Medium | ring of per-second buckets | <span class="co" data-co="databricks">Databricks</span> | <span data-sheet-ref="dr:kv-load"></span> |
| 167 | [Snapshot set with an iterator](21-databricks-replit.md#21-snapshot-set-with-an-iterator) | 🔴 Hard | versioned entries, O(1) snapshot | <span class="co" data-co="databricks">Databricks</span> | <span data-sheet-ref="dr:snapshot-set"></span> |
| 168 | [IP firewall with CIDR rules](21-databricks-replit.md#22-ip-firewall-with-cidr-rules) | 🟡 Medium | binary trie on address bits | <span class="co" data-co="databricks">Databricks</span> | <span data-sheet-ref="dr:firewall"></span> |
| 169 | [Division with only shifts and subtraction](21-databricks-replit.md#23-division-with-only-shifts-and-subtraction) | 🟡 Medium | binary long division | <span class="co" data-co="databricks">Databricks</span> | <span data-sheet-ref="dr:shift-divide"></span> |
| 170 | [Concurrent buffered logger](21-databricks-replit.md#24-concurrent-buffered-logger) | 🟡 Medium | bounded queue + background writer | <span class="co" data-co="databricks">Databricks</span> | <span data-sheet-ref="dr:buffered-logger"></span> |
| 171 | [Apply and validate an OT operation](21-databricks-replit.md#25-apply-and-validate-an-ot-operation) | 🟡 Medium | cursor over the old document | <span class="co" data-co="replit">Replit</span> | <span data-sheet-ref="dr:ot-apply"></span> |
| 172 | [Compress editor actions into one OT operation](21-databricks-replit.md#26-compress-editor-actions-into-one-ot-operation) | 🟡 Medium | track where each character came from | <span class="co" data-co="replit">Replit</span> | <span data-sheet-ref="dr:ot-compress"></span> |
| 173 | [Transform two concurrent operations](21-databricks-replit.md#27-transform-two-concurrent-operations) | 🔴 Hard | walk both ops in lockstep | <span class="co" data-co="replit">Replit</span> | <span data-sheet-ref="dr:ot-transform"></span> |
| 174 | [Design a Text Editor](21-databricks-replit.md#28-design-a-text-editor) | 🔴 Hard | two stacks around the cursor | <span class="co" data-co="replit">Replit</span> | <span data-sheet-ref="dr:text-editor"></span> |
| 175 | [Design Memory Allocator (the "RAM scheduler")](21-databricks-replit.md#29-design-memory-allocator-the-ram-scheduler) | 🟡 Medium | first fit over a unit array | <span class="co" data-co="replit">Replit</span> | <span data-sheet-ref="dr:memory-allocator"></span> |
| 176 | [Token bucket rate limiter](21-databricks-replit.md#30-token-bucket-rate-limiter) | 🟡 Medium | lazy refill on each request | <span class="co" data-co="replit">Replit</span> | <span data-sheet-ref="dr:token-bucket"></span> |

</div>

## What each company emphasizes

| Company | Problems here | Reported emphasis |
|---|---|---|
| Google | 40 | Graphs (BFS/DFS, topological sort, Dijkstra), DP, and follow-ups that change constraints mid-problem. Expect to discuss trade-offs and to write clean, tested code. An AI-assisted round focused on reading and debugging is being piloted. |
| Meta | 43 | Speed. Two mediums in 35–40 minutes, a recurring set of favorites, and follow-ups like "now do it in O(1) space". One onsite coding round is now AI-assisted (since late 2025). |
| Amazon | 45 | Trees and BFS (shortest paths), heaps/top-K, and practical framing ("warehouse", "delivery", "autocomplete"). Leadership Principles questions in every round, so prepare stories alongside code. |
| Microsoft | 37 | Linked lists, trees, matrix manipulation, string parsing, and object-oriented design (about as much OO design as system design). |
| Apple | 22 | Fundamentals done cleanly, with the team's domain often shaping the questions (systems, media, maps). |
| Bloomberg | 24 | Stacks, linked lists, design-lite classes, and finance-flavoured framing (prices, trades, stations). |
| Uber, Airbnb & marketplaces | 20 | Graph problems framed as maps and routes, and implementation-heavy problems. |
| AI labs & AI startups (OpenAI, Anthropic and others) | 22 | Practical builds over puzzles: classes that grow level by level, iterators, caches, schedulers and parsers. Pair this list with [Reported Practical Coding Problems](../ai/reported-builds.md) and [Company-by-Company](../ai/company-questions.md). |
| Databricks | 44 | Design classes that grow with follow-ups (hit counter, snapshots, load metrics), BFS with extra state, interval bookkeeping, IP/CIDR bit work, and a concurrency round for backend roles. Full write-up in chapter 21. |
| Replit | 6 | Practical builds around the multiplayer editor (operational transforms, cursors), a memory allocator and a rate limiter, with many edge cases and vague wording, so clarify first. OA on HackerRank; Replit has no LeetCode company tag. Full write-up in chapter 21. |

!!! quip "Before you go"
    No companies were harmed in the making of this list. Several problem tags were cross-referenced quite aggressively.

---

**Back to:** [Sheet overview](index.md)
