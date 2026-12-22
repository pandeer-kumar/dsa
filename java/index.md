# Java Toolkit for DSA

Java is verbose, but its standard library is **excellent** for interviews: `TreeMap`, `PriorityQueue` with comparators, and `ArrayDeque` cover what other languages need third-party libraries for. Know these cold.

!!! quip "Commentary"
    Java: the language where `public static void main(String[] args)` is the warm-up lap.

| Page | Contents |
|---|---|
| [Collections Cheatsheet](collections.md) | `List`, `Map`, `Set`, `Deque`, `PriorityQueue`, `TreeMap`: every method you'll use |
| [Arrays, Strings & Sorting](arrays-strings.md) | `Arrays.*`, `StringBuilder`, char tricks, comparators, sorting 2D arrays |
| [Gotchas & Idioms](gotchas.md) | `Integer ==` trap, overflow, mod, recursion limits, template imports |

!!! tip
    Spend Week 1 typing out every snippet on these pages from memory. Muscle memory for the API means your brain is free for the actual problem.

## The import line you'll always write

```java
import java.util.*;
import java.util.stream.*;   // occasionally
```

!!! quip "Before you go"
    In an interview, verbosity is a feature: typing `Map<Integer, List<Integer>>` buys you three free seconds of thinking time.
