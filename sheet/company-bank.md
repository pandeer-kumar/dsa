# Company Question Bank

Which problems each company is **reported** to ask most, mapped to the full solution in this sheet. Every link opens a problem with hints, an approach and a tested Java solution, so you learn from it instead of just seeing a title.

!!! warning "How these lists were made"
    Compiled from public company-tag trackers and candidate reports (2025–2026). Frequencies change every quarter, so treat these as *likely*, not guaranteed. The bigger the overlap between a company's list and the [Top 50](#top-50-across-companies), the more the core sheet already covers you.

**Status column:** ✅ means you ticked it on its topic page (saved in this browser).

**Jump to:** [Top 50 across companies](#top-50-across-companies) · [Google](#google) · [Meta](#meta) · [Amazon](#amazon) · [Microsoft](#microsoft) · [Apple](#apple) · [Bloomberg](#bloomberg) · [Uber, Airbnb & marketplaces](#uber-airbnb-marketplaces) · [AI labs & AI startups](#ai-labs-ai-startups-openai-anthropic-and-others)

---

## Top 50 across companies

The problems that show up in the most companies' reported lists. If you only have two weeks, do these.

| # | Problem | Difficulty | Pattern | Topic | Status |
|---|---|---|---|---|---|
| 1 | [Two Sum](01-arrays-hashing.md#3-two-sum) | 🟢 Easy | HashMap complement | Arrays & Hashing | <span data-sheet-ref="ah:two-sum"></span> |
| 2 | [LRU Cache](19-design.md#1-lru-cache) | 🟡 Medium | HashMap + doubly linked list | Design | <span data-sheet-ref="ds:lru-cache"></span> |
| 3 | [Merge Intervals](10-intervals.md#1-merge-intervals) | 🟡 Medium | sort by start | Intervals | <span data-sheet-ref="iv:merge"></span> |
| 4 | [Longest Substring Without Repeating Characters](03-sliding-window.md#2-longest-substring-without-repeating-characters) | 🟡 Medium | variable window + last index | Sliding Window | <span data-sheet-ref="sw:longest-no-repeat"></span> |
| 5 | [Valid Parentheses](05-stack.md#1-valid-parentheses) | 🟢 Easy | matching stack | Stack | <span data-sheet-ref="st:valid-parentheses"></span> |
| 6 | [Best Time to Buy and Sell Stock](03-sliding-window.md#1-best-time-to-buy-and-sell-stock) | 🟢 Easy | running minimum | Sliding Window | <span data-sheet-ref="sw:best-time-stock"></span> |
| 7 | [Number of Islands](12-graphs.md#1-number-of-islands) | 🟡 Medium | flood fill | Graphs | <span data-sheet-ref="gr:islands"></span> |
| 8 | [Trapping Rain Water](02-two-pointers.md#9-trapping-rain-water) | 🔴 Hard | two pointers with running max | Two Pointers | <span data-sheet-ref="tp:trapping-rain-water"></span> |
| 9 | [3Sum](02-two-pointers.md#3-3sum) | 🟡 Medium | sort + fix one + two pointers | Two Pointers | <span data-sheet-ref="tp:3sum"></span> |
| 10 | [Group Anagrams](01-arrays-hashing.md#4-group-anagrams) | 🟡 Medium | canonical key | Arrays & Hashing | <span data-sheet-ref="ah:group-anagrams"></span> |
| 11 | [Product of Array Except Self](01-arrays-hashing.md#6-product-of-array-except-self) | 🟡 Medium | prefix × suffix | Arrays & Hashing | <span data-sheet-ref="ah:product-except-self"></span> |
| 12 | [Top K Frequent Elements](01-arrays-hashing.md#5-top-k-frequent-elements) | 🟡 Medium | bucket sort | Arrays & Hashing | <span data-sheet-ref="ah:top-k-frequent"></span> |
| 13 | [Merge k Sorted Lists](07-linked-list.md#8-merge-k-sorted-lists) | 🔴 Hard | min-heap of heads | Linked Lists | <span data-sheet-ref="ll:merge-k"></span> |
| 14 | [Add Two Numbers](07-linked-list.md#6-add-two-numbers) | 🟡 Medium | digit-by-digit with carry | Linked Lists | <span data-sheet-ref="ll:add-two-numbers"></span> |
| 15 | [Median of Two Sorted Arrays](06-binary-search.md#9-median-of-two-sorted-arrays) | 🔴 Hard | binary search a partition | Binary Search | <span data-sheet-ref="bs:median-two-arrays"></span> |
| 16 | [Longest Palindromic Substring](14-dp-1d.md#11-longest-palindromic-substring) | 🟡 Medium | expand around center | DP 1D | <span data-sheet-ref="d1:longest-palindromic-substring"></span> |
| 17 | [Container With Most Water](02-two-pointers.md#4-container-with-most-water) | 🟡 Medium | greedy squeeze | Two Pointers | <span data-sheet-ref="tp:container-water"></span> |
| 18 | [Search in Rotated Sorted Array](06-binary-search.md#5-search-in-rotated-sorted-array) | 🟡 Medium | which half is sorted? | Binary Search | <span data-sheet-ref="bs:search-rotated"></span> |
| 19 | [Kth Largest Element in an Array](09-heaps.md#4-kth-largest-element-in-an-array) | 🟡 Medium | quickselect | Heaps | <span data-sheet-ref="hp:kth-largest-array"></span> |
| 20 | [Course Schedule](12-graphs.md#7-course-schedule) | 🟡 Medium | cycle detection (Kahn) | Graphs | <span data-sheet-ref="gr:course-schedule"></span> |
| 21 | [Word Ladder](12-graphs.md#12-word-ladder) | 🔴 Hard | implicit graph BFS | Graphs | <span data-sheet-ref="gr:word-ladder"></span> |
| 22 | [Minimum Window Substring](03-sliding-window.md#6-minimum-window-substring) | 🔴 Hard | shortest valid window | Sliding Window | <span data-sheet-ref="sw:min-window"></span> |
| 23 | [Subarray Sum Equals K](04-prefix-sums.md#2-subarray-sum-equals-k) | 🟡 Medium | prefix + count map | Prefix Sums | <span data-sheet-ref="ps:subarray-sum-k"></span> |
| 24 | [Merge Two Sorted Lists](07-linked-list.md#2-merge-two-sorted-lists) | 🟢 Easy | dummy head | Linked Lists | <span data-sheet-ref="ll:merge-two"></span> |
| 25 | [Reverse Linked List](07-linked-list.md#1-reverse-linked-list) | 🟢 Easy | in-place reversal | Linked Lists | <span data-sheet-ref="ll:reverse"></span> |
| 26 | [Lowest Common Ancestor of a Binary Tree](08-trees.md#13-lowest-common-ancestor-of-a-binary-tree) | 🟡 Medium | bottom-up search | Trees | <span data-sheet-ref="tr:lca"></span> |
| 27 | [Binary Tree Level Order Traversal](08-trees.md#7-binary-tree-level-order-traversal) | 🟡 Medium | BFS by level | Trees | <span data-sheet-ref="tr:level-order"></span> |
| 28 | [Serialize and Deserialize Binary Tree](08-trees.md#17-serialize-and-deserialize-binary-tree) | 🔴 Hard | preorder with null markers | Trees | <span data-sheet-ref="tr:serialize"></span> |
| 29 | [Word Break](14-dp-1d.md#8-word-break) | 🟡 Medium | prefix reachable | DP 1D | <span data-sheet-ref="d1:word-break"></span> |
| 30 | [Coin Change](14-dp-1d.md#6-coin-change) | 🟡 Medium | unbounded knapsack (min) | DP 1D | <span data-sheet-ref="d1:coin-change"></span> |
| 31 | [Rotting Oranges](12-graphs.md#4-rotting-oranges) | 🟡 Medium | multi-source BFS | Graphs | <span data-sheet-ref="gr:rotting-oranges"></span> |
| 32 | [Meeting Rooms II](10-intervals.md#5-meeting-rooms-ii) | 🟡 Medium | sweep line / heap of ends | Intervals | <span data-sheet-ref="iv:meeting-rooms-ii"></span> |
| 33 | [Find Median from Data Stream](09-heaps.md#6-find-median-from-data-stream) | 🔴 Hard | two heaps | Heaps | <span data-sheet-ref="hp:median-stream"></span> |
| 34 | [Copy List with Random Pointer](07-linked-list.md#7-copy-list-with-random-pointer) | 🟡 Medium | old → new map | Linked Lists | <span data-sheet-ref="ll:copy-random"></span> |
| 35 | [Jump Game](16-greedy.md#2-jump-game) | 🟡 Medium | farthest reach | Greedy | <span data-sheet-ref="gd:jump-game"></span> |
| 36 | [Maximum Subarray](16-greedy.md#1-maximum-subarray) | 🟡 Medium | Kadane | Greedy | <span data-sheet-ref="gd:max-subarray"></span> |
| 37 | [Spiral Matrix](18-bits-math.md#9-spiral-matrix) | 🟡 Medium | shrinking boundaries | Bits & Math | <span data-sheet-ref="bm:spiral-matrix"></span> |
| 38 | [Rotate Image](18-bits-math.md#8-rotate-image) | 🟡 Medium | transpose + reverse rows | Bits & Math | <span data-sheet-ref="bm:rotate-image"></span> |
| 39 | [Sliding Window Maximum](03-sliding-window.md#7-sliding-window-maximum) | 🔴 Hard | monotonic deque | Sliding Window | <span data-sheet-ref="sw:window-max"></span> |
| 40 | [Decode String](05-stack.md#6-decode-string) | 🟡 Medium | stack of contexts | Stack | <span data-sheet-ref="st:decode-string"></span> |
| 41 | [Next Permutation](02-two-pointers.md#8-next-permutation) | 🟡 Medium | scan from right + reverse | Two Pointers | <span data-sheet-ref="tp:next-permutation"></span> |
| 42 | [Validate Binary Search Tree](08-trees.md#10-validate-binary-search-tree) | 🟡 Medium | top-down range | Trees | <span data-sheet-ref="tr:validate-bst"></span> |
| 43 | [Generate Parentheses](11-backtracking.md#7-generate-parentheses) | 🟡 Medium | constrained choices | Backtracking | <span data-sheet-ref="bt:generate-parentheses"></span> |
| 44 | [Edit Distance](15-dp-2d.md#7-edit-distance) | 🟡 Medium | insert / delete / replace | DP 2D | <span data-sheet-ref="d2:edit-distance"></span> |
| 45 | [Insert Delete GetRandom O(1)](19-design.md#3-insert-delete-getrandom-o1) | 🟡 Medium | array + index map, swap-remove | Design | <span data-sheet-ref="ds:randomized-set"></span> |
| 46 | [Time Based Key-Value Store](06-binary-search.md#7-time-based-key-value-store) | 🟡 Medium | TreeMap floor / binary search | Binary Search | <span data-sheet-ref="bs:time-kv"></span> |
| 47 | [Daily Temperatures](05-stack.md#4-daily-temperatures) | 🟡 Medium | monotonic stack: next greater | Stack | <span data-sheet-ref="st:daily-temperatures"></span> |
| 48 | [Asteroid Collision](05-stack.md#7-asteroid-collision) | 🟡 Medium | simulation stack | Stack | <span data-sheet-ref="st:asteroid-collision"></span> |
| 49 | [Clone Graph](12-graphs.md#3-clone-graph) | 🟡 Medium | DFS + old→new map | Graphs | <span data-sheet-ref="gr:clone-graph"></span> |
| 50 | [Alien Dictionary](13-advanced-graphs.md#7-alien-dictionary) | 🔴 Hard | build graph + topological sort | Advanced Graphs | <span data-sheet-ref="ag:alien-dictionary"></span> |

---

## Google

Reported emphasis: graphs (BFS/DFS, topological sort, Dijkstra), DP, and follow-ups that change constraints mid-problem. Expect to discuss trade-offs and to write clean, tested code. An AI-assisted round focused on reading and debugging is being piloted.

| # | Problem | Difficulty | Pattern | Topic | Status |
|---|---|---|---|---|---|
| 1 | [Longest Substring Without Repeating Characters](03-sliding-window.md#2-longest-substring-without-repeating-characters) | 🟡 Medium | variable window + last index | Sliding Window | <span data-sheet-ref="sw:longest-no-repeat"></span> |
| 2 | [Median of Two Sorted Arrays](06-binary-search.md#9-median-of-two-sorted-arrays) | 🔴 Hard | binary search a partition | Binary Search | <span data-sheet-ref="bs:median-two-arrays"></span> |
| 3 | [Trapping Rain Water](02-two-pointers.md#9-trapping-rain-water) | 🔴 Hard | two pointers with running max | Two Pointers | <span data-sheet-ref="tp:trapping-rain-water"></span> |
| 4 | [Merge Intervals](10-intervals.md#1-merge-intervals) | 🟡 Medium | sort by start | Intervals | <span data-sheet-ref="iv:merge"></span> |
| 5 | [Word Ladder](12-graphs.md#12-word-ladder) | 🔴 Hard | implicit graph BFS | Graphs | <span data-sheet-ref="gr:word-ladder"></span> |
| 6 | [Alien Dictionary](13-advanced-graphs.md#7-alien-dictionary) | 🔴 Hard | build graph + topological sort | Advanced Graphs | <span data-sheet-ref="ag:alien-dictionary"></span> |
| 7 | [Course Schedule II](12-graphs.md#8-course-schedule-ii) | 🟡 Medium | topological order | Graphs | <span data-sheet-ref="gr:course-schedule-ii"></span> |
| 8 | [Number of Islands](12-graphs.md#1-number-of-islands) | 🟡 Medium | flood fill | Graphs | <span data-sheet-ref="gr:islands"></span> |
| 9 | [Longest Increasing Path in a Matrix](15-dp-2d.md#8-longest-increasing-path-in-a-matrix) | 🔴 Hard | DFS + memo on a DAG | DP 2D | <span data-sheet-ref="d2:longest-increasing-path"></span> |
| 10 | [Edit Distance](15-dp-2d.md#7-edit-distance) | 🟡 Medium | insert / delete / replace | DP 2D | <span data-sheet-ref="d2:edit-distance"></span> |
| 11 | [Burst Balloons](15-dp-2d.md#9-burst-balloons) | 🔴 Hard | interval DP: last action | DP 2D | <span data-sheet-ref="d2:burst-balloons"></span> |
| 12 | [Split Array Largest Sum](06-binary-search.md#8-split-array-largest-sum) | 🔴 Hard | minimize the max | Binary Search | <span data-sheet-ref="bs:split-array"></span> |
| 13 | [Time Based Key-Value Store](06-binary-search.md#7-time-based-key-value-store) | 🟡 Medium | TreeMap floor / binary search | Binary Search | <span data-sheet-ref="bs:time-kv"></span> |
| 14 | [Snapshot Array](19-design.md#5-snapshot-array) | 🟡 Medium | per-index history + floor lookup | Design | <span data-sheet-ref="ds:snapshot-array"></span> |
| 15 | [Logger Rate Limiter](19-design.md#9-logger-rate-limiter) | 🟢 Easy | last-allowed timestamp | Design | <span data-sheet-ref="ds:logger-rate-limiter"></span> |
| 16 | [Design Hit Counter](19-design.md#4-design-hit-counter) | 🟡 Medium | circular buckets | Design | <span data-sheet-ref="ds:hit-counter"></span> |
| 17 | [Text Justification](20-strings.md#9-text-justification) | 🔴 Hard | greedy lines + careful spacing | Strings | <span data-sheet-ref="sg:text-justification"></span> |
| 18 | [Decode String](05-stack.md#6-decode-string) | 🟡 Medium | stack of contexts | Stack | <span data-sheet-ref="st:decode-string"></span> |
| 19 | [Evaluate Division](12-graphs.md#18-evaluate-division) | 🟡 Medium | weighted graph search | Graphs | <span data-sheet-ref="gr:evaluate-division"></span> |
| 20 | [Bus Routes](13-advanced-graphs.md#10-bus-routes) | 🔴 Hard | BFS over routes, not stops | Advanced Graphs | <span data-sheet-ref="ag:bus-routes"></span> |
| 21 | [Swim in Rising Water](13-advanced-graphs.md#2-swim-in-rising-water) | 🔴 Hard | Dijkstra on max-of-path | Advanced Graphs | <span data-sheet-ref="ag:swim-rising-water"></span> |
| 22 | [Cheapest Flights Within K Stops](13-advanced-graphs.md#3-cheapest-flights-within-k-stops) | 🟡 Medium | Bellman-Ford, k+1 rounds | Advanced Graphs | <span data-sheet-ref="ag:cheapest-flights"></span> |
| 23 | [Network Delay Time](13-advanced-graphs.md#1-network-delay-time) | 🟡 Medium | Dijkstra | Advanced Graphs | <span data-sheet-ref="ag:network-delay"></span> |
| 24 | [Minimum Window Substring](03-sliding-window.md#6-minimum-window-substring) | 🔴 Hard | shortest valid window | Sliding Window | <span data-sheet-ref="sw:min-window"></span> |
| 25 | [Sliding Window Maximum](03-sliding-window.md#7-sliding-window-maximum) | 🔴 Hard | monotonic deque | Sliding Window | <span data-sheet-ref="sw:window-max"></span> |
| 26 | [Find Median from Data Stream](09-heaps.md#6-find-median-from-data-stream) | 🔴 Hard | two heaps | Heaps | <span data-sheet-ref="hp:median-stream"></span> |
| 27 | [Range Sum Query 2D – Immutable](04-prefix-sums.md#6-range-sum-query-2d-immutable) | 🟡 Medium | 2D prefix / inclusion-exclusion | Prefix Sums | <span data-sheet-ref="ps:range-sum-2d"></span> |
| 28 | [Max Consecutive Ones III](03-sliding-window.md#5-max-consecutive-ones-iii) | 🟡 Medium | window with ≤ k bad items | Sliding Window | <span data-sheet-ref="sw:max-ones-iii"></span> |
| 29 | [Next Permutation](02-two-pointers.md#8-next-permutation) | 🟡 Medium | scan from right + reverse | Two Pointers | <span data-sheet-ref="tp:next-permutation"></span> |
| 30 | [Path With Minimum Effort](13-advanced-graphs.md#8-path-with-minimum-effort) | 🟡 Medium | Dijkstra with max instead of sum | Advanced Graphs | <span data-sheet-ref="ag:path-minimum-effort"></span> |
| 31 | [Open the Lock](12-graphs.md#16-open-the-lock) | 🟡 Medium | BFS over states | Graphs | <span data-sheet-ref="gr:open-the-lock"></span> |
| 32 | [Random Pick with Weight](04-prefix-sums.md#5-random-pick-with-weight) | 🟡 Medium | prefix + binary search | Prefix Sums | <span data-sheet-ref="ps:random-pick-weight"></span> |
| 33 | [Kth Smallest Element in a Sorted Matrix](06-binary-search.md#15-kth-smallest-element-in-a-sorted-matrix) | 🟡 Medium | binary search on value | Binary Search | <span data-sheet-ref="bs:kth-smallest-matrix"></span> |
| 34 | [Find K Closest Elements](06-binary-search.md#14-find-k-closest-elements) | 🟡 Medium | binary search the window start | Binary Search | <span data-sheet-ref="bs:k-closest-elements"></span> |
| 35 | [Game of Life](18-bits-math.md#17-game-of-life) | 🟡 Medium | in-place with 2-bit states | Bits & Math | <span data-sheet-ref="bm:game-of-life"></span> |
| 36 | [Word Search II](17-tries.md#3-word-search-ii) | 🔴 Hard | trie-guided grid DFS | Tries | <span data-sheet-ref="tt:word-search-ii"></span> |
| 37 | [Reconstruct Itinerary](13-advanced-graphs.md#11-reconstruct-itinerary) | 🔴 Hard | Eulerian path (Hierholzer) | Advanced Graphs | <span data-sheet-ref="ag:reconstruct-itinerary"></span> |
| 38 | [Insert Delete GetRandom O(1)](19-design.md#3-insert-delete-getrandom-o1) | 🟡 Medium | array + index map, swap-remove | Design | <span data-sheet-ref="ds:randomized-set"></span> |
| 39 | [Maximal Square](15-dp-2d.md#13-maximal-square) | 🟡 Medium | min of three neighbors | DP 2D | <span data-sheet-ref="d2:maximal-square"></span> |
| 40 | [Russian Doll Envelopes](14-dp-1d.md#18-russian-doll-envelopes) | 🔴 Hard | sort trick + LIS in n log n | DP 1D | <span data-sheet-ref="d1:russian-doll-envelopes"></span> |

---

## Meta

Reported emphasis: speed. Two mediums in 35–40 minutes, a recurring set of favorites, and follow-ups like "now do it in O(1) space". One onsite coding round is now AI-assisted (since late 2025).

| # | Problem | Difficulty | Pattern | Topic | Status |
|---|---|---|---|---|---|
| 1 | [Valid Palindrome II](02-two-pointers.md#7-valid-palindrome-ii) | 🟢 Easy | two pointers + one skip | Two Pointers | <span data-sheet-ref="tp:valid-palindrome-ii"></span> |
| 2 | [Minimum Remove to Make Valid Parentheses](05-stack.md#8-minimum-remove-to-make-valid-parentheses) | 🟡 Medium | index stack | Stack | <span data-sheet-ref="st:min-remove-parens"></span> |
| 3 | [Basic Calculator II](05-stack.md#9-basic-calculator-ii) | 🟡 Medium | precedence with a stack | Stack | <span data-sheet-ref="st:basic-calculator-ii"></span> |
| 4 | [Binary Tree Vertical Order Traversal](08-trees.md#14-binary-tree-vertical-order-traversal) | 🟡 Medium | BFS + column index | Trees | <span data-sheet-ref="tr:vertical-order"></span> |
| 5 | [Random Pick with Weight](04-prefix-sums.md#5-random-pick-with-weight) | 🟡 Medium | prefix + binary search | Prefix Sums | <span data-sheet-ref="ps:random-pick-weight"></span> |
| 6 | [Pow(x, n)](18-bits-math.md#7-powx-n) | 🟡 Medium | fast exponentiation | Bits & Math | <span data-sheet-ref="bm:pow"></span> |
| 7 | [Lowest Common Ancestor of a Binary Tree](08-trees.md#13-lowest-common-ancestor-of-a-binary-tree) | 🟡 Medium | bottom-up search | Trees | <span data-sheet-ref="tr:lca"></span> |
| 8 | [Kth Largest Element in an Array](09-heaps.md#4-kth-largest-element-in-an-array) | 🟡 Medium | quickselect | Heaps | <span data-sheet-ref="hp:kth-largest-array"></span> |
| 9 | [K Closest Points to Origin](09-heaps.md#3-k-closest-points-to-origin) | 🟡 Medium | max-heap of size k | Heaps | <span data-sheet-ref="hp:k-closest"></span> |
| 10 | [Merge Intervals](10-intervals.md#1-merge-intervals) | 🟡 Medium | sort by start | Intervals | <span data-sheet-ref="iv:merge"></span> |
| 11 | [Subarray Sum Equals K](04-prefix-sums.md#2-subarray-sum-equals-k) | 🟡 Medium | prefix + count map | Prefix Sums | <span data-sheet-ref="ps:subarray-sum-k"></span> |
| 12 | [Dot Product of Two Sparse Vectors](01-arrays-hashing.md#19-dot-product-of-two-sparse-vectors) | 🟡 Medium | store non-zeros only | Arrays & Hashing | <span data-sheet-ref="ah:sparse-vector-dot"></span> |
| 13 | [Valid Word Abbreviation](02-two-pointers.md#13-valid-word-abbreviation) | 🟢 Easy | two pointers + parsing | Two Pointers | <span data-sheet-ref="tp:valid-word-abbreviation"></span> |
| 14 | [Range Sum of BST](08-trees.md#20-range-sum-of-bst) | 🟢 Easy | prune with BST order | Trees | <span data-sheet-ref="tr:range-sum-bst"></span> |
| 15 | [Custom Sort String](01-arrays-hashing.md#18-custom-sort-string) | 🟡 Medium | counting sort | Arrays & Hashing | <span data-sheet-ref="ah:custom-sort-string"></span> |
| 16 | [Exclusive Time of Functions](05-stack.md#16-exclusive-time-of-functions) | 🟡 Medium | call stack simulation | Stack | <span data-sheet-ref="st:exclusive-time"></span> |
| 17 | [Interval List Intersections](10-intervals.md#7-interval-list-intersections) | 🟡 Medium | two pointers over two lists | Intervals | <span data-sheet-ref="iv:interval-intersections"></span> |
| 18 | [Find Peak Element](06-binary-search.md#6-find-peak-element) | 🟡 Medium | binary search on slope | Binary Search | <span data-sheet-ref="bs:find-peak"></span> |
| 19 | [Diameter of Binary Tree](08-trees.md#5-diameter-of-binary-tree) | 🟢 Easy | return one thing, record another | Trees | <span data-sheet-ref="tr:diameter"></span> |
| 20 | [Binary Tree Right Side View](08-trees.md#8-binary-tree-right-side-view) | 🟡 Medium | last node per level | Trees | <span data-sheet-ref="tr:right-side-view"></span> |
| 21 | [Number of Islands](12-graphs.md#1-number-of-islands) | 🟡 Medium | flood fill | Graphs | <span data-sheet-ref="gr:islands"></span> |
| 22 | [Making A Large Island](12-graphs.md#19-making-a-large-island) | 🔴 Hard | label islands, then try each 0 | Graphs | <span data-sheet-ref="gr:making-large-island"></span> |
| 23 | [Shortest Path in Binary Matrix](12-graphs.md#11-shortest-path-in-binary-matrix) | 🟡 Medium | BFS, 8 directions | Graphs | <span data-sheet-ref="gr:shortest-path-binary"></span> |
| 24 | [Flatten Nested List Iterator](19-design.md#6-flatten-nested-list-iterator) | 🟡 Medium | lazy iterator with a stack | Design | <span data-sheet-ref="ds:nested-iterator"></span> |
| 25 | [Copy List with Random Pointer](07-linked-list.md#7-copy-list-with-random-pointer) | 🟡 Medium | old → new map | Linked Lists | <span data-sheet-ref="ll:copy-random"></span> |
| 26 | [Simplify Path](05-stack.md#15-simplify-path) | 🟡 Medium | stack of directory names | Stack | <span data-sheet-ref="st:simplify-path"></span> |
| 27 | [Add Binary](18-bits-math.md#11-add-binary) | 🟢 Easy | digit-by-digit with carry | Bits & Math | <span data-sheet-ref="bm:add-binary"></span> |
| 28 | [Top K Frequent Elements](01-arrays-hashing.md#5-top-k-frequent-elements) | 🟡 Medium | bucket sort | Arrays & Hashing | <span data-sheet-ref="ah:top-k-frequent"></span> |
| 29 | [Expression Add Operators](11-backtracking.md#14-expression-add-operators) | 🔴 Hard | backtracking with "last term" | Backtracking | <span data-sheet-ref="bt:expression-add-operators"></span> |
| 30 | [Continuous Subarray Sum](04-prefix-sums.md#3-continuous-subarray-sum) | 🟡 Medium | prefix mod k | Prefix Sums | <span data-sheet-ref="ps:continuous-subarray-sum"></span> |
| 31 | [Accounts Merge](13-advanced-graphs.md#6-accounts-merge) | 🟡 Medium | Union-Find on emails | Advanced Graphs | <span data-sheet-ref="ag:accounts-merge"></span> |
| 32 | [Clone Graph](12-graphs.md#3-clone-graph) | 🟡 Medium | DFS + old→new map | Graphs | <span data-sheet-ref="gr:clone-graph"></span> |
| 33 | [Merge k Sorted Lists](07-linked-list.md#8-merge-k-sorted-lists) | 🔴 Hard | min-heap of heads | Linked Lists | <span data-sheet-ref="ll:merge-k"></span> |
| 34 | [Minimum Window Substring](03-sliding-window.md#6-minimum-window-substring) | 🔴 Hard | shortest valid window | Sliding Window | <span data-sheet-ref="sw:min-window"></span> |
| 35 | [Next Permutation](02-two-pointers.md#8-next-permutation) | 🟡 Medium | scan from right + reverse | Two Pointers | <span data-sheet-ref="tp:next-permutation"></span> |
| 36 | [Valid Palindrome](02-two-pointers.md#1-valid-palindrome) | 🟢 Easy | converging pointers | Two Pointers | <span data-sheet-ref="tp:valid-palindrome"></span> |
| 37 | [Two Sum](01-arrays-hashing.md#3-two-sum) | 🟢 Easy | HashMap complement | Arrays & Hashing | <span data-sheet-ref="ah:two-sum"></span> |
| 38 | [LRU Cache](19-design.md#1-lru-cache) | 🟡 Medium | HashMap + doubly linked list | Design | <span data-sheet-ref="ds:lru-cache"></span> |
| 39 | [All Nodes Distance K in Binary Tree](08-trees.md#24-all-nodes-distance-k-in-binary-tree) | 🟡 Medium | tree → graph, then BFS | Trees | <span data-sheet-ref="tr:distance-k"></span> |
| 40 | [Insert Delete GetRandom O(1)](19-design.md#3-insert-delete-getrandom-o1) | 🟡 Medium | array + index map, swap-remove | Design | <span data-sheet-ref="ds:randomized-set"></span> |
| 41 | [Basic Calculator](05-stack.md#18-basic-calculator) | 🔴 Hard | stack of (result, sign) | Stack | <span data-sheet-ref="st:basic-calculator"></span> |
| 42 | [Find First and Last Position of Element in Sorted Array](06-binary-search.md#11-find-first-and-last-position-of-element-in-sorted-array) | 🟡 Medium | two lower bounds | Binary Search | <span data-sheet-ref="bs:first-last-position"></span> |

---

## Amazon

Reported emphasis: trees and BFS (shortest paths), heaps/top-K, and practical framing ("warehouse", "delivery", "autocomplete"). Leadership Principles questions in every round, so prepare stories alongside code.

| # | Problem | Difficulty | Pattern | Topic | Status |
|---|---|---|---|---|---|
| 1 | [Two Sum](01-arrays-hashing.md#3-two-sum) | 🟢 Easy | HashMap complement | Arrays & Hashing | <span data-sheet-ref="ah:two-sum"></span> |
| 2 | [LRU Cache](19-design.md#1-lru-cache) | 🟡 Medium | HashMap + doubly linked list | Design | <span data-sheet-ref="ds:lru-cache"></span> |
| 3 | [Number of Islands](12-graphs.md#1-number-of-islands) | 🟡 Medium | flood fill | Graphs | <span data-sheet-ref="gr:islands"></span> |
| 4 | [Rotting Oranges](12-graphs.md#4-rotting-oranges) | 🟡 Medium | multi-source BFS | Graphs | <span data-sheet-ref="gr:rotting-oranges"></span> |
| 5 | [Merge Intervals](10-intervals.md#1-merge-intervals) | 🟡 Medium | sort by start | Intervals | <span data-sheet-ref="iv:merge"></span> |
| 6 | [Top K Frequent Words](09-heaps.md#7-top-k-frequent-words) | 🟡 Medium | size-k heap with a tie-break | Heaps | <span data-sheet-ref="hp:top-k-frequent-words"></span> |
| 7 | [Top K Frequent Elements](01-arrays-hashing.md#5-top-k-frequent-elements) | 🟡 Medium | bucket sort | Arrays & Hashing | <span data-sheet-ref="ah:top-k-frequent"></span> |
| 8 | [K Closest Points to Origin](09-heaps.md#3-k-closest-points-to-origin) | 🟡 Medium | max-heap of size k | Heaps | <span data-sheet-ref="hp:k-closest"></span> |
| 9 | [Merge k Sorted Lists](07-linked-list.md#8-merge-k-sorted-lists) | 🔴 Hard | min-heap of heads | Linked Lists | <span data-sheet-ref="ll:merge-k"></span> |
| 10 | [Word Ladder](12-graphs.md#12-word-ladder) | 🔴 Hard | implicit graph BFS | Graphs | <span data-sheet-ref="gr:word-ladder"></span> |
| 11 | [Course Schedule](12-graphs.md#7-course-schedule) | 🟡 Medium | cycle detection (Kahn) | Graphs | <span data-sheet-ref="gr:course-schedule"></span> |
| 12 | [Critical Connections in a Network](13-advanced-graphs.md#12-critical-connections-in-a-network) | 🔴 Hard | bridges (Tarjan low-link) | Advanced Graphs | <span data-sheet-ref="ag:critical-connections"></span> |
| 13 | [Search Suggestions System](17-tries.md#6-search-suggestions-system) | 🟡 Medium | sorted + binary search (or trie) | Tries | <span data-sheet-ref="tt:search-suggestions"></span> |
| 14 | [Reorganize String](09-heaps.md#8-reorganize-string) | 🟡 Medium |  | Heaps | <span data-sheet-ref="hp:reorganize-string"></span> |
| 15 | [Meeting Rooms II](10-intervals.md#5-meeting-rooms-ii) | 🟡 Medium | sweep line / heap of ends | Intervals | <span data-sheet-ref="iv:meeting-rooms-ii"></span> |
| 16 | [Trapping Rain Water](02-two-pointers.md#9-trapping-rain-water) | 🔴 Hard | two pointers with running max | Two Pointers | <span data-sheet-ref="tp:trapping-rain-water"></span> |
| 17 | [Longest Palindromic Substring](14-dp-1d.md#11-longest-palindromic-substring) | 🟡 Medium | expand around center | DP 1D | <span data-sheet-ref="d1:longest-palindromic-substring"></span> |
| 18 | [Group Anagrams](01-arrays-hashing.md#4-group-anagrams) | 🟡 Medium | canonical key | Arrays & Hashing | <span data-sheet-ref="ah:group-anagrams"></span> |
| 19 | [Best Time to Buy and Sell Stock](03-sliding-window.md#1-best-time-to-buy-and-sell-stock) | 🟢 Easy | running minimum | Sliding Window | <span data-sheet-ref="sw:best-time-stock"></span> |
| 20 | [Copy List with Random Pointer](07-linked-list.md#7-copy-list-with-random-pointer) | 🟡 Medium | old → new map | Linked Lists | <span data-sheet-ref="ll:copy-random"></span> |
| 21 | [Binary Tree Level Order Traversal](08-trees.md#7-binary-tree-level-order-traversal) | 🟡 Medium | BFS by level | Trees | <span data-sheet-ref="tr:level-order"></span> |
| 22 | [Binary Tree Zigzag Level Order Traversal](08-trees.md#21-binary-tree-zigzag-level-order-traversal) | 🟡 Medium | BFS + alternate direction | Trees | <span data-sheet-ref="tr:zigzag-level-order"></span> |
| 23 | [Serialize and Deserialize Binary Tree](08-trees.md#17-serialize-and-deserialize-binary-tree) | 🔴 Hard | preorder with null markers | Trees | <span data-sheet-ref="tr:serialize"></span> |
| 24 | [Lowest Common Ancestor of a Binary Tree](08-trees.md#13-lowest-common-ancestor-of-a-binary-tree) | 🟡 Medium | bottom-up search | Trees | <span data-sheet-ref="tr:lca"></span> |
| 25 | [Word Break](14-dp-1d.md#8-word-break) | 🟡 Medium | prefix reachable | DP 1D | <span data-sheet-ref="d1:word-break"></span> |
| 26 | [Coin Change](14-dp-1d.md#6-coin-change) | 🟡 Medium | unbounded knapsack (min) | DP 1D | <span data-sheet-ref="d1:coin-change"></span> |
| 27 | [Design Underground System](19-design.md#11-design-underground-system) | 🟡 Medium | two maps | Design | <span data-sheet-ref="ds:underground-system"></span> |
| 28 | [Find Median from Data Stream](09-heaps.md#6-find-median-from-data-stream) | 🔴 Hard | two heaps | Heaps | <span data-sheet-ref="hp:median-stream"></span> |
| 29 | [Task Scheduler](09-heaps.md#5-task-scheduler) | 🟡 Medium | counting / greedy | Heaps | <span data-sheet-ref="hp:task-scheduler"></span> |
| 30 | [Min Cost to Connect All Points](13-advanced-graphs.md#4-min-cost-to-connect-all-points) | 🟡 Medium | Prim's MST (dense) | Advanced Graphs | <span data-sheet-ref="ag:min-cost-connect"></span> |
| 31 | [Kth Largest Element in an Array](09-heaps.md#4-kth-largest-element-in-an-array) | 🟡 Medium | quickselect | Heaps | <span data-sheet-ref="hp:kth-largest-array"></span> |
| 32 | [Container With Most Water](02-two-pointers.md#4-container-with-most-water) | 🟡 Medium | greedy squeeze | Two Pointers | <span data-sheet-ref="tp:container-water"></span> |
| 33 | [Product of Array Except Self](01-arrays-hashing.md#6-product-of-array-except-self) | 🟡 Medium | prefix × suffix | Arrays & Hashing | <span data-sheet-ref="ah:product-except-self"></span> |
| 34 | [Longest Substring Without Repeating Characters](03-sliding-window.md#2-longest-substring-without-repeating-characters) | 🟡 Medium | variable window + last index | Sliding Window | <span data-sheet-ref="sw:longest-no-repeat"></span> |
| 35 | [Sliding Window Maximum](03-sliding-window.md#7-sliding-window-maximum) | 🔴 Hard | monotonic deque | Sliding Window | <span data-sheet-ref="sw:window-max"></span> |
| 36 | [Jump Game](16-greedy.md#2-jump-game) | 🟡 Medium | farthest reach | Greedy | <span data-sheet-ref="gd:jump-game"></span> |
| 37 | [Spiral Matrix](18-bits-math.md#9-spiral-matrix) | 🟡 Medium | shrinking boundaries | Bits & Math | <span data-sheet-ref="bm:spiral-matrix"></span> |
| 38 | [Valid Parentheses](05-stack.md#1-valid-parentheses) | 🟢 Easy | matching stack | Stack | <span data-sheet-ref="st:valid-parentheses"></span> |
| 39 | [Add Two Numbers](07-linked-list.md#6-add-two-numbers) | 🟡 Medium | digit-by-digit with carry | Linked Lists | <span data-sheet-ref="ll:add-two-numbers"></span> |
| 40 | [Decode String](05-stack.md#6-decode-string) | 🟡 Medium | stack of contexts | Stack | <span data-sheet-ref="st:decode-string"></span> |
| 41 | [Asteroid Collision](05-stack.md#7-asteroid-collision) | 🟡 Medium | simulation stack | Stack | <span data-sheet-ref="st:asteroid-collision"></span> |
| 42 | [Shortest Path in Binary Matrix](12-graphs.md#11-shortest-path-in-binary-matrix) | 🟡 Medium | BFS, 8 directions | Graphs | <span data-sheet-ref="gr:shortest-path-binary"></span> |
| 43 | [All Nodes Distance K in Binary Tree](08-trees.md#24-all-nodes-distance-k-in-binary-tree) | 🟡 Medium | tree → graph, then BFS | Trees | <span data-sheet-ref="tr:distance-k"></span> |
| 44 | [Single-Threaded CPU](09-heaps.md#10-single-threaded-cpu) | 🟡 Medium | event simulation with two orders | Heaps | <span data-sheet-ref="hp:single-threaded-cpu"></span> |

---

## Microsoft

Reported emphasis: linked lists, trees, matrix manipulation, string parsing, and object-oriented design (about as much OO design as system design).

| # | Problem | Difficulty | Pattern | Topic | Status |
|---|---|---|---|---|---|
| 1 | [Reverse Linked List](07-linked-list.md#1-reverse-linked-list) | 🟢 Easy | in-place reversal | Linked Lists | <span data-sheet-ref="ll:reverse"></span> |
| 2 | [Merge Two Sorted Lists](07-linked-list.md#2-merge-two-sorted-lists) | 🟢 Easy | dummy head | Linked Lists | <span data-sheet-ref="ll:merge-two"></span> |
| 3 | [Reverse Nodes in k-Group](07-linked-list.md#9-reverse-nodes-in-k-group) | 🔴 Hard | reverse segments | Linked Lists | <span data-sheet-ref="ll:reverse-k-group"></span> |
| 4 | [Add Two Numbers](07-linked-list.md#6-add-two-numbers) | 🟡 Medium | digit-by-digit with carry | Linked Lists | <span data-sheet-ref="ll:add-two-numbers"></span> |
| 5 | [Copy List with Random Pointer](07-linked-list.md#7-copy-list-with-random-pointer) | 🟡 Medium | old → new map | Linked Lists | <span data-sheet-ref="ll:copy-random"></span> |
| 6 | [Spiral Matrix](18-bits-math.md#9-spiral-matrix) | 🟡 Medium | shrinking boundaries | Bits & Math | <span data-sheet-ref="bm:spiral-matrix"></span> |
| 7 | [Rotate Image](18-bits-math.md#8-rotate-image) | 🟡 Medium | transpose + reverse rows | Bits & Math | <span data-sheet-ref="bm:rotate-image"></span> |
| 8 | [Set Matrix Zeroes](18-bits-math.md#10-set-matrix-zeroes) | 🟡 Medium | use row 0 / col 0 as markers | Bits & Math | <span data-sheet-ref="bm:set-matrix-zeroes"></span> |
| 9 | [Validate Binary Search Tree](08-trees.md#10-validate-binary-search-tree) | 🟡 Medium | top-down range | Trees | <span data-sheet-ref="tr:validate-bst"></span> |
| 10 | [Serialize and Deserialize Binary Tree](08-trees.md#17-serialize-and-deserialize-binary-tree) | 🔴 Hard | preorder with null markers | Trees | <span data-sheet-ref="tr:serialize"></span> |
| 11 | [Lowest Common Ancestor of a Binary Tree](08-trees.md#13-lowest-common-ancestor-of-a-binary-tree) | 🟡 Medium | bottom-up search | Trees | <span data-sheet-ref="tr:lca"></span> |
| 12 | [Binary Tree Level Order Traversal](08-trees.md#7-binary-tree-level-order-traversal) | 🟡 Medium | BFS by level | Trees | <span data-sheet-ref="tr:level-order"></span> |
| 13 | [Design Tic-Tac-Toe](19-design.md#12-design-tic-tac-toe) | 🟡 Medium | running line sums | Design | <span data-sheet-ref="ds:tic-tac-toe"></span> |
| 14 | [LRU Cache](19-design.md#1-lru-cache) | 🟡 Medium | HashMap + doubly linked list | Design | <span data-sheet-ref="ds:lru-cache"></span> |
| 15 | [Min Stack](05-stack.md#2-min-stack) | 🟡 Medium | store state with each element | Stack | <span data-sheet-ref="st:min-stack"></span> |
| 16 | [String to Integer (atoi)](20-strings.md#6-string-to-integer-atoi) | 🟡 Medium | parsing + overflow clamp | Strings | <span data-sheet-ref="sg:atoi"></span> |
| 17 | [Reverse Words in a String](20-strings.md#3-reverse-words-in-a-string) | 🟡 Medium | manual tokenizing | Strings | <span data-sheet-ref="sg:reverse-words"></span> |
| 18 | [Roman to Integer](20-strings.md#1-roman-to-integer) | 🟢 Easy | look one ahead | Strings | <span data-sheet-ref="sg:roman-to-integer"></span> |
| 19 | [Integer to Roman](20-strings.md#2-integer-to-roman) | 🟡 Medium | greedy over a value table | Strings | <span data-sheet-ref="sg:integer-to-roman"></span> |
| 20 | [Multiply Strings](18-bits-math.md#16-multiply-strings) | 🟡 Medium | grade-school multiplication | Bits & Math | <span data-sheet-ref="bm:multiply-strings"></span> |
| 21 | [Longest Palindromic Substring](14-dp-1d.md#11-longest-palindromic-substring) | 🟡 Medium | expand around center | DP 1D | <span data-sheet-ref="d1:longest-palindromic-substring"></span> |
| 22 | [Edit Distance](15-dp-2d.md#7-edit-distance) | 🟡 Medium | insert / delete / replace | DP 2D | <span data-sheet-ref="d2:edit-distance"></span> |
| 23 | [Number of Islands](12-graphs.md#1-number-of-islands) | 🟡 Medium | flood fill | Graphs | <span data-sheet-ref="gr:islands"></span> |
| 24 | [Course Schedule](12-graphs.md#7-course-schedule) | 🟡 Medium | cycle detection (Kahn) | Graphs | <span data-sheet-ref="gr:course-schedule"></span> |
| 25 | [Clone Graph](12-graphs.md#3-clone-graph) | 🟡 Medium | DFS + old→new map | Graphs | <span data-sheet-ref="gr:clone-graph"></span> |
| 26 | [Word Search](11-backtracking.md#8-word-search) | 🟡 Medium | grid DFS + mark/unmark | Backtracking | <span data-sheet-ref="bt:word-search"></span> |
| 27 | [Generate Parentheses](11-backtracking.md#7-generate-parentheses) | 🟡 Medium | constrained choices | Backtracking | <span data-sheet-ref="bt:generate-parentheses"></span> |
| 28 | [Letter Combinations of a Phone Number](11-backtracking.md#6-letter-combinations-of-a-phone-number) | 🟡 Medium | one choice per position | Backtracking | <span data-sheet-ref="bt:letter-combinations"></span> |
| 29 | [Search in Rotated Sorted Array](06-binary-search.md#5-search-in-rotated-sorted-array) | 🟡 Medium | which half is sorted? | Binary Search | <span data-sheet-ref="bs:search-rotated"></span> |
| 30 | [Find Peak Element](06-binary-search.md#6-find-peak-element) | 🟡 Medium | binary search on slope | Binary Search | <span data-sheet-ref="bs:find-peak"></span> |
| 31 | [Median of Two Sorted Arrays](06-binary-search.md#9-median-of-two-sorted-arrays) | 🔴 Hard | binary search a partition | Binary Search | <span data-sheet-ref="bs:median-two-arrays"></span> |
| 32 | [Missing Number](18-bits-math.md#5-missing-number) | 🟢 Easy | XOR with indices | Bits & Math | <span data-sheet-ref="bm:missing-number"></span> |
| 33 | [Game of Life](18-bits-math.md#17-game-of-life) | 🟡 Medium | in-place with 2-bit states | Bits & Math | <span data-sheet-ref="bm:game-of-life"></span> |
| 34 | [Design In-Memory File System](19-design.md#14-design-in-memory-file-system) | 🔴 Hard | trie of path parts | Design | <span data-sheet-ref="ds:in-memory-file-system"></span> |
| 35 | [First Missing Positive](01-arrays-hashing.md#11-first-missing-positive) | 🔴 Hard | index as hash (cyclic sort) | Arrays & Hashing | <span data-sheet-ref="ah:first-missing-positive"></span> |
| 36 | [Palindrome Linked List](07-linked-list.md#11-palindrome-linked-list) | 🟢 Easy | middle + reverse | Linked Lists | <span data-sheet-ref="ll:palindrome-list"></span> |
| 37 | [Intersection of Two Linked Lists](07-linked-list.md#12-intersection-of-two-linked-lists) | 🟢 Easy | switch heads | Linked Lists | <span data-sheet-ref="ll:intersection-two-lists"></span> |

---

## Apple

Reported emphasis: fundamentals done cleanly, with the team's domain often shaping the questions (systems, media, maps).

| # | Problem | Difficulty | Pattern | Topic | Status |
|---|---|---|---|---|---|
| 1 | [Two Sum](01-arrays-hashing.md#3-two-sum) | 🟢 Easy | HashMap complement | Arrays & Hashing | <span data-sheet-ref="ah:two-sum"></span> |
| 2 | [LRU Cache](19-design.md#1-lru-cache) | 🟡 Medium | HashMap + doubly linked list | Design | <span data-sheet-ref="ds:lru-cache"></span> |
| 3 | [Merge Intervals](10-intervals.md#1-merge-intervals) | 🟡 Medium | sort by start | Intervals | <span data-sheet-ref="iv:merge"></span> |
| 4 | [Valid Parentheses](05-stack.md#1-valid-parentheses) | 🟢 Easy | matching stack | Stack | <span data-sheet-ref="st:valid-parentheses"></span> |
| 5 | [Reverse Linked List](07-linked-list.md#1-reverse-linked-list) | 🟢 Easy | in-place reversal | Linked Lists | <span data-sheet-ref="ll:reverse"></span> |
| 6 | [Number of Islands](12-graphs.md#1-number-of-islands) | 🟡 Medium | flood fill | Graphs | <span data-sheet-ref="gr:islands"></span> |
| 7 | [Group Anagrams](01-arrays-hashing.md#4-group-anagrams) | 🟡 Medium | canonical key | Arrays & Hashing | <span data-sheet-ref="ah:group-anagrams"></span> |
| 8 | [Spiral Matrix](18-bits-math.md#9-spiral-matrix) | 🟡 Medium | shrinking boundaries | Bits & Math | <span data-sheet-ref="bm:spiral-matrix"></span> |
| 9 | [Rotate Image](18-bits-math.md#8-rotate-image) | 🟡 Medium | transpose + reverse rows | Bits & Math | <span data-sheet-ref="bm:rotate-image"></span> |
| 10 | [Design Hit Counter](19-design.md#4-design-hit-counter) | 🟡 Medium | circular buckets | Design | <span data-sheet-ref="ds:hit-counter"></span> |
| 11 | [Kth Largest Element in an Array](09-heaps.md#4-kth-largest-element-in-an-array) | 🟡 Medium | quickselect | Heaps | <span data-sheet-ref="hp:kth-largest-array"></span> |
| 12 | [Product of Array Except Self](01-arrays-hashing.md#6-product-of-array-except-self) | 🟡 Medium | prefix × suffix | Arrays & Hashing | <span data-sheet-ref="ah:product-except-self"></span> |
| 13 | [Longest Substring Without Repeating Characters](03-sliding-window.md#2-longest-substring-without-repeating-characters) | 🟡 Medium | variable window + last index | Sliding Window | <span data-sheet-ref="sw:longest-no-repeat"></span> |
| 14 | [Container With Most Water](02-two-pointers.md#4-container-with-most-water) | 🟡 Medium | greedy squeeze | Two Pointers | <span data-sheet-ref="tp:container-water"></span> |
| 15 | [Search in Rotated Sorted Array](06-binary-search.md#5-search-in-rotated-sorted-array) | 🟡 Medium | which half is sorted? | Binary Search | <span data-sheet-ref="bs:search-rotated"></span> |
| 16 | [Merge k Sorted Lists](07-linked-list.md#8-merge-k-sorted-lists) | 🔴 Hard | min-heap of heads | Linked Lists | <span data-sheet-ref="ll:merge-k"></span> |
| 17 | [Best Time to Buy and Sell Stock](03-sliding-window.md#1-best-time-to-buy-and-sell-stock) | 🟢 Easy | running minimum | Sliding Window | <span data-sheet-ref="sw:best-time-stock"></span> |
| 18 | [Maximum Subarray](16-greedy.md#1-maximum-subarray) | 🟡 Medium | Kadane | Greedy | <span data-sheet-ref="gd:max-subarray"></span> |
| 19 | [Word Break](14-dp-1d.md#8-word-break) | 🟡 Medium | prefix reachable | DP 1D | <span data-sheet-ref="d1:word-break"></span> |
| 20 | [Insert Delete GetRandom O(1)](19-design.md#3-insert-delete-getrandom-o1) | 🟡 Medium | array + index map, swap-remove | Design | <span data-sheet-ref="ds:randomized-set"></span> |
| 21 | [Design Circular Queue](19-design.md#8-design-circular-queue) | 🟡 Medium | ring buffer | Design | <span data-sheet-ref="ds:circular-queue"></span> |
| 22 | [Count Primes](18-bits-math.md#15-count-primes) | 🟡 Medium | Sieve of Eratosthenes | Bits & Math | <span data-sheet-ref="bm:count-primes"></span> |

---

## Bloomberg

Reported emphasis: stacks, linked lists, design-lite classes, and finance-flavoured framing (prices, trades, stations).

| # | Problem | Difficulty | Pattern | Topic | Status |
|---|---|---|---|---|---|
| 1 | [Design Underground System](19-design.md#11-design-underground-system) | 🟡 Medium | two maps | Design | <span data-sheet-ref="ds:underground-system"></span> |
| 2 | [Decode String](05-stack.md#6-decode-string) | 🟡 Medium | stack of contexts | Stack | <span data-sheet-ref="st:decode-string"></span> |
| 3 | [Asteroid Collision](05-stack.md#7-asteroid-collision) | 🟡 Medium | simulation stack | Stack | <span data-sheet-ref="st:asteroid-collision"></span> |
| 4 | [Min Stack](05-stack.md#2-min-stack) | 🟡 Medium | store state with each element | Stack | <span data-sheet-ref="st:min-stack"></span> |
| 5 | [Insert Delete GetRandom O(1)](19-design.md#3-insert-delete-getrandom-o1) | 🟡 Medium | array + index map, swap-remove | Design | <span data-sheet-ref="ds:randomized-set"></span> |
| 6 | [Valid Parentheses](05-stack.md#1-valid-parentheses) | 🟢 Easy | matching stack | Stack | <span data-sheet-ref="st:valid-parentheses"></span> |
| 7 | [Two Sum](01-arrays-hashing.md#3-two-sum) | 🟢 Easy | HashMap complement | Arrays & Hashing | <span data-sheet-ref="ah:two-sum"></span> |
| 8 | [LRU Cache](19-design.md#1-lru-cache) | 🟡 Medium | HashMap + doubly linked list | Design | <span data-sheet-ref="ds:lru-cache"></span> |
| 9 | [Merge Intervals](10-intervals.md#1-merge-intervals) | 🟡 Medium | sort by start | Intervals | <span data-sheet-ref="iv:merge"></span> |
| 10 | [Number of Islands](12-graphs.md#1-number-of-islands) | 🟡 Medium | flood fill | Graphs | <span data-sheet-ref="gr:islands"></span> |
| 11 | [Best Time to Buy and Sell Stock](03-sliding-window.md#1-best-time-to-buy-and-sell-stock) | 🟢 Easy | running minimum | Sliding Window | <span data-sheet-ref="sw:best-time-stock"></span> |
| 12 | [Trapping Rain Water](02-two-pointers.md#9-trapping-rain-water) | 🔴 Hard | two pointers with running max | Two Pointers | <span data-sheet-ref="tp:trapping-rain-water"></span> |
| 13 | [Design Browser History](19-design.md#10-design-browser-history) | 🟡 Medium | array + cursor + logical end | Design | <span data-sheet-ref="ds:browser-history"></span> |
| 14 | [Simplify Path](05-stack.md#15-simplify-path) | 🟡 Medium | stack of directory names | Stack | <span data-sheet-ref="st:simplify-path"></span> |
| 15 | [Add Two Numbers](07-linked-list.md#6-add-two-numbers) | 🟡 Medium | digit-by-digit with carry | Linked Lists | <span data-sheet-ref="ll:add-two-numbers"></span> |
| 16 | [Find Median from Data Stream](09-heaps.md#6-find-median-from-data-stream) | 🔴 Hard | two heaps | Heaps | <span data-sheet-ref="hp:median-stream"></span> |
| 17 | [Meeting Rooms II](10-intervals.md#5-meeting-rooms-ii) | 🟡 Medium | sweep line / heap of ends | Intervals | <span data-sheet-ref="iv:meeting-rooms-ii"></span> |
| 18 | [Jump Game](16-greedy.md#2-jump-game) | 🟡 Medium | farthest reach | Greedy | <span data-sheet-ref="gd:jump-game"></span> |
| 19 | [Basic Calculator II](05-stack.md#9-basic-calculator-ii) | 🟡 Medium | precedence with a stack | Stack | <span data-sheet-ref="st:basic-calculator-ii"></span> |
| 20 | [Online Stock Span](05-stack.md#13-online-stock-span) | 🟡 Medium | stack of (price, span) | Stack | <span data-sheet-ref="st:online-stock-span"></span> |
| 21 | [Daily Temperatures](05-stack.md#4-daily-temperatures) | 🟡 Medium | monotonic stack: next greater | Stack | <span data-sheet-ref="st:daily-temperatures"></span> |
| 22 | [Remove K Digits](05-stack.md#14-remove-k-digits) | 🟡 Medium | greedy monotonic stack | Stack | <span data-sheet-ref="st:remove-k-digits"></span> |
| 23 | [Candy](16-greedy.md#13-candy) | 🔴 Hard | two passes | Greedy | <span data-sheet-ref="gd:candy"></span> |
| 24 | [Design Twitter](19-design.md#13-design-twitter) | 🟡 Medium | k-way merge of feeds | Design | <span data-sheet-ref="ds:design-twitter"></span> |

---

## Uber, Airbnb & marketplaces

Reported emphasis: graph problems framed as maps and routes, and implementation-heavy problems.

| # | Problem | Difficulty | Pattern | Topic | Status |
|---|---|---|---|---|---|
| 1 | [Bus Routes](13-advanced-graphs.md#10-bus-routes) | 🔴 Hard | BFS over routes, not stops | Advanced Graphs | <span data-sheet-ref="ag:bus-routes"></span> |
| 2 | [Text Justification](20-strings.md#9-text-justification) | 🔴 Hard | greedy lines + careful spacing | Strings | <span data-sheet-ref="sg:text-justification"></span> |
| 3 | [Word Ladder](12-graphs.md#12-word-ladder) | 🔴 Hard | implicit graph BFS | Graphs | <span data-sheet-ref="gr:word-ladder"></span> |
| 4 | [Course Schedule](12-graphs.md#7-course-schedule) | 🟡 Medium | cycle detection (Kahn) | Graphs | <span data-sheet-ref="gr:course-schedule"></span> |
| 5 | [Alien Dictionary](13-advanced-graphs.md#7-alien-dictionary) | 🔴 Hard | build graph + topological sort | Advanced Graphs | <span data-sheet-ref="ag:alien-dictionary"></span> |
| 6 | [Cheapest Flights Within K Stops](13-advanced-graphs.md#3-cheapest-flights-within-k-stops) | 🟡 Medium | Bellman-Ford, k+1 rounds | Advanced Graphs | <span data-sheet-ref="ag:cheapest-flights"></span> |
| 7 | [Evaluate Division](12-graphs.md#18-evaluate-division) | 🟡 Medium | weighted graph search | Graphs | <span data-sheet-ref="gr:evaluate-division"></span> |
| 8 | [Design Hit Counter](19-design.md#4-design-hit-counter) | 🟡 Medium | circular buckets | Design | <span data-sheet-ref="ds:hit-counter"></span> |
| 9 | [LRU Cache](19-design.md#1-lru-cache) | 🟡 Medium | HashMap + doubly linked list | Design | <span data-sheet-ref="ds:lru-cache"></span> |
| 10 | [Time Based Key-Value Store](06-binary-search.md#7-time-based-key-value-store) | 🟡 Medium | TreeMap floor / binary search | Binary Search | <span data-sheet-ref="bs:time-kv"></span> |
| 11 | [Insert Delete GetRandom O(1)](19-design.md#3-insert-delete-getrandom-o1) | 🟡 Medium | array + index map, swap-remove | Design | <span data-sheet-ref="ds:randomized-set"></span> |
| 12 | [Merge Intervals](10-intervals.md#1-merge-intervals) | 🟡 Medium | sort by start | Intervals | <span data-sheet-ref="iv:merge"></span> |
| 13 | [Number of Islands](12-graphs.md#1-number-of-islands) | 🟡 Medium | flood fill | Graphs | <span data-sheet-ref="gr:islands"></span> |
| 14 | [Reconstruct Itinerary](13-advanced-graphs.md#11-reconstruct-itinerary) | 🔴 Hard | Eulerian path (Hierholzer) | Advanced Graphs | <span data-sheet-ref="ag:reconstruct-itinerary"></span> |
| 15 | [Meeting Rooms II](10-intervals.md#5-meeting-rooms-ii) | 🟡 Medium | sweep line / heap of ends | Intervals | <span data-sheet-ref="iv:meeting-rooms-ii"></span> |
| 16 | [Network Delay Time](13-advanced-graphs.md#1-network-delay-time) | 🟡 Medium | Dijkstra | Advanced Graphs | <span data-sheet-ref="ag:network-delay"></span> |
| 17 | [Employee Free Time](10-intervals.md#10-employee-free-time) | 🔴 Hard | merge all, then find gaps | Intervals | <span data-sheet-ref="iv:employee-free-time"></span> |
| 18 | [My Calendar I](10-intervals.md#9-my-calendar-i) | 🟡 Medium | TreeMap floor / ceiling | Intervals | <span data-sheet-ref="iv:my-calendar-i"></span> |
| 19 | [Path With Minimum Effort](13-advanced-graphs.md#8-path-with-minimum-effort) | 🟡 Medium | Dijkstra with max instead of sum | Advanced Graphs | <span data-sheet-ref="ag:path-minimum-effort"></span> |
| 20 | [Basic Calculator](05-stack.md#18-basic-calculator) | 🔴 Hard | stack of (result, sign) | Stack | <span data-sheet-ref="st:basic-calculator"></span> |

---

## AI labs & AI startups (OpenAI, Anthropic and others)

Reported emphasis: practical builds over puzzles: classes that grow level by level, iterators, caches, schedulers and parsers. Pair this list with [Reported Practical Coding Problems](../ai/reported-builds.md) and [Company-by-Company](../ai/company-questions.md).

| # | Problem | Difficulty | Pattern | Topic | Status |
|---|---|---|---|---|---|
| 1 | [In-Memory Database (progressive, 4 levels)](19-design.md#7-in-memory-database-progressive-4-levels) | 🔴 Hard | multi-level OA format | Design | <span data-sheet-ref="ds:in-memory-db"></span> |
| 2 | [Time Based Key-Value Store](06-binary-search.md#7-time-based-key-value-store) | 🟡 Medium | TreeMap floor / binary search | Binary Search | <span data-sheet-ref="bs:time-kv"></span> |
| 3 | [LRU Cache](19-design.md#1-lru-cache) | 🟡 Medium | HashMap + doubly linked list | Design | <span data-sheet-ref="ds:lru-cache"></span> |
| 4 | [LFU Cache](19-design.md#2-lfu-cache) | 🔴 Hard | frequency buckets of LRU lists | Design | <span data-sheet-ref="ds:lfu-cache"></span> |
| 5 | [Snapshot Array](19-design.md#5-snapshot-array) | 🟡 Medium | per-index history + floor lookup | Design | <span data-sheet-ref="ds:snapshot-array"></span> |
| 6 | [Design In-Memory File System](19-design.md#14-design-in-memory-file-system) | 🔴 Hard | trie of path parts | Design | <span data-sheet-ref="ds:in-memory-file-system"></span> |
| 7 | [Design Hit Counter](19-design.md#4-design-hit-counter) | 🟡 Medium | circular buckets | Design | <span data-sheet-ref="ds:hit-counter"></span> |
| 8 | [Logger Rate Limiter](19-design.md#9-logger-rate-limiter) | 🟢 Easy | last-allowed timestamp | Design | <span data-sheet-ref="ds:logger-rate-limiter"></span> |
| 9 | [Flatten Nested List Iterator](19-design.md#6-flatten-nested-list-iterator) | 🟡 Medium | lazy iterator with a stack | Design | <span data-sheet-ref="ds:nested-iterator"></span> |
| 10 | [Binary Search Tree Iterator](08-trees.md#27-binary-search-tree-iterator) | 🟡 Medium | controlled inorder | Trees | <span data-sheet-ref="tr:bst-iterator"></span> |
| 11 | [Insert Delete GetRandom O(1)](19-design.md#3-insert-delete-getrandom-o1) | 🟡 Medium | array + index map, swap-remove | Design | <span data-sheet-ref="ds:randomized-set"></span> |
| 12 | [Task Scheduler](09-heaps.md#5-task-scheduler) | 🟡 Medium | counting / greedy | Heaps | <span data-sheet-ref="hp:task-scheduler"></span> |
| 13 | [Course Schedule II](12-graphs.md#8-course-schedule-ii) | 🟡 Medium | topological order | Graphs | <span data-sheet-ref="gr:course-schedule-ii"></span> |
| 14 | [Single-Threaded CPU](09-heaps.md#10-single-threaded-cpu) | 🟡 Medium | event simulation with two orders | Heaps | <span data-sheet-ref="hp:single-threaded-cpu"></span> |
| 15 | [Text Justification](20-strings.md#9-text-justification) | 🔴 Hard | greedy lines + careful spacing | Strings | <span data-sheet-ref="sg:text-justification"></span> |
| 16 | [Basic Calculator](05-stack.md#18-basic-calculator) | 🔴 Hard | stack of (result, sign) | Stack | <span data-sheet-ref="st:basic-calculator"></span> |
| 17 | [Design Circular Queue](19-design.md#8-design-circular-queue) | 🟡 Medium | ring buffer | Design | <span data-sheet-ref="ds:circular-queue"></span> |
| 18 | [Top K Frequent Words](09-heaps.md#7-top-k-frequent-words) | 🟡 Medium | size-k heap with a tie-break | Heaps | <span data-sheet-ref="hp:top-k-frequent-words"></span> |
| 19 | [Merge k Sorted Lists](07-linked-list.md#8-merge-k-sorted-lists) | 🔴 Hard | min-heap of heads | Linked Lists | <span data-sheet-ref="ll:merge-k"></span> |
| 20 | [Find Median from Data Stream](09-heaps.md#6-find-median-from-data-stream) | 🔴 Hard | two heaps | Heaps | <span data-sheet-ref="hp:median-stream"></span> |
| 21 | [Word Search II](17-tries.md#3-word-search-ii) | 🔴 Hard | trie-guided grid DFS | Tries | <span data-sheet-ref="tt:word-search-ii"></span> |
| 22 | [Accounts Merge](13-advanced-graphs.md#6-accounts-merge) | 🟡 Medium | Union-Find on emails | Advanced Graphs | <span data-sheet-ref="ag:accounts-merge"></span> |

---

**Back to:** [Sheet overview](index.md)
