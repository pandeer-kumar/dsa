# Bit Manipulation & Math

---

!!! quip "Commentary"
    Bit manipulation: for when you want your code to look like a cat walked across the keyboard, but in a clever way.

## Bit tricks you should know cold

```java
x & 1                 // is x odd?
x & (x - 1)           // clear the lowest set bit;  == 0 → x is a power of 2 (x > 0)
x & -x                // isolate the lowest set bit (Fenwick trees!)
x ^ x == 0, x ^ 0 == x  // XOR cancels pairs
(x >> k) & 1          // k-th bit
x | (1 << k)          // set bit k
x & ~(1 << k)         // clear bit k
x ^ (1 << k)          // toggle bit k
Integer.bitCount(x)   // number of set bits
x >>> 1               // unsigned shift (fills with 0); >> keeps the sign
```

### Iterate over all subsets of n items

```java
for (int mask = 0; mask < (1 << n); mask++) {
    for (int i = 0; i < n; i++)
        if ((mask >> i & 1) == 1) { /* item i is in the subset */ }
}
// Iterate over submasks of mask:
for (int sub = mask; sub > 0; sub = (sub - 1) & mask) { }
```

### Classic XOR problems

```java
// Single Number: every element appears twice except one
int res = 0; for (int x : nums) res ^= x;

// Missing Number in 0..n
int miss = nums.length;
for (int i = 0; i < nums.length; i++) miss ^= i ^ nums[i];

// Counting Bits: dp[i] = dp[i >> 1] + (i & 1)
```

---

## Math toolkit

```java
// GCD / LCM
int gcd(int a, int b) { return b == 0 ? a : gcd(b, a % b); }
long lcm = (long) a / gcd(a, b) * b;

// Fast power (mod)
long power(long base, long exp, long mod) {
    long result = 1; base %= mod;
    while (exp > 0) {
        if ((exp & 1) == 1) result = result * base % mod;
        base = base * base % mod;
        exp >>= 1;
    }
    return result;
}

// Sieve of Eratosthenes: primes < n
boolean[] composite = new boolean[n];
for (int i = 2; (long) i * i < n; i++)
    if (!composite[i]) for (int j = i * i; j < n; j += i) composite[j] = true;

// Reverse an integer with overflow check
int rev = 0;
while (x != 0) {
    int d = x % 10; x /= 10;
    if (rev > Integer.MAX_VALUE / 10 || rev < Integer.MIN_VALUE / 10) return 0;
    rev = rev * 10 + d;
}
```

### Matrix tricks

```java
// Rotate 90° clockwise in place = transpose + reverse each row
for (int i = 0; i < n; i++)
    for (int j = i + 1; j < n; j++) { int t = m[i][j]; m[i][j] = m[j][i]; m[j][i] = t; }
for (int[] row : m)
    for (int l = 0, r = n - 1; l < r; l++, r--) { int t = row[l]; row[l] = row[r]; row[r] = t; }
```

### Randomness (reservoir sampling)

```java
// Pick a uniformly random element from a stream of unknown length
Random rnd = new Random();
int chosen = 0, seen = 0;
for (int x : stream) {
    seen++;
    if (rnd.nextInt(seen) == 0) chosen = x;   // replace with probability 1/seen
}
```

---

## Problem ladder

### 🟢 Warm-up
- [Single Number](https://leetcode.com/problems/single-number/)
- [Number of 1 Bits](https://leetcode.com/problems/number-of-1-bits/)
- [Counting Bits](https://leetcode.com/problems/counting-bits/)
- [Missing Number](https://leetcode.com/problems/missing-number/)
- [Reverse Bits](https://leetcode.com/problems/reverse-bits/)
- [Power of Two](https://leetcode.com/problems/power-of-two/)

### 🟡 Core
- [Sum of Two Integers](https://leetcode.com/problems/sum-of-two-integers/)
- [Reverse Integer](https://leetcode.com/problems/reverse-integer/)
- [Pow(x, n)](https://leetcode.com/problems/powx-n/)
- [Rotate Image](https://leetcode.com/problems/rotate-image/)
- [Spiral Matrix](https://leetcode.com/problems/spiral-matrix/)
- [Set Matrix Zeroes](https://leetcode.com/problems/set-matrix-zeroes/)
- [Multiply Strings](https://leetcode.com/problems/multiply-strings/)
- [Single Number II](https://leetcode.com/problems/single-number-ii/)
- [Random Pick with Weight](https://leetcode.com/problems/random-pick-with-weight/): prefix sums + binary search
- [Count Primes](https://leetcode.com/problems/count-primes/)

### 🔴 Stretch
- [Maximum XOR of Two Numbers in an Array](https://leetcode.com/problems/maximum-xor-of-two-numbers-in-an-array/)
- [Detect Squares](https://leetcode.com/problems/detect-squares/)
- [Linked List Random Node](https://leetcode.com/problems/linked-list-random-node/): reservoir sampling

!!! quip "Before you go"
    `n & (n - 1)` clears the lowest set bit. Drop it casually in an interview and watch an eyebrow go up.
