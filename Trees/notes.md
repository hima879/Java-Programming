# Trees — DFS & BFS Notes

## What is a Binary Tree?
- Tree where every node has **at most 2 children** (left, right)
- **Root** = top node, **leaf** = node with no children
- No cycles, no shared children — hierarchy, not graph
- **Depth** of node = edges from root to it
- **Height** of tree = longest path from root to leaf
- **Complete tree** = all levels filled except maybe last, filled left→right
- **BST** = left < node < right, for **every** node (global rule, not just parent-child)

## DFS (recursion)
- **Go deep first**: fully explore left subtree, then right
- Base case: `node == null`
- Three orders — **only difference is where the visit line sits**:
  - **Preorder** → node, left, right
  - **Inorder** → left, node, right *(on BST = sorted output)*
  - **Postorder** → left, right, node
- Uses **call stack** → Space: O(h)
- Mental model: "solve left, solve right, combine at node"

## BFS (Queue)
- **Level by level**: visit all nodes at depth d before depth d+1
- `Queue<TreeNode> q = new LinkedList<>();`
- Push root → poll → push children
- Level-by-level: `int size = q.size()` before inner loop
- Uses **queue** → Space: O(w), where w = max width

## DFS vs BFS — when to use
| | DFS | BFS |
|---|---|---|
| Structure | recursion / stack | queue |
| Explores | deep first | level by level |
| Space | O(h) | O(w) |
| Good for | path problems, subtree info, BST checks | shortest path (unweighted), level order, nearest node |

## Complexity
- Time: **O(n)** — every node visited once (both DFS & BFS)
- Space: **O(h)** DFS / **O(w)** BFS

## Java gotchas
- `q.poll()` returns `null` if empty (safe); `q.remove()` throws
- Always null-check children before `offer`
- `TreeNode` = data only; traversal methods static in driver class
- One `public` class per file → file name = public class name

## Traversal outputs (tree 1-7)
```text
    1
   / \
  2   3
 / \ / \
4  5 6  7
```
- Preorder : 1 2 4 5 3 6 7
- Inorder  : 4 2 5 1 6 3 7
- Postorder: 4 5 2 6 7 3 1
- BFS      : 1 2 3 4 5 6 7
