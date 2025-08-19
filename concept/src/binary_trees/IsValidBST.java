package binary_trees;

public class IsValidBST {


    public static boolean isValidBST(TreeNode root) {
        return validate(root, null, null);
    }

    private static boolean validate(TreeNode node, Integer min, Integer max) {
        if (node == null) return true;

        if ((min != null && node.val <= min) || (max != null && node.val >= max))
            return false;

        return validate(node.left, min, node.val) &&
                validate(node.right, node.val, max);
    }

    public static void main(String[] args) {
//      5
//     / \
//    3   8
//   / \   \
//  2   4   9

        TreeNode bstRoot = new TreeNode(5);
        bstRoot.left = new TreeNode(3);
        bstRoot.right = new TreeNode(8);
        bstRoot.left.left = new TreeNode(2);
        bstRoot.left.right = new TreeNode(4);
        bstRoot.right.right = new TreeNode(9);
        System.out.println(isValidBST(bstRoot));
    }
}
