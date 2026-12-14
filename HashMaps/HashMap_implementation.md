# Custom Hash Map Implementation (Java)

Today I built a Hash Map from scratch to understand collisions, resizing, and uniform hashing. 

## 1. The Naive Approach (`MapUsingHash.java`)
*   **Concept:** A simple array of `Entity` objects.
*   **Hash Formula:** `Math.abs(key.hashCode() % entities.length)`
*   **The Flaw:** It does not handle collisions. If two keys hash to the same index, the second key overwrites the first. 
*   **Takeaway:** Demonstrates why collisions must be handled.

## 2. The Production-Grade Approach (`HashMapFinal.java`)
*   **Data Structure:** An `ArrayList` of `LinkedList`s (Chaining). 
*   **Generic Support:** Uses `<K, V>` so it can store any object type.
*   **Collision Handling:** When a collision occurs, the new entity is appended to the LinkedList at that index.
*   **Load Factor:** Set to `0.5f` (resizes when the map is 50% full).
*   **Rehashing:** When the load factor is hit, the array size is doubled, and all existing entities are re-hashed and re-inserted.
*   **Null Keys:** Handled safely (`key == null ? 0 : ...`).
*   **Deletion:** Uses an `Iterator` to safely remove items from the LinkedList without throwing a `ConcurrentModificationException`.

## 3. Java Built-in Collections Explored
*   `HashMap`: Unordered, O(1) average lookups.
*   `HashSet`: Only stores unique keys.
*   `TreeMap`: Keeps keys sorted in natural order. `descendingMap()` reverses it.

## 💡 Debugging Log (Real-World Practice)
*   **Missing Import:** Fixed `HashSet cannot be resolved to a type` by adding `import java.util.HashSet;`.
*   **Method Error:** Fixed `descendingOrder is undefined` by using the correct method `descendingMap()`.
*   **Git Push Rejection:** The local `main` branch was out of sync with the remote. Resolved by pulling the remote changes and pushing again.

## 🚀 Complexity
*   **Average Time:** O(1) for `put()`, `get()`, `remove()`.
*   **Worst Time:** O(n) (if all keys collide into one bucket).
*   **Space:** O(n).
