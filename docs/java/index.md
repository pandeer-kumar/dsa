---
title: Java Toolkit
nav_order: 5
has_children: true
permalink: /java/
---

# Java Toolkit for DSA
{: .no_toc }

Java is verbose, but its standard library is **excellent** for interviews: `TreeMap`, `PriorityQueue` with comparators, and `ArrayDeque` cover what other languages need third-party libraries for. Know these cold.
{: .fs-6 .fw-300 }

| Page | Contents |
|---|---|
| [Collections Cheatsheet](collections.md) | `List`, `Map`, `Set`, `Deque`, `PriorityQueue`, `TreeMap`: every method you'll use |
| [Arrays, Strings & Sorting](arrays-strings.md) | `Arrays.*`, `StringBuilder`, char tricks, comparators, sorting 2D arrays |
| [Gotchas & Idioms](gotchas.md) | `Integer ==` trap, overflow, mod, recursion limits, template imports |

{: .tip }
> Spend Week 1 typing out every snippet on these pages from memory. Muscle memory for the API means your brain is free for the actual problem.

## The import line you'll always write

```java
import java.util.*;
import java.util.stream.*;   // occasionally
```
