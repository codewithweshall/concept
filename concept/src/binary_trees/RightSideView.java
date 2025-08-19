package binary_trees;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class RightSideView {


    public static List<Integer> rightSideViewByBFS(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        if (root == null) return result;

        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);

        while (!queue.isEmpty()) {
            int levelSize = queue.size();  // Number of nodes at current level

            for (int i = 0; i < levelSize; i++) {
                TreeNode node = queue.poll();

                // If it's the last node in this level, add to result
                if (i == levelSize - 1) {
                    result.add(node.val);
                }

                if (node.left != null) queue.offer(node.left);
                if (node.right != null) queue.offer(node.right);
            }
        }

        return result;
    }


    public static List<Integer> rightSideViewByDFS(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        dfs(root, 0, result);
        return result;
    }

    private static void dfs(TreeNode node, int level, List<Integer> result) {
        if (node == null) return;

        if (level == result.size()) {
            result.add(node.val);  // First node at this level
        }

        dfs(node.right, level + 1, result);  // Right first
        dfs(node.left, level + 1, result);   // Then left
    }

    public static void main(String[] args) {
        // Example 1: Balanced Tree
        TreeNode root1 = new TreeNode(1);
        root1.left = new TreeNode(2);
        root1.right = new TreeNode(3);
        root1.left.left = new TreeNode(4);
        root1.left.right = new TreeNode(5);
        root1.right.right = new TreeNode(6);
        long start = System.nanoTime();
        System.out.println("Right View 1 by BFS: " + rightSideViewByBFS(root1)
                + " Time taken : " + (System.nanoTime() - start) );
        start  = System.nanoTime();
        System.out.println("Right View 1 by DFS: " + rightSideViewByDFS(root1)
                + " Time taken : " + (System.nanoTime() - start) );
        // Example 2: Left-skewed Tree
        TreeNode root2 = new TreeNode(10);
        root2.left = new TreeNode(20);
        root2.left.left = new TreeNode(30);
        root2.left.left.left = new TreeNode(40);
         start = System.nanoTime();
        System.out.println("Right View 2 by BFS: " + rightSideViewByBFS(root2)
                + " Time taken : " + (System.nanoTime() - start) );
        start  = System.nanoTime();
        System.out.println("Right View 2 by DFS: " + rightSideViewByDFS(root2)
                + " Time taken : " + (System.nanoTime() - start) );

        // Example 3: Right-skewed Tree
        TreeNode root3 = new TreeNode(7);
        root3.right = new TreeNode(8);
        root3.right.right = new TreeNode(9);
        root3.right.right.right = new TreeNode(10);
        root3.right.right.right.right = new TreeNode(11);
        start = System.nanoTime();
        System.out.println("Right View 3 by BFS: " + rightSideViewByBFS(root3)
                + " Time taken : " + (System.nanoTime() - start) );
        start  = System.nanoTime();
        System.out.println("Right View 3 by DFS: " + rightSideViewByDFS(root3)
                + " Time taken : " + (System.nanoTime() - start) );

        // Example 4: Full Binary Tree
        TreeNode root4 = new TreeNode(15);
        root4.left = new TreeNode(25);
        root4.right = new TreeNode(35);
        root4.left.left = new TreeNode(45);
        root4.left.right = new TreeNode(55);
        root4.right.left = new TreeNode(65);
        root4.right.right = new TreeNode(75);
        start = System.nanoTime();
        System.out.println("Right View 4 by BFS: " + rightSideViewByBFS(root4)
                + " Time taken : " + (System.nanoTime() - start) );
        start  = System.nanoTime();
        System.out.println("Right View 4 by DFS: " + rightSideViewByDFS(root4)
                + " Time taken : " + (System.nanoTime() - start) );

        // Example 5: Deep Tree (Height > 6)
        TreeNode root5 = new TreeNode(100);
        TreeNode curr = root5;
        for (int i = 101; i <= 107; i++) {
            curr.left = new TreeNode(i);
            curr = curr.left;
        }
        root5.right = new TreeNode(200);
    }


}
