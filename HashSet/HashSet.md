# HashSet in Java — Quick Reference

## What is a Set?
A collection with **no duplicate elements**. Membership (`contains`) is the primary operation.

## HashSet
- Backed by a **hash table**
- `add`, `contains`, `remove` → **O(1) average**
- **No order** guaranteed
- Allows **one `null`**
- Implements `Set<T>` interface

```java
Set<Integer> set = new HashSet<>();
set.add(1);            // O(1)
set.contains(1);       // true
set.remove(1);