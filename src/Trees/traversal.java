package Trees;
import java.util.*;

public class traversal {
    private static void levelOrderRtoL(Node root){   // right to left
        Queue<Node> q= new LinkedList<>();
        if(root!=null) q.add(root);
        while(q.size()>0){
            Node temp= q.remove();
            System.out.print(temp.val+" ");
            if(temp.right!=null) q.add(temp.right);
            if(temp.left!=null) q.add(temp.left);
        }
        System.out.println();
    }
    private static void levelOrderLtoR(Node root){   // left to right
        Queue<Node> q= new LinkedList<>();
        if(root!=null) q.add(root);
        while(q.size()>0) {
            Node temp = q.remove();
            System.out.print(temp.val + " ");
            if (temp.left != null) q.add(temp.left);
            if (temp.right != null) q.add(temp.right);
        }
    }
    private static void preorder(Node root){
        if(root==null) return;
        System.out.print(root.val+" ");
        preorder(root.left);
        preorder(root.right);
    }

    private static void inorder(Node root){
        if(root==null) return;
        inorder(root.left);
        System.out.print(root.val+" ");
        inorder(root.right);
    }

    private static void postorder(Node root){
        if(root==null) return;
        postorder(root.left);
        postorder(root.right);
        System.out.print(root.val+" ");
    }
    public static void main(String[] args) {
        Node a= new Node(1); // a is root
        Node b = new Node(2);
        Node c = new Node(3);
        Node d = new Node(4);
        Node e = new Node(5);
        Node f = new Node(6);
        Node g = new Node(7);
        Node h= new Node(8);
        Node i = new Node(9);

        a.left=b; a.right=c;
        b.left=d; b.right=e;
        c.left=f; c.right=g;
        e.left=h; f.right=i;
        System.out.print("preorder: ");
        preorder(a);
        System.out.println();

        System.out.print("inorder: ");
        inorder(a);
        System.out.println();

        System.out.print("postorder: ");
        postorder(a);
        System.out.println();

        System.out.print("Level Order left to right: ");
        levelOrderLtoR(a);
        System.out.println();

        System.out.print("Level Order right to left: ");
        levelOrderRtoL(a);

    }

}
