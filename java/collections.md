# Collections Cheatsheet

---

!!! quip "Commentary"
    `HashMap`, `TreeMap`, `LinkedHashMap`, `ConcurrentHashMap`: Java never met a map it didn't want to give three cousins.

## Which structure do I need?

| I need... | Use |
|---|---|
| Fast lookup "have I seen x?" | `HashSet<Integer>` |
| Count / map key → value | `HashMap<K, V>` |
| Sorted keys, "closest key ≤ x", range queries | `TreeMap<K, V>` / `TreeSet<E>` |
| Stack (LIFO) | `ArrayDeque<E>` (**not** `Stack`) |
| Queue (FIFO) | `ArrayDeque<E>` (or `LinkedList` if you need nulls) |
| Repeatedly get min or max | `PriorityQueue<E>` |
| Dynamic array | `ArrayList<E>` |
| Keep insertion order in a map | `LinkedHashMap<K, V>` (LRU cache!) |
| Bit flags over a large range | `BitSet` or `boolean[]` |

---

## List / ArrayList

```java
List<Integer> list = new ArrayList<>();
list.add(5);                 // append, O(1) amortized
list.add(0, 7);              // insert at index, O(n)
list.get(i); list.set(i, v);
list.size(); list.isEmpty();
list.remove(Integer.valueOf(5));  // remove by VALUE
list.remove(0);                   // remove by INDEX (int!) ⚠️
list.contains(x);                 // O(n)
list.indexOf(x);
Collections.sort(list);           // or list.sort(null)
list.sort((a, b) -> b - a);       // descending (careful with overflow, see Gotchas)
Collections.reverse(list);
Collections.swap(list, i, j);
Collections.max(list); Collections.min(list);
List<Integer> copy = new ArrayList<>(list);   // copy (needed in backtracking!)
List<Integer> fixed = List.of(1, 2, 3);       // immutable
List<Integer> asList = Arrays.asList(1, 2, 3); // fixed-size

// List<Integer> → int[]
int[] arr = list.stream().mapToInt(Integer::intValue).toArray();
// int[] → List<Integer>
List<Integer> l2 = Arrays.stream(arr).boxed().collect(Collectors.toList());

// List of lists (graphs, results)
List<List<Integer>> res = new ArrayList<>();
res.add(new ArrayList<>(path));
```

---

## HashMap

```java
Map<String, Integer> map = new HashMap<>();
map.put(k, v);
map.get(k);                       // null if absent!
map.getOrDefault(k, 0);
map.containsKey(k);
map.remove(k);
map.putIfAbsent(k, v);

// ⭐ Counting — the one-liner
map.merge(k, 1, Integer::sum);           // count[k]++
map.put(k, map.getOrDefault(k, 0) + 1);  // same thing, more explicit

// Decrement and remove at zero (sliding window!)
map.merge(k, -1, Integer::sum);
if (map.get(k) == 0) map.remove(k);

// ⭐ Group into lists — the one-liner
Map<String, List<String>> groups = new HashMap<>();
groups.computeIfAbsent(key, x -> new ArrayList<>()).add(word);

// Iterate
for (Map.Entry<String, Integer> e : map.entrySet()) {
    String key = e.getKey(); int val = e.getValue();
}
for (String key : map.keySet()) { }
for (int val : map.values()) { }

// Build adjacency list
Map<Integer, List<Integer>> graph = new HashMap<>();
graph.computeIfAbsent(u, x -> new ArrayList<>()).add(v);
```

!!! tip
    If keys are small ints (0..n-1) or chars, use an **array** instead of a HashMap: `int[] count = new int[26]; count[c - 'a']++;`. It's faster and less code.

---

## HashSet

```java
Set<Integer> set = new HashSet<>();
set.add(x);          // returns false if already present (handy!)
set.contains(x);
set.remove(x);
set.size();

if (!seen.add(x)) { /* x was a duplicate */ }

// Set of pairs: encode as a String, or a long, or use a record
Set<String> visited = new HashSet<>();
visited.add(r + "," + c);
// faster: long key = (long) r * COLS + c;
```

---

## ArrayDeque: stack and queue

```java
// As a STACK
Deque<Integer> stack = new ArrayDeque<>();
stack.push(x);       // add to top
stack.pop();         // remove top (throws if empty)
stack.peek();        // look at top (null if empty)
stack.isEmpty();

// As a QUEUE
Queue<Integer> q = new ArrayDeque<>();
q.offer(x);          // add to tail
q.poll();            // remove head (null if empty)
q.peek();

// As a DEQUE (monotonic deque, sliding window max)
Deque<Integer> dq = new ArrayDeque<>();
dq.offerFirst(x); dq.offerLast(x);
dq.pollFirst();   dq.pollLast();
dq.peekFirst();   dq.peekLast();
```

!!! warning "Trap"
    `ArrayDeque` does **not** allow `null`. Don't use the legacy `Stack` class (synchronized, slow). Interviewers notice.

---

## PriorityQueue (heap)

```java
PriorityQueue<Integer> minHeap = new PriorityQueue<>();
PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
// or: new PriorityQueue<>((a, b) -> b - a);   (overflow risk with huge values)

pq.offer(x);     // O(log n)
pq.poll();       // remove min, O(log n)
pq.peek();       // see min, O(1)
pq.size();

// Heap of arrays: sort by the 2nd element
PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[1] - b[1]);
pq.offer(new int[]{node, dist});

// Safer comparator (no overflow)
PriorityQueue<int[]> pq2 = new PriorityQueue<>((a, b) -> Integer.compare(a[1], b[1]));
PriorityQueue<int[]> pq3 = new PriorityQueue<>(Comparator.comparingInt(a -> a[1]));

// Map entries by frequency (top-k frequent)
PriorityQueue<Map.Entry<Integer, Integer>> heap =
    new PriorityQueue<>((a, b) -> a.getValue() - b.getValue());
```

!!! warning "Trap"
    Iterating a `PriorityQueue` (for-each, `toString`) is **not** in sorted order. Only `poll()` gives sorted order.

---

## TreeMap / TreeSet: the secret weapon

Use these when you need sorted order **and** updates, or "nearest key" queries. Every operation is O(log n).

```java
TreeMap<Integer, Integer> tm = new TreeMap<>();
tm.put(k, v); tm.get(k); tm.remove(k);

tm.firstKey();  tm.lastKey();           // min / max key
tm.floorKey(x);    // largest key  <= x  (null if none)
tm.ceilingKey(x);  // smallest key >= x
tm.lowerKey(x);    // largest key  <  x
tm.higherKey(x);   // smallest key >  x
tm.firstEntry(); tm.pollFirstEntry();   // get / remove smallest
tm.headMap(x);        // keys < x   (view)
tm.tailMap(x, true);  // keys >= x  (view)
tm.subMap(lo, true, hi, false);         // [lo, hi)
tm.descendingMap();

TreeSet<Integer> ts = new TreeSet<>();
ts.add(x); ts.remove(x); ts.contains(x);
ts.first(); ts.last();
ts.floor(x); ts.ceiling(x); ts.lower(x); ts.higher(x);
ts.pollFirst(); ts.pollLast();
```

Classic uses:
- **My Calendar I**: does a new interval overlap? Check `floorKey(start)` and `ceilingKey(start)`.
- **Sliding window median / max with deletions**: a `TreeMap<value, count>` as a multiset.
- **Time-based key-value store**: `TreeMap<timestamp, value>` with `floorEntry(t)`.
- **Contains Duplicate III**: `TreeSet.floor` / `ceiling` within a window.

```java
// Multiset with TreeMap
TreeMap<Integer, Integer> ms = new TreeMap<>();
ms.merge(x, 1, Integer::sum);                     // add
if (ms.merge(x, -1, Integer::sum) == 0) ms.remove(x); // remove one copy
int min = ms.firstKey(), max = ms.lastKey();
```

---

## LinkedHashMap (LRU cache in about 10 lines)

```java
class LRUCache extends LinkedHashMap<Integer, Integer> {
    private final int capacity;
    LRUCache(int capacity) {
        super(capacity, 0.75f, true);   // true = access order
        this.capacity = capacity;
    }
    public int get(int key) { return super.getOrDefault(key, -1); }
    public void put(int key, int value) { super.put(key, value); }
    @Override
    protected boolean removeEldestEntry(Map.Entry<Integer, Integer> eldest) {
        return size() > capacity;
    }
}
```

!!! note
    Many interviewers will then say *"now implement it without LinkedHashMap"*. Be ready with the HashMap + doubly linked list version. See [Linked Lists](../patterns/linked-list.md#lru-cache-from-scratch).

---

## Records (Java 16+): clean tuples

```java
record Point(int r, int c) {}         // equals/hashCode auto-generated!
Set<Point> seen = new HashSet<>();
seen.add(new Point(1, 2));
seen.contains(new Point(1, 2));       // true
```

Records are great for BFS states and memo keys. Check whether your interview platform supports Java 17+ (most do).

!!! quip "Before you go"
    `Deque` is pronounced "deck". If your interviewer says "dee-queue", smile kindly; they're nervous too.
