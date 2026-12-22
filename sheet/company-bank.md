# Company Question Bank

**139 problems, each listed once**, with the companies that are reported to ask it. Every link opens the problem in this sheet with hints, an approach and a tested Java solution.

!!! quip "Commentary"
    Every company says its interview is unique. Then they all ask Number of Islands. There are a lot of islands out there, apparently.

!!! warning "How this list was made"
    Compiled from public company-tag trackers and candidate reports (2025–2026). Frequencies change every quarter, so treat these as *likely*, not guaranteed. A problem asked at many companies is a safer bet than one company's favorite.

**Pick a company** to see only its problems. 🔥 marks the 50 problems reported most often overall. What each company emphasizes is [at the bottom](#what-each-company-emphasizes). The **Status** column shows ✅ for problems you ticked on their topic page (saved in this browser).

<div class="bank-filter">
<a id="google"></a><a id="meta"></a><a id="amazon"></a><a id="microsoft"></a><a id="apple"></a><a id="bloomberg"></a><a id="uber-airbnb"></a><a id="ai-labs"></a>
<button type="button" data-co="" class="on">All (139)</button>
<button type="button" data-co="google">Google (40)</button>
<button type="button" data-co="meta">Meta (43)</button>
<button type="button" data-co="amazon">Amazon (45)</button>
<button type="button" data-co="microsoft">Microsoft (37)</button>
<button type="button" data-co="apple">Apple (22)</button>
<button type="button" data-co="bloomberg">Bloomberg (24)</button>
<button type="button" data-co="uber-airbnb">Uber/Airbnb (20)</button>
<button type="button" data-co="ai-labs">AI labs (22)</button>
<label><input type="checkbox" class="bank-hide-done"> Hide done</label>
<span class="bank-count"></span>
</div>

<div class="bank-tier" markdown>

## Most asked: 4 or more companies

If you do nothing else, do these. They come up almost everywhere.

| # | Problem | Difficulty | Pattern | Asked at | Status |
|---|---|---|---|---|---|
| 1 | [Number of Islands](12-graphs.md#1-number-of-islands) 🔥 | 🟡 Medium | flood fill | <span class="co" data-co="google">Google</span> <span class="co" data-co="meta">Meta</span> <span class="co" data-co="amazon">Amazon</span> <span class="co" data-co="microsoft">Microsoft</span> <span class="co" data-co="apple">Apple</span> <span class="co" data-co="bloomberg">Bloomberg</span> <span class="co" data-co="uber-airbnb">Uber/Airbnb</span> | <span data-sheet-ref="gr:islands"></span> |
| 2 | [LRU Cache](19-design.md#1-lru-cache) 🔥 | 🟡 Medium | HashMap + doubly linked list | <span class="co" data-co="meta">Meta</span> <span class="co" data-co="amazon">Amazon</span> <span class="co" data-co="microsoft">Microsoft</span> <span class="co" data-co="apple">Apple</span> <span class="co" data-co="bloomberg">Bloomberg</span> <span class="co" data-co="uber-airbnb">Uber/Airbnb</span> <span class="co" data-co="ai-labs">AI labs</span> | <span data-sheet-ref="ds:lru-cache"></span> |
| 3 | [Merge Intervals](10-intervals.md#1-merge-intervals) 🔥 | 🟡 Medium | sort by start | <span class="co" data-co="google">Google</span> <span class="co" data-co="meta">Meta</span> <span class="co" data-co="amazon">Amazon</span> <span class="co" data-co="apple">Apple</span> <span class="co" data-co="bloomberg">Bloomberg</span> <span class="co" data-co="uber-airbnb">Uber/Airbnb</span> | <span data-sheet-ref="iv:merge"></span> |
| 4 | [Insert Delete GetRandom O(1)](19-design.md#3-insert-delete-getrandom-o1) 🔥 | 🟡 Medium | array + index map, swap-remove | <span class="co" data-co="google">Google</span> <span class="co" data-co="meta">Meta</span> <span class="co" data-co="apple">Apple</span> <span class="co" data-co="bloomberg">Bloomberg</span> <span class="co" data-co="uber-airbnb">Uber/Airbnb</span> <span class="co" data-co="ai-labs">AI labs</span> | <span data-sheet-ref="ds:randomized-set"></span> |
| 5 | [Two Sum](01-arrays-hashing.md#3-two-sum) 🔥 | 🟢 Easy | HashMap complement | <span class="co" data-co="meta">Meta</span> <span class="co" data-co="amazon">Amazon</span> <span class="co" data-co="apple">Apple</span> <span class="co" data-co="bloomberg">Bloomberg</span> | <span data-sheet-ref="ah:two-sum"></span> |
| 6 | [Merge k Sorted Lists](07-linked-list.md#8-merge-k-sorted-lists) 🔥 | 🔴 Hard | min-heap of heads | <span class="co" data-co="meta">Meta</span> <span class="co" data-co="amazon">Amazon</span> <span class="co" data-co="apple">Apple</span> <span class="co" data-co="ai-labs">AI labs</span> | <span data-sheet-ref="ll:merge-k"></span> |
| 7 | [Find Median from Data Stream](09-heaps.md#6-find-median-from-data-stream) 🔥 | 🔴 Hard | two heaps | <span class="co" data-co="google">Google</span> <span class="co" data-co="amazon">Amazon</span> <span class="co" data-co="bloomberg">Bloomberg</span> <span class="co" data-co="ai-labs">AI labs</span> | <span data-sheet-ref="hp:median-stream"></span> |
| 8 | [Design Hit Counter](19-design.md#4-design-hit-counter) | 🟡 Medium | circular buckets | <span class="co" data-co="google">Google</span> <span class="co" data-co="apple">Apple</span> <span class="co" data-co="uber-airbnb">Uber/Airbnb</span> <span class="co" data-co="ai-labs">AI labs</span> | <span data-sheet-ref="ds:hit-counter"></span> |

</div>

<div class="bank-tier" markdown>

## Asked at 3 companies

Very likely to show up somewhere in your loop.

| # | Problem | Difficulty | Pattern | Asked at | Status |
|---|---|---|---|---|---|
| 9 | [Trapping Rain Water](02-two-pointers.md#9-trapping-rain-water) 🔥 | 🔴 Hard | two pointers with running max | <span class="co" data-co="google">Google</span> <span class="co" data-co="amazon">Amazon</span> <span class="co" data-co="bloomberg">Bloomberg</span> | <span data-sheet-ref="tp:trapping-rain-water"></span> |
| 10 | [Best Time to Buy and Sell Stock](03-sliding-window.md#1-best-time-to-buy-and-sell-stock) 🔥 | 🟢 Easy | running minimum | <span class="co" data-co="amazon">Amazon</span> <span class="co" data-co="apple">Apple</span> <span class="co" data-co="bloomberg">Bloomberg</span> | <span data-sheet-ref="sw:best-time-stock"></span> |
| 11 | [Longest Substring Without Repeating Characters](03-sliding-window.md#2-longest-substring-without-repeating-characters) 🔥 | 🟡 Medium | variable window + last index | <span class="co" data-co="google">Google</span> <span class="co" data-co="amazon">Amazon</span> <span class="co" data-co="apple">Apple</span> | <span data-sheet-ref="sw:longest-no-repeat"></span> |
| 12 | [Valid Parentheses](05-stack.md#1-valid-parentheses) 🔥 | 🟢 Easy | matching stack | <span class="co" data-co="amazon">Amazon</span> <span class="co" data-co="apple">Apple</span> <span class="co" data-co="bloomberg">Bloomberg</span> | <span data-sheet-ref="st:valid-parentheses"></span> |
| 13 | [Decode String](05-stack.md#6-decode-string) 🔥 | 🟡 Medium | stack of contexts | <span class="co" data-co="google">Google</span> <span class="co" data-co="amazon">Amazon</span> <span class="co" data-co="bloomberg">Bloomberg</span> | <span data-sheet-ref="st:decode-string"></span> |
| 14 | [Time Based Key-Value Store](06-binary-search.md#7-time-based-key-value-store) 🔥 | 🟡 Medium | TreeMap floor / binary search | <span class="co" data-co="google">Google</span> <span class="co" data-co="uber-airbnb">Uber/Airbnb</span> <span class="co" data-co="ai-labs">AI labs</span> | <span data-sheet-ref="bs:time-kv"></span> |
| 15 | [Add Two Numbers](07-linked-list.md#6-add-two-numbers) 🔥 | 🟡 Medium | digit-by-digit with carry | <span class="co" data-co="amazon">Amazon</span> <span class="co" data-co="microsoft">Microsoft</span> <span class="co" data-co="bloomberg">Bloomberg</span> | <span data-sheet-ref="ll:add-two-numbers"></span> |
| 16 | [Copy List with Random Pointer](07-linked-list.md#7-copy-list-with-random-pointer) 🔥 | 🟡 Medium | old → new map | <span class="co" data-co="meta">Meta</span> <span class="co" data-co="amazon">Amazon</span> <span class="co" data-co="microsoft">Microsoft</span> | <span data-sheet-ref="ll:copy-random"></span> |
| 17 | [Lowest Common Ancestor of a Binary Tree](08-trees.md#13-lowest-common-ancestor-of-a-binary-tree) 🔥 | 🟡 Medium | bottom-up search | <span class="co" data-co="meta">Meta</span> <span class="co" data-co="amazon">Amazon</span> <span class="co" data-co="microsoft">Microsoft</span> | <span data-sheet-ref="tr:lca"></span> |
| 18 | [Kth Largest Element in an Array](09-heaps.md#4-kth-largest-element-in-an-array) 🔥 | 🟡 Medium | quickselect | <span class="co" data-co="meta">Meta</span> <span class="co" data-co="amazon">Amazon</span> <span class="co" data-co="apple">Apple</span> | <span data-sheet-ref="hp:kth-largest-array"></span> |
| 19 | [Meeting Rooms II](10-intervals.md#5-meeting-rooms-ii) 🔥 | 🟡 Medium | sweep line / heap of ends | <span class="co" data-co="amazon">Amazon</span> <span class="co" data-co="bloomberg">Bloomberg</span> <span class="co" data-co="uber-airbnb">Uber/Airbnb</span> | <span data-sheet-ref="iv:meeting-rooms-ii"></span> |
| 20 | [Course Schedule](12-graphs.md#7-course-schedule) 🔥 | 🟡 Medium | cycle detection (Kahn) | <span class="co" data-co="amazon">Amazon</span> <span class="co" data-co="microsoft">Microsoft</span> <span class="co" data-co="uber-airbnb">Uber/Airbnb</span> | <span data-sheet-ref="gr:course-schedule"></span> |
| 21 | [Word Ladder](12-graphs.md#12-word-ladder) 🔥 | 🔴 Hard | implicit graph BFS | <span class="co" data-co="google">Google</span> <span class="co" data-co="amazon">Amazon</span> <span class="co" data-co="uber-airbnb">Uber/Airbnb</span> | <span data-sheet-ref="gr:word-ladder"></span> |
| 22 | [Spiral Matrix](18-bits-math.md#9-spiral-matrix) 🔥 | 🟡 Medium | shrinking boundaries | <span class="co" data-co="amazon">Amazon</span> <span class="co" data-co="microsoft">Microsoft</span> <span class="co" data-co="apple">Apple</span> | <span data-sheet-ref="bm:spiral-matrix"></span> |
| 23 | [Basic Calculator](05-stack.md#18-basic-calculator) | 🔴 Hard | stack of (result, sign) | <span class="co" data-co="meta">Meta</span> <span class="co" data-co="uber-airbnb">Uber/Airbnb</span> <span class="co" data-co="ai-labs">AI labs</span> | <span data-sheet-ref="st:basic-calculator"></span> |
| 24 | [Text Justification](20-strings.md#9-text-justification) | 🔴 Hard | greedy lines + careful spacing | <span class="co" data-co="google">Google</span> <span class="co" data-co="uber-airbnb">Uber/Airbnb</span> <span class="co" data-co="ai-labs">AI labs</span> | <span data-sheet-ref="sg:text-justification"></span> |

</div>

<div class="bank-tier" markdown>

## Asked at 2 companies

Common, but more tied to particular companies.

| # | Problem | Difficulty | Pattern | Asked at | Status |
|---|---|---|---|---|---|
| 25 | [Group Anagrams](01-arrays-hashing.md#4-group-anagrams) 🔥 | 🟡 Medium | canonical key | <span class="co" data-co="amazon">Amazon</span> <span class="co" data-co="apple">Apple</span> | <span data-sheet-ref="ah:group-anagrams"></span> |
| 26 | [Top K Frequent Elements](01-arrays-hashing.md#5-top-k-frequent-elements) 🔥 | 🟡 Medium | bucket sort | <span class="co" data-co="meta">Meta</span> <span class="co" data-co="amazon">Amazon</span> | <span data-sheet-ref="ah:top-k-frequent"></span> |
| 27 | [Product of Array Except Self](01-arrays-hashing.md#6-product-of-array-except-self) 🔥 | 🟡 Medium | prefix × suffix | <span class="co" data-co="amazon">Amazon</span> <span class="co" data-co="apple">Apple</span> | <span data-sheet-ref="ah:product-except-self"></span> |
| 28 | [3Sum](02-two-pointers.md#3-3sum) 🔥 | 🟡 Medium | sort + fix one + two pointers | <span class="co" data-co="meta">Meta</span> <span class="co" data-co="amazon">Amazon</span> | <span data-sheet-ref="tp:3sum"></span> |
| 29 | [Container With Most Water](02-two-pointers.md#4-container-with-most-water) 🔥 | 🟡 Medium | greedy squeeze | <span class="co" data-co="amazon">Amazon</span> <span class="co" data-co="apple">Apple</span> | <span data-sheet-ref="tp:container-water"></span> |
| 30 | [Next Permutation](02-two-pointers.md#8-next-permutation) 🔥 | 🟡 Medium | scan from right + reverse | <span class="co" data-co="google">Google</span> <span class="co" data-co="meta">Meta</span> | <span data-sheet-ref="tp:next-permutation"></span> |
| 31 | [Minimum Window Substring](03-sliding-window.md#6-minimum-window-substring) 🔥 | 🔴 Hard | shortest valid window | <span class="co" data-co="google">Google</span> <span class="co" data-co="meta">Meta</span> | <span data-sheet-ref="sw:min-window"></span> |
| 32 | [Sliding Window Maximum](03-sliding-window.md#7-sliding-window-maximum) 🔥 | 🔴 Hard | monotonic deque | <span class="co" data-co="google">Google</span> <span class="co" data-co="amazon">Amazon</span> | <span data-sheet-ref="sw:window-max"></span> |
| 33 | [Asteroid Collision](05-stack.md#7-asteroid-collision) 🔥 | 🟡 Medium | simulation stack | <span class="co" data-co="amazon">Amazon</span> <span class="co" data-co="bloomberg">Bloomberg</span> | <span data-sheet-ref="st:asteroid-collision"></span> |
| 34 | [Search in Rotated Sorted Array](06-binary-search.md#5-search-in-rotated-sorted-array) 🔥 | 🟡 Medium | which half is sorted? | <span class="co" data-co="microsoft">Microsoft</span> <span class="co" data-co="apple">Apple</span> | <span data-sheet-ref="bs:search-rotated"></span> |
| 35 | [Median of Two Sorted Arrays](06-binary-search.md#9-median-of-two-sorted-arrays) 🔥 | 🔴 Hard | binary search a partition | <span class="co" data-co="google">Google</span> <span class="co" data-co="microsoft">Microsoft</span> | <span data-sheet-ref="bs:median-two-arrays"></span> |
| 36 | [Reverse Linked List](07-linked-list.md#1-reverse-linked-list) 🔥 | 🟢 Easy | in-place reversal | <span class="co" data-co="microsoft">Microsoft</span> <span class="co" data-co="apple">Apple</span> | <span data-sheet-ref="ll:reverse"></span> |
| 37 | [Binary Tree Level Order Traversal](08-trees.md#7-binary-tree-level-order-traversal) 🔥 | 🟡 Medium | BFS by level | <span class="co" data-co="amazon">Amazon</span> <span class="co" data-co="microsoft">Microsoft</span> | <span data-sheet-ref="tr:level-order"></span> |
| 38 | [Serialize and Deserialize Binary Tree](08-trees.md#17-serialize-and-deserialize-binary-tree) 🔥 | 🔴 Hard | preorder with null markers | <span class="co" data-co="amazon">Amazon</span> <span class="co" data-co="microsoft">Microsoft</span> | <span data-sheet-ref="tr:serialize"></span> |
| 39 | [Clone Graph](12-graphs.md#3-clone-graph) 🔥 | 🟡 Medium | DFS + old→new map | <span class="co" data-co="meta">Meta</span> <span class="co" data-co="microsoft">Microsoft</span> | <span data-sheet-ref="gr:clone-graph"></span> |
| 40 | [Alien Dictionary](13-advanced-graphs.md#7-alien-dictionary) 🔥 | 🔴 Hard | build graph + topological sort | <span class="co" data-co="google">Google</span> <span class="co" data-co="uber-airbnb">Uber/Airbnb</span> | <span data-sheet-ref="ag:alien-dictionary"></span> |
| 41 | [Word Break](14-dp-1d.md#8-word-break) 🔥 | 🟡 Medium | prefix reachable | <span class="co" data-co="amazon">Amazon</span> <span class="co" data-co="apple">Apple</span> | <span data-sheet-ref="d1:word-break"></span> |
| 42 | [Longest Palindromic Substring](14-dp-1d.md#11-longest-palindromic-substring) 🔥 | 🟡 Medium | expand around center | <span class="co" data-co="amazon">Amazon</span> <span class="co" data-co="microsoft">Microsoft</span> | <span data-sheet-ref="d1:longest-palindromic-substring"></span> |
| 43 | [Edit Distance](15-dp-2d.md#7-edit-distance) 🔥 | 🟡 Medium | insert / delete / replace | <span class="co" data-co="google">Google</span> <span class="co" data-co="microsoft">Microsoft</span> | <span data-sheet-ref="d2:edit-distance"></span> |
| 44 | [Jump Game](16-greedy.md#2-jump-game) 🔥 | 🟡 Medium | farthest reach | <span class="co" data-co="amazon">Amazon</span> <span class="co" data-co="bloomberg">Bloomberg</span> | <span data-sheet-ref="gd:jump-game"></span> |
| 45 | [Rotate Image](18-bits-math.md#8-rotate-image) 🔥 | 🟡 Medium | transpose + reverse rows | <span class="co" data-co="microsoft">Microsoft</span> <span class="co" data-co="apple">Apple</span> | <span data-sheet-ref="bm:rotate-image"></span> |
| 46 | [Random Pick with Weight](04-prefix-sums.md#5-random-pick-with-weight) | 🟡 Medium | prefix + binary search | <span class="co" data-co="google">Google</span> <span class="co" data-co="meta">Meta</span> | <span data-sheet-ref="ps:random-pick-weight"></span> |
| 47 | [Min Stack](05-stack.md#2-min-stack) | 🟡 Medium | store state with each element | <span class="co" data-co="microsoft">Microsoft</span> <span class="co" data-co="bloomberg">Bloomberg</span> | <span data-sheet-ref="st:min-stack"></span> |
| 48 | [Basic Calculator II](05-stack.md#9-basic-calculator-ii) | 🟡 Medium | precedence with a stack | <span class="co" data-co="meta">Meta</span> <span class="co" data-co="bloomberg">Bloomberg</span> | <span data-sheet-ref="st:basic-calculator-ii"></span> |
| 49 | [Simplify Path](05-stack.md#15-simplify-path) | 🟡 Medium | stack of directory names | <span class="co" data-co="meta">Meta</span> <span class="co" data-co="bloomberg">Bloomberg</span> | <span data-sheet-ref="st:simplify-path"></span> |
| 50 | [Find Peak Element](06-binary-search.md#6-find-peak-element) | 🟡 Medium | binary search on slope | <span class="co" data-co="meta">Meta</span> <span class="co" data-co="microsoft">Microsoft</span> | <span data-sheet-ref="bs:find-peak"></span> |
| 51 | [All Nodes Distance K in Binary Tree](08-trees.md#24-all-nodes-distance-k-in-binary-tree) | 🟡 Medium | tree → graph, then BFS | <span class="co" data-co="meta">Meta</span> <span class="co" data-co="amazon">Amazon</span> | <span data-sheet-ref="tr:distance-k"></span> |
| 52 | [K Closest Points to Origin](09-heaps.md#3-k-closest-points-to-origin) | 🟡 Medium | max-heap of size k | <span class="co" data-co="meta">Meta</span> <span class="co" data-co="amazon">Amazon</span> | <span data-sheet-ref="hp:k-closest"></span> |
| 53 | [Task Scheduler](09-heaps.md#5-task-scheduler) | 🟡 Medium | counting / greedy | <span class="co" data-co="amazon">Amazon</span> <span class="co" data-co="ai-labs">AI labs</span> | <span data-sheet-ref="hp:task-scheduler"></span> |
| 54 | [Top K Frequent Words](09-heaps.md#7-top-k-frequent-words) | 🟡 Medium | size-k heap with a tie-break | <span class="co" data-co="amazon">Amazon</span> <span class="co" data-co="ai-labs">AI labs</span> | <span data-sheet-ref="hp:top-k-frequent-words"></span> |
| 55 | [Single-Threaded CPU](09-heaps.md#10-single-threaded-cpu) | 🟡 Medium | event simulation with two orders | <span class="co" data-co="amazon">Amazon</span> <span class="co" data-co="ai-labs">AI labs</span> | <span data-sheet-ref="hp:single-threaded-cpu"></span> |
| 56 | [Course Schedule II](12-graphs.md#8-course-schedule-ii) | 🟡 Medium | topological order | <span class="co" data-co="google">Google</span> <span class="co" data-co="ai-labs">AI labs</span> | <span data-sheet-ref="gr:course-schedule-ii"></span> |
| 57 | [Shortest Path in Binary Matrix](12-graphs.md#11-shortest-path-in-binary-matrix) | 🟡 Medium | BFS, 8 directions | <span class="co" data-co="meta">Meta</span> <span class="co" data-co="amazon">Amazon</span> | <span data-sheet-ref="gr:shortest-path-binary"></span> |
| 58 | [Evaluate Division](12-graphs.md#18-evaluate-division) | 🟡 Medium | weighted graph search | <span class="co" data-co="google">Google</span> <span class="co" data-co="uber-airbnb">Uber/Airbnb</span> | <span data-sheet-ref="gr:evaluate-division"></span> |
| 59 | [Network Delay Time](13-advanced-graphs.md#1-network-delay-time) | 🟡 Medium | Dijkstra | <span class="co" data-co="google">Google</span> <span class="co" data-co="uber-airbnb">Uber/Airbnb</span> | <span data-sheet-ref="ag:network-delay"></span> |
| 60 | [Cheapest Flights Within K Stops](13-advanced-graphs.md#3-cheapest-flights-within-k-stops) | 🟡 Medium | Bellman-Ford, k+1 rounds | <span class="co" data-co="google">Google</span> <span class="co" data-co="uber-airbnb">Uber/Airbnb</span> | <span data-sheet-ref="ag:cheapest-flights"></span> |
| 61 | [Accounts Merge](13-advanced-graphs.md#6-accounts-merge) | 🟡 Medium | Union-Find on emails | <span class="co" data-co="meta">Meta</span> <span class="co" data-co="ai-labs">AI labs</span> | <span data-sheet-ref="ag:accounts-merge"></span> |
| 62 | [Path With Minimum Effort](13-advanced-graphs.md#8-path-with-minimum-effort) | 🟡 Medium | Dijkstra with max instead of sum | <span class="co" data-co="google">Google</span> <span class="co" data-co="uber-airbnb">Uber/Airbnb</span> | <span data-sheet-ref="ag:path-minimum-effort"></span> |
| 63 | [Bus Routes](13-advanced-graphs.md#10-bus-routes) | 🔴 Hard | BFS over routes, not stops | <span class="co" data-co="google">Google</span> <span class="co" data-co="uber-airbnb">Uber/Airbnb</span> | <span data-sheet-ref="ag:bus-routes"></span> |
| 64 | [Reconstruct Itinerary](13-advanced-graphs.md#11-reconstruct-itinerary) | 🔴 Hard | Eulerian path (Hierholzer) | <span class="co" data-co="google">Google</span> <span class="co" data-co="uber-airbnb">Uber/Airbnb</span> | <span data-sheet-ref="ag:reconstruct-itinerary"></span> |
| 65 | [Word Search II](17-tries.md#3-word-search-ii) | 🔴 Hard | trie-guided grid DFS | <span class="co" data-co="google">Google</span> <span class="co" data-co="ai-labs">AI labs</span> | <span data-sheet-ref="tt:word-search-ii"></span> |
| 66 | [Game of Life](18-bits-math.md#17-game-of-life) | 🟡 Medium | in-place with 2-bit states | <span class="co" data-co="google">Google</span> <span class="co" data-co="microsoft">Microsoft</span> | <span data-sheet-ref="bm:game-of-life"></span> |
| 67 | [Snapshot Array](19-design.md#5-snapshot-array) | 🟡 Medium | per-index history + floor lookup | <span class="co" data-co="google">Google</span> <span class="co" data-co="ai-labs">AI labs</span> | <span data-sheet-ref="ds:snapshot-array"></span> |
| 68 | [Flatten Nested List Iterator](19-design.md#6-flatten-nested-list-iterator) | 🟡 Medium | lazy iterator with a stack | <span class="co" data-co="meta">Meta</span> <span class="co" data-co="ai-labs">AI labs</span> | <span data-sheet-ref="ds:nested-iterator"></span> |
| 69 | [Design Circular Queue](19-design.md#8-design-circular-queue) | 🟡 Medium | ring buffer | <span class="co" data-co="apple">Apple</span> <span class="co" data-co="ai-labs">AI labs</span> | <span data-sheet-ref="ds:circular-queue"></span> |
| 70 | [Logger Rate Limiter](19-design.md#9-logger-rate-limiter) | 🟢 Easy | last-allowed timestamp | <span class="co" data-co="google">Google</span> <span class="co" data-co="ai-labs">AI labs</span> | <span data-sheet-ref="ds:logger-rate-limiter"></span> |
| 71 | [Design Underground System](19-design.md#11-design-underground-system) | 🟡 Medium | two maps | <span class="co" data-co="amazon">Amazon</span> <span class="co" data-co="bloomberg">Bloomberg</span> | <span data-sheet-ref="ds:underground-system"></span> |
| 72 | [Design In-Memory File System](19-design.md#14-design-in-memory-file-system) | 🔴 Hard | trie of path parts | <span class="co" data-co="microsoft">Microsoft</span> <span class="co" data-co="ai-labs">AI labs</span> | <span data-sheet-ref="ds:in-memory-file-system"></span> |

</div>

!!! quip "Meanwhile"
    Company-specific favorites: like inside jokes, but with hidden test cases.

<div class="bank-tier" markdown>

## Company-specific: 1 company

Favorites of one company. Do these when you're targeting that company.

| # | Problem | Difficulty | Pattern | Asked at | Status |
|---|---|---|---|---|---|
| 73 | [Subarray Sum Equals K](04-prefix-sums.md#2-subarray-sum-equals-k) 🔥 | 🟡 Medium | prefix + count map | <span class="co" data-co="meta">Meta</span> | <span data-sheet-ref="ps:subarray-sum-k"></span> |
| 74 | [Daily Temperatures](05-stack.md#4-daily-temperatures) 🔥 | 🟡 Medium | monotonic stack: next greater | <span class="co" data-co="bloomberg">Bloomberg</span> | <span data-sheet-ref="st:daily-temperatures"></span> |
| 75 | [Merge Two Sorted Lists](07-linked-list.md#2-merge-two-sorted-lists) 🔥 | 🟢 Easy | dummy head | <span class="co" data-co="microsoft">Microsoft</span> | <span data-sheet-ref="ll:merge-two"></span> |
| 76 | [Validate Binary Search Tree](08-trees.md#10-validate-binary-search-tree) 🔥 | 🟡 Medium | top-down range | <span class="co" data-co="microsoft">Microsoft</span> | <span data-sheet-ref="tr:validate-bst"></span> |
| 77 | [Generate Parentheses](11-backtracking.md#7-generate-parentheses) 🔥 | 🟡 Medium | constrained choices | <span class="co" data-co="microsoft">Microsoft</span> | <span data-sheet-ref="bt:generate-parentheses"></span> |
| 78 | [Rotting Oranges](12-graphs.md#4-rotting-oranges) 🔥 | 🟡 Medium | multi-source BFS | <span class="co" data-co="amazon">Amazon</span> | <span data-sheet-ref="gr:rotting-oranges"></span> |
| 79 | [Coin Change](14-dp-1d.md#6-coin-change) 🔥 | 🟡 Medium | unbounded knapsack (min) | <span class="co" data-co="amazon">Amazon</span> | <span data-sheet-ref="d1:coin-change"></span> |
| 80 | [Maximum Subarray](16-greedy.md#1-maximum-subarray) 🔥 | 🟡 Medium | Kadane | <span class="co" data-co="apple">Apple</span> | <span data-sheet-ref="gd:max-subarray"></span> |
| 81 | [First Missing Positive](01-arrays-hashing.md#11-first-missing-positive) | 🔴 Hard | index as hash (cyclic sort) | <span class="co" data-co="microsoft">Microsoft</span> | <span data-sheet-ref="ah:first-missing-positive"></span> |
| 82 | [Custom Sort String](01-arrays-hashing.md#18-custom-sort-string) | 🟡 Medium | counting sort | <span class="co" data-co="meta">Meta</span> | <span data-sheet-ref="ah:custom-sort-string"></span> |
| 83 | [Dot Product of Two Sparse Vectors](01-arrays-hashing.md#19-dot-product-of-two-sparse-vectors) | 🟡 Medium | store non-zeros only | <span class="co" data-co="meta">Meta</span> | <span data-sheet-ref="ah:sparse-vector-dot"></span> |
| 84 | [Valid Palindrome](02-two-pointers.md#1-valid-palindrome) | 🟢 Easy | converging pointers | <span class="co" data-co="meta">Meta</span> | <span data-sheet-ref="tp:valid-palindrome"></span> |
| 85 | [Valid Palindrome II](02-two-pointers.md#7-valid-palindrome-ii) | 🟢 Easy | two pointers + one skip | <span class="co" data-co="meta">Meta</span> | <span data-sheet-ref="tp:valid-palindrome-ii"></span> |
| 86 | [Valid Word Abbreviation](02-two-pointers.md#13-valid-word-abbreviation) | 🟢 Easy | two pointers + parsing | <span class="co" data-co="meta">Meta</span> | <span data-sheet-ref="tp:valid-word-abbreviation"></span> |
| 87 | [Max Consecutive Ones III](03-sliding-window.md#5-max-consecutive-ones-iii) | 🟡 Medium | window with ≤ k bad items | <span class="co" data-co="google">Google</span> | <span data-sheet-ref="sw:max-ones-iii"></span> |
| 88 | [Continuous Subarray Sum](04-prefix-sums.md#3-continuous-subarray-sum) | 🟡 Medium | prefix mod k | <span class="co" data-co="meta">Meta</span> | <span data-sheet-ref="ps:continuous-subarray-sum"></span> |
| 89 | [Range Sum Query 2D – Immutable](04-prefix-sums.md#6-range-sum-query-2d-immutable) | 🟡 Medium | 2D prefix / inclusion-exclusion | <span class="co" data-co="google">Google</span> | <span data-sheet-ref="ps:range-sum-2d"></span> |
| 90 | [Minimum Remove to Make Valid Parentheses](05-stack.md#8-minimum-remove-to-make-valid-parentheses) | 🟡 Medium | index stack | <span class="co" data-co="meta">Meta</span> | <span data-sheet-ref="st:min-remove-parens"></span> |
| 91 | [Online Stock Span](05-stack.md#13-online-stock-span) | 🟡 Medium | stack of (price, span) | <span class="co" data-co="bloomberg">Bloomberg</span> | <span data-sheet-ref="st:online-stock-span"></span> |
| 92 | [Remove K Digits](05-stack.md#14-remove-k-digits) | 🟡 Medium | greedy monotonic stack | <span class="co" data-co="bloomberg">Bloomberg</span> | <span data-sheet-ref="st:remove-k-digits"></span> |
| 93 | [Exclusive Time of Functions](05-stack.md#16-exclusive-time-of-functions) | 🟡 Medium | call stack simulation | <span class="co" data-co="meta">Meta</span> | <span data-sheet-ref="st:exclusive-time"></span> |
| 94 | [Split Array Largest Sum](06-binary-search.md#8-split-array-largest-sum) | 🔴 Hard | minimize the max | <span class="co" data-co="google">Google</span> | <span data-sheet-ref="bs:split-array"></span> |
| 95 | [Find First and Last Position of Element in Sorted Array](06-binary-search.md#11-find-first-and-last-position-of-element-in-sorted-array) | 🟡 Medium | two lower bounds | <span class="co" data-co="meta">Meta</span> | <span data-sheet-ref="bs:first-last-position"></span> |
| 96 | [Find K Closest Elements](06-binary-search.md#14-find-k-closest-elements) | 🟡 Medium | binary search the window start | <span class="co" data-co="google">Google</span> | <span data-sheet-ref="bs:k-closest-elements"></span> |
| 97 | [Kth Smallest Element in a Sorted Matrix](06-binary-search.md#15-kth-smallest-element-in-a-sorted-matrix) | 🟡 Medium | binary search on value | <span class="co" data-co="google">Google</span> | <span data-sheet-ref="bs:kth-smallest-matrix"></span> |
| 98 | [Reverse Nodes in k-Group](07-linked-list.md#9-reverse-nodes-in-k-group) | 🔴 Hard | reverse segments | <span class="co" data-co="microsoft">Microsoft</span> | <span data-sheet-ref="ll:reverse-k-group"></span> |
| 99 | [Palindrome Linked List](07-linked-list.md#11-palindrome-linked-list) | 🟢 Easy | middle + reverse | <span class="co" data-co="microsoft">Microsoft</span> | <span data-sheet-ref="ll:palindrome-list"></span> |
| 100 | [Intersection of Two Linked Lists](07-linked-list.md#12-intersection-of-two-linked-lists) | 🟢 Easy | switch heads | <span class="co" data-co="microsoft">Microsoft</span> | <span data-sheet-ref="ll:intersection-two-lists"></span> |
| 101 | [Diameter of Binary Tree](08-trees.md#5-diameter-of-binary-tree) | 🟢 Easy | return one thing, record another | <span class="co" data-co="meta">Meta</span> | <span data-sheet-ref="tr:diameter"></span> |
| 102 | [Binary Tree Right Side View](08-trees.md#8-binary-tree-right-side-view) | 🟡 Medium | last node per level | <span class="co" data-co="meta">Meta</span> | <span data-sheet-ref="tr:right-side-view"></span> |
| 103 | [Binary Tree Vertical Order Traversal](08-trees.md#14-binary-tree-vertical-order-traversal) | 🟡 Medium | BFS + column index | <span class="co" data-co="meta">Meta</span> | <span data-sheet-ref="tr:vertical-order"></span> |
| 104 | [Range Sum of BST](08-trees.md#20-range-sum-of-bst) | 🟢 Easy | prune with BST order | <span class="co" data-co="meta">Meta</span> | <span data-sheet-ref="tr:range-sum-bst"></span> |
| 105 | [Binary Tree Zigzag Level Order Traversal](08-trees.md#21-binary-tree-zigzag-level-order-traversal) | 🟡 Medium | BFS + alternate direction | <span class="co" data-co="amazon">Amazon</span> | <span data-sheet-ref="tr:zigzag-level-order"></span> |
| 106 | [Binary Search Tree Iterator](08-trees.md#27-binary-search-tree-iterator) | 🟡 Medium | controlled inorder | <span class="co" data-co="ai-labs">AI labs</span> | <span data-sheet-ref="tr:bst-iterator"></span> |
| 107 | [Reorganize String](09-heaps.md#8-reorganize-string) | 🟡 Medium |  | <span class="co" data-co="amazon">Amazon</span> | <span data-sheet-ref="hp:reorganize-string"></span> |
| 108 | [Interval List Intersections](10-intervals.md#7-interval-list-intersections) | 🟡 Medium | two pointers over two lists | <span class="co" data-co="meta">Meta</span> | <span data-sheet-ref="iv:interval-intersections"></span> |
| 109 | [My Calendar I](10-intervals.md#9-my-calendar-i) | 🟡 Medium | TreeMap floor / ceiling | <span class="co" data-co="uber-airbnb">Uber/Airbnb</span> | <span data-sheet-ref="iv:my-calendar-i"></span> |
| 110 | [Employee Free Time](10-intervals.md#10-employee-free-time) | 🔴 Hard | merge all, then find gaps | <span class="co" data-co="uber-airbnb">Uber/Airbnb</span> | <span data-sheet-ref="iv:employee-free-time"></span> |
| 111 | [Letter Combinations of a Phone Number](11-backtracking.md#6-letter-combinations-of-a-phone-number) | 🟡 Medium | one choice per position | <span class="co" data-co="microsoft">Microsoft</span> | <span data-sheet-ref="bt:letter-combinations"></span> |
| 112 | [Word Search](11-backtracking.md#8-word-search) | 🟡 Medium | grid DFS + mark/unmark | <span class="co" data-co="microsoft">Microsoft</span> | <span data-sheet-ref="bt:word-search"></span> |
| 113 | [Expression Add Operators](11-backtracking.md#14-expression-add-operators) | 🔴 Hard | backtracking with "last term" | <span class="co" data-co="meta">Meta</span> | <span data-sheet-ref="bt:expression-add-operators"></span> |
| 114 | [Open the Lock](12-graphs.md#16-open-the-lock) | 🟡 Medium | BFS over states | <span class="co" data-co="google">Google</span> | <span data-sheet-ref="gr:open-the-lock"></span> |
| 115 | [Making A Large Island](12-graphs.md#19-making-a-large-island) | 🔴 Hard | label islands, then try each 0 | <span class="co" data-co="meta">Meta</span> | <span data-sheet-ref="gr:making-large-island"></span> |
| 116 | [Swim in Rising Water](13-advanced-graphs.md#2-swim-in-rising-water) | 🔴 Hard | Dijkstra on max-of-path | <span class="co" data-co="google">Google</span> | <span data-sheet-ref="ag:swim-rising-water"></span> |
| 117 | [Min Cost to Connect All Points](13-advanced-graphs.md#4-min-cost-to-connect-all-points) | 🟡 Medium | Prim's MST (dense) | <span class="co" data-co="amazon">Amazon</span> | <span data-sheet-ref="ag:min-cost-connect"></span> |
| 118 | [Critical Connections in a Network](13-advanced-graphs.md#12-critical-connections-in-a-network) | 🔴 Hard | bridges (Tarjan low-link) | <span class="co" data-co="amazon">Amazon</span> | <span data-sheet-ref="ag:critical-connections"></span> |
| 119 | [Russian Doll Envelopes](14-dp-1d.md#18-russian-doll-envelopes) | 🔴 Hard | sort trick + LIS in n log n | <span class="co" data-co="google">Google</span> | <span data-sheet-ref="d1:russian-doll-envelopes"></span> |
| 120 | [Longest Increasing Path in a Matrix](15-dp-2d.md#8-longest-increasing-path-in-a-matrix) | 🔴 Hard | DFS + memo on a DAG | <span class="co" data-co="google">Google</span> | <span data-sheet-ref="d2:longest-increasing-path"></span> |
| 121 | [Burst Balloons](15-dp-2d.md#9-burst-balloons) | 🔴 Hard | interval DP: last action | <span class="co" data-co="google">Google</span> | <span data-sheet-ref="d2:burst-balloons"></span> |
| 122 | [Maximal Square](15-dp-2d.md#13-maximal-square) | 🟡 Medium | min of three neighbors | <span class="co" data-co="google">Google</span> | <span data-sheet-ref="d2:maximal-square"></span> |
| 123 | [Candy](16-greedy.md#13-candy) | 🔴 Hard | two passes | <span class="co" data-co="bloomberg">Bloomberg</span> | <span data-sheet-ref="gd:candy"></span> |
| 124 | [Search Suggestions System](17-tries.md#6-search-suggestions-system) | 🟡 Medium | sorted + binary search (or trie) | <span class="co" data-co="amazon">Amazon</span> | <span data-sheet-ref="tt:search-suggestions"></span> |
| 125 | [Missing Number](18-bits-math.md#5-missing-number) | 🟢 Easy | XOR with indices | <span class="co" data-co="microsoft">Microsoft</span> | <span data-sheet-ref="bm:missing-number"></span> |
| 126 | [Pow(x, n)](18-bits-math.md#7-powx-n) | 🟡 Medium | fast exponentiation | <span class="co" data-co="meta">Meta</span> | <span data-sheet-ref="bm:pow"></span> |
| 127 | [Set Matrix Zeroes](18-bits-math.md#10-set-matrix-zeroes) | 🟡 Medium | use row 0 / col 0 as markers | <span class="co" data-co="microsoft">Microsoft</span> | <span data-sheet-ref="bm:set-matrix-zeroes"></span> |
| 128 | [Add Binary](18-bits-math.md#11-add-binary) | 🟢 Easy | digit-by-digit with carry | <span class="co" data-co="meta">Meta</span> | <span data-sheet-ref="bm:add-binary"></span> |
| 129 | [Count Primes](18-bits-math.md#15-count-primes) | 🟡 Medium | Sieve of Eratosthenes | <span class="co" data-co="apple">Apple</span> | <span data-sheet-ref="bm:count-primes"></span> |
| 130 | [Multiply Strings](18-bits-math.md#16-multiply-strings) | 🟡 Medium | grade-school multiplication | <span class="co" data-co="microsoft">Microsoft</span> | <span data-sheet-ref="bm:multiply-strings"></span> |
| 131 | [LFU Cache](19-design.md#2-lfu-cache) | 🔴 Hard | frequency buckets of LRU lists | <span class="co" data-co="ai-labs">AI labs</span> | <span data-sheet-ref="ds:lfu-cache"></span> |
| 132 | [In-Memory Database (progressive, 4 levels)](19-design.md#7-in-memory-database-progressive-4-levels) | 🔴 Hard | multi-level OA format | <span class="co" data-co="ai-labs">AI labs</span> | <span data-sheet-ref="ds:in-memory-db"></span> |
| 133 | [Design Browser History](19-design.md#10-design-browser-history) | 🟡 Medium | array + cursor + logical end | <span class="co" data-co="bloomberg">Bloomberg</span> | <span data-sheet-ref="ds:browser-history"></span> |
| 134 | [Design Tic-Tac-Toe](19-design.md#12-design-tic-tac-toe) | 🟡 Medium | running line sums | <span class="co" data-co="microsoft">Microsoft</span> | <span data-sheet-ref="ds:tic-tac-toe"></span> |
| 135 | [Design Twitter](19-design.md#13-design-twitter) | 🟡 Medium | k-way merge of feeds | <span class="co" data-co="bloomberg">Bloomberg</span> | <span data-sheet-ref="ds:design-twitter"></span> |
| 136 | [Roman to Integer](20-strings.md#1-roman-to-integer) | 🟢 Easy | look one ahead | <span class="co" data-co="microsoft">Microsoft</span> | <span data-sheet-ref="sg:roman-to-integer"></span> |
| 137 | [Integer to Roman](20-strings.md#2-integer-to-roman) | 🟡 Medium | greedy over a value table | <span class="co" data-co="microsoft">Microsoft</span> | <span data-sheet-ref="sg:integer-to-roman"></span> |
| 138 | [Reverse Words in a String](20-strings.md#3-reverse-words-in-a-string) | 🟡 Medium | manual tokenizing | <span class="co" data-co="microsoft">Microsoft</span> | <span data-sheet-ref="sg:reverse-words"></span> |
| 139 | [String to Integer (atoi)](20-strings.md#6-string-to-integer-atoi) | 🟡 Medium | parsing + overflow clamp | <span class="co" data-co="microsoft">Microsoft</span> | <span data-sheet-ref="sg:atoi"></span> |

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

!!! quip "Before you go"
    No companies were harmed in the making of this list. Several problem tags were cross-referenced quite aggressively.

---

**Back to:** [Sheet overview](index.md)
