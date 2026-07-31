
import java.util.ArrayList;

public class BST2Balanced {
    static class Node {
        int data;
        Node left;
        Node right;

        Node (int data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }

    public static void  inorder(Node root, ArrayList<Integer> inorder) {
        if(root==null) {
            return;
        }
        inorder(root.left, inorder);
        inorder.add(root.data);
        inorder(root.right, inorder);
    }

    public static Node createBST(ArrayList<Integer> inorder, int lb, int ub) {
        if(lb>ub) {
            return null;
        }
        int mid = (lb+ub)/2;
        Node root = new Node(inorder.get(mid));
        root.left = createBST(inorder, lb, mid-1);
        root.right = createBST(inorder, mid+1, ub);

        return root;
    }

    public static Node balancedBST(Node root) {
        ArrayList<Integer> inorderArr = new ArrayList<>(); //Sorted Inorder seq
        inorder(root, inorderArr);

        // Create BST
        root = createBST(inorderArr, 0, inorderArr.size()-1);
        return root;
    }
    
    public static void preorder(Node root) {
        if(root == null) {
            return;
        }

        System.out.print(root.data + " ");
        preorder(root.left);
        preorder(root.right);
    }

    public static void main(String[] args) {
        Node root = new Node(8);
        root.left = new Node(6);
        root.left.left = new Node(5);
        root.left.left.left = new Node(3);
        
        root.right = new Node(10);
        root.right.right = new Node(11);
        root.right.right.right = new Node(12);

        root = balancedBST(root);
        preorder(root);
    }
}
