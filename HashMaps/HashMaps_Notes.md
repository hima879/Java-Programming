# DSA Concept: Hash Maps & Hash Sets (Complete)

## 1. The Core Intuition (Why use them?)
* **The Goal:** Trade memory (space) for speed (time). 
* **The Problem it Solves:** Linear search requires checking every element (O(n)). A Hash Map allows us to jump directly to the data we want (O(1) average time).
* **The Magic Trick (Hashing):** 
  1. You give it a **Key**.
  2. A **Hash Function** crunches the key into a unique integer.
  3. That integer becomes an **Index** in an underlying array. We jump straight to that index to get the **Value**.

## 2. Hash Map vs. Hash Set
* **HashMap (Key → Value):** Like a dictionary. Use it when you need to associate information (e.g., "Number → Index" or "Word → Frequency").
* **HashSet (Just Keys):** Like a guest list. It only stores unique keys and doesn't care about values. Use it to check for **existence** (e.g., "Have I seen this number before?") or to remove **duplicates**.

## 3. The Collision Problem
Since you have infinite possible keys but finite array indices, two different keys might hash to the same index (e.g., "Alice" and "Bob" both map to index 42). This is a **Collision**.

* **How Java solves it (Chaining):** The array doesn't store the value directly; it stores a **Linked List** (or a balanced Red-Black Tree in Java 8+ if the list gets too long). If both Alice and Bob map to 42, index 42 holds a list `[Alice, Bob]`. 
* **The Worst Case:** If the hash function is terrible and maps everything to index 42, searching becomes a linear scan → **O(n)**.

### Open Addressing (Alternative to Chaining)
* **What:** If a slot is full, look for the *next* empty slot in the array. No linked lists.
* **Linear Probing:** Check `i+1, i+2, i+3...` (causes clustering).
* **Quadratic Probing:** Check `i+1, i+4, i+9...` (reduces clustering).
* **Double Hashing:** Use a 2nd hash function to jump (best for avoiding clustering).
* **Deletion:** Can't just delete; must leave a "tombstone" (DELETED marker) so lookups don't break.

## 4. Hash Functions & Uniform Hashing
* **What is a Hash Function?** A formula that takes a key and converts it to an index: `index = hash(key) % array_size`.
* **Properties of a Good Hash Function:** Deterministic (same key = same index), fast (O(1)), and uniform.
* **Uniform Hashing Assumption:** The theoretical assumption that every key has an equal chance (1/n) of hashing to any slot. It's the foundation for why Hash Maps are O(1). We use prime numbers and good functions to *approximate* this.
* **Common Hash Formulas:** 
  * Division Method: `key % m` (m is usually a prime number).
  * Mid-Square: `middle_digits(key * key)`.
  * Folding: Split key, add parts, modulo.

## 5. Table Size & Load Factor
* **Rule of 1:** Choose a **Prime Number** (e.g., 13, 31, 101). It prevents keys from clumping into patterns.
* **Rule of 2:** Should be roughly **1.3x to 2x** the number of expected elements.
* **Load Factor:** Keep the table at **75% capacity** (Java's default). If it gets fuller, **double the size** and re-hash.
* **Expected Trials Formula:** `n / (n - i)` (n = total slots, i = filled slots). Shows that as the table gets full, it takes more probes to find an empty slot.

## 6. Time & Space Complexity
* **Average Case:** `put()`, `get()`, `containsKey()` → **O(1)**.
* **Worst Case:** **O(n)** (due to terrible hash functions causing massive collisions).
* **Space Complexity:** **O(n)**. You need extra memory to store the map/set.

## 7. When to Use Them (Trigger Phrases)
You know you need a Hash Map/Set when you hear:
* *"Find a pair..."* or *"Two Sum"* → Store what you've seen so far to find a complement.
* *"Check for duplicates"* → Use a HashSet. If `set.add(x)` returns `false`, `x` is a duplicate.
* *"Group things..."* → Use a Hash Map where the key is the shared trait (e.g., sorted string for anagrams).
* *"Frequency / Counting"* → Use a HashMap to count occurrences.

## 8. Java Syntax Cheat Sheet
```java
// HashMap: Key -> Value
Map<Integer, Integer> map = new HashMap<>();
map.put(2, 0); // Key 2, Value 0
boolean exists = map.containsKey(7); // O(1) lookup
int val = map.getOrDefault(7, 0); // Returns 0 if 7 isn't there

// HashSet: Just checking existence
Set<Integer> set = new HashSet<>();
set.add(2);
boolean exists = set.contains(7); // O(1) lookup
