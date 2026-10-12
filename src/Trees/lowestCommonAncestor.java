package Trees;
import java.util.*;
public class lowestCommonAncestor {
        // Level order se tree banana
        public static Node buildTree(int[] arr) {
            if (arr.length == 0 || arr[0] == -1) {
                return null;
            }
            Node root = new Node(arr[0]);

            Queue<Node> q = new LinkedList<>();
            q.add(root);

            int i = 1;

            while (!q.isEmpty() && i < arr.length) {

                Node current = q.poll();

                // Left child
                if (i < arr.length && arr[i] != -1) {
                    current.left = new Node(arr[i]);
                    q.add(current.left);
                }
                i++;

                // Right child
                if (i < arr.length && arr[i] != -1) {
                    current.right = new Node(arr[i]);
                    q.add(current.right);
                }
                i++;
            }

            return root;
        }
        // Lowest Common Ancestor
        public static Node lowestCommonAncestor(
                Node root, Node p, Node q) {

            if (root == null || root == p || root == q) {
                return root;
            }
            Node left = lowestCommonAncestor(root.left, p, q);
            Node right = lowestCommonAncestor(root.right, p, q);

            if (left != null && right != null) {
                return root;
            }

            if (left != null) {
                return left;
            }

            return right;
        }
        // Given value ki node find karna
        public static Node findNode(Node root, int value) {

            if (root == null) {
                return null;
            }

            if (root.val == value) {
                return root;
            }

            Node left = findNode(root.left, value);

            if (left != null) {
                return left;
            }

            return findNode(root.right, value);
        }
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            System.out.print("Enter number of nodes: ");
            int n = sc.nextInt();

            int[] arr = new int[n];

            System.out.println("Enter level order (-1 for null):");

            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
            }
            Node root = buildTree(arr);

            System.out.print("Enter p: ");
            int pValue = sc.nextInt();

            System.out.print("Enter q: ");
            int qValue = sc.nextInt();

            Node p = findNode(root, pValue);
            Node q = findNode(root, qValue);

            Node ans = lowestCommonAncestor(root, p, q);

            if (ans != null) {
                System.out.println("Lowest Common Ancestor = " + ans.val);
            } else {
                System.out.println("LCA not found");
            }
        }

}
