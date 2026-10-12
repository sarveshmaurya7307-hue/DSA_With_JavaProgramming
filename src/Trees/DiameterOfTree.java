package Trees;

public class DiameterOfTree {
        public int level(Node root) {
            if (root == null) {
                return 0;
            }

            return 1 + Math.max(level(root.left), level(root.right));
        }

        public int diameterOfBinaryTree(Node root) {

            if (root == null) {
                return 0;
            }

            // Diameter passing through current root
            int mydia = level(root.left) + level(root.right);

            // Diameter of left subtree
            int left = diameterOfBinaryTree(root.left);

            // Diameter of right subtree
            int right = diameterOfBinaryTree(root.right);

            return Math.max(mydia, Math.max(left, right));
        }

}
