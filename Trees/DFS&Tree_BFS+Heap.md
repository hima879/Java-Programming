# Tree DFS & Tree BFS + Heap — DSA Notes
**Date covered:** Sat 19 Dec 2026 (Dec 19 block) + Thu 17 Dec block (catch-up)
**Topic folder:** `dsa/trees/`

---

## Learning Outcomes
By the end of this note you should be able to:
- Explain the difference between **top-down (pass bounds down)** and **bottom-up (return state up)** tree DFS
- Write **LC 98 Validate BST** using min/max bounds from memory
- Write **LC 236 Lowest Common Ancestor** using the bottom-up return pattern
- Write **LC 102 Level Order Traversal** using the `queue.size()` level snapshot
- Write **LC 215 Kth Largest** using a size-k min-heap
- State time/space complexity for all four problems and compare heap vs full sort

---

## 1. Intro

Tree problems split into two recursion directions:
- **Top-down**: ancestors pass constraints/state *down* → used in LC 98 (bounds)
- **Bottom-up**: children return results *up*, parent combines → used in LC 236 (found targets)

Traversal has two shapes:
- **DFS**: go deep (recursion), used when the answer depends on subtrees
- **BFS**: go level by level (queue), used when you need levels or shortest paths

For top-k problems, a **size-k heap** beats sorting everything.

---

## 2. Short Notes — Patterns

### Tree DFS — passing bounds downward (LC 98)
- BST rule is **ancestor-level**: every node in left subtree < ancestor, every node in right subtree > ancestor
- Pass `(min, max)` bounds down each call
- Check `min < node.val < max` at each node
- Left child gets `(min, node.val)`; right child gets `(node.val, max)`
- Use `long` bounds so `Integer.MIN_VALUE`/`MAX_VALUE` nodes don't break checks
- **Trap**: local parent-child check (`left.val < node.val < right.val`) is WRONG — it passes `[5,1,4,null,null,3,6]`

### Tree DFS — returning state upward (LC 236)
- Base case: `null`, `p`, or `q` → return current node
- Recurse left → `left`, recurse right → `right`
- Both non-null → current node is the **split point = LCA**
- One side non-null → propagate that side up
- Both null → return null
- **Invariant**: each call returns the LCA if found in its subtree, or the one target it found, or null

### Tree BFS — level order (LC 102)
- Queue starts with root; loop while non-empty
- **Snapshot `size = queue.size()` at start of each level**
- Pop `size` nodes → append to current level list → push non-null children
- Time O(n), Space O(w) where w = max width

### Heap for top-k (LC 215)
- **Min-heap of size k**: keep only the k largest seen so far
- If heap size > k → pop smallest (weakest candidate)
- New number > root → replace root
- End: root = kth largest
- Time O(n log k), beats O(n log n) full sort when k ≪ n
- Java: `PriorityQueue<Integer>` = min-heap; `(a,b) -> b-a` = max-heap

---

## 3. Code Templates

### LC 98 — Validate BST
```java
class Solution {
    public boolean isValidBST(TreeNode root) {
        return validate(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }
    private boolean validate(TreeNode node, long min, long max) {
        if (node == null) return true;
        if (node.val <= min || node.val >= max) return false;
        return validate(node.left, min, node.val)
            && validate(node.right, node.val, max);
    }
}
```
- Time O(n), Space O(h)

### LC 236 — Lowest Common Ancestor
```java
class Solution {
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        if (root == null || root == p || root == q) return root;

        TreeNode left = lowestCommonAncestor(root.left, p, q);
        TreeNode right = lowestCommonAncestor(root.right, p, q);

        if (left != null && right != null) return root;   // split point = LCA
        return left != null ? left : right;               // propagate up
    }
}
```
- Time O(n), Space O(h)

### LC 102 — Level Order Traversal
```java
class Solution {
    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> result = new ArrayList<>();
        if (root == null) return result;

        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);

        while (!queue.isEmpty()) {
            int size = queue.size();              // snapshot this level
            List<Integer> level = new ArrayList<>();
            for (int i = 0; i < size; i++) {
                TreeNode node = queue.poll();
                level.add(node.val);
                if (node.left != null) queue.offer(node.left);
                if (node.right != null) queue.offer(node.right);
            }
            result.add(level);
        }
        return result;
    }
}
```
- Time O(n), Space O(w)

### LC 215 — Kth Largest Element
```java
class Solution {
    public int findKthLargest(int[] nums, int k) {
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        for (int num : nums) {
            minHeap.offer(num);
            if (minHeap.size() > k) minHeap.poll();  // keep k largest
        }
        return minHeap.peek();                       // root = kth largest
    }
}
```
- Time O(n log k), Space O(k)

---

## 4. Problem Map

| LC | Name | Pattern | Key Idea |
|---|---|---|---|
| 98 | Validate BST | DFS top-down | Pass min/max bounds down |
| 236 | Lowest Common Ancestor | DFS bottom-up | Return state up; both sides non-null = LCA |
| 102 | Level Order Traversal | BFS | `queue.size()` snapshot per level |
| 215 | Kth Largest Element | Heap | Min-heap of size k |

---

## 5. Quick Reference — When to Use What

- Answer depends on **ancestors** → DFS top-down with bounds/state
- Answer combines **subtrees** → DFS bottom-up with return values
- Need **levels / distance / shortest path** → BFS with queue
- Need **top-k / kth** → size-k heap (O(n log k))
- Need **all nodes visited once** → either DFS or BFS, O(n)

---

## 6. Common Bugs
- LC 98: local parent-child check instead of bounds → passes invalid trees
- LC 98: `int` bounds instead of `long` → fails on `Integer.MIN_VALUE`
- LC 236: forgetting the `root == p || root == q` base case → misses ancestor case
- LC 102: not snapshotting `queue.size()` → levels merge into one list
- LC 215: using a max-heap of size k → gives kth *smallest*; use min-heap
