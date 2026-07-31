
import java.util.ArrayList;

public class BST {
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

    public static Node insert(Node root, int val) {
        if(root==null) {
            return new Node(val);
        }
        if(root.data>val) {
            root.left = insert(root.left, val);
        } else {
            root.right = insert(root.right, val);
        }
        return root;
    }

    public static void inorder(Node root) {
        if(root==null) {
            return;
        }

        inorder(root.left);
        System.out.print(root.data + " ");
        inorder(root.right);
    }

    public static boolean search(Node root, int key) {
        if(root==null) {
            return false;
        }
        if(key == root.data) {
            return true;
        } 

        if(key<root.data) {
            return search(root.left, key);
        } else {
            return search(root.right, key);
        }
    }

    public static Node delete(Node root, int val) {
        if(root.data < val) {
            root.right = delete(root.right, val);
        } else if(root.data>val) {
            root.left = delete(root.left, val);
        } else {
            // Case - 1 Leaf node 
            if(root.left==null && root.right==null) {
                return null;
            }

            // Case 2 - Single Child
            if(root.left==null) {
                return root.right;
            } else if (root.right == null) {
                return root.left;
            }

            // Case 3 - Two child
            Node IS = findIS(root.right);
            root.data = IS.data;
            root.right = delete(root.right, IS.data);
        }
        return root;
    }

    public static Node findIS(Node root) {
        while (root.left!= null) {
            root = root.left;
        }
        return root;
    }

    public static void printInRange(Node root, int k1, int k2) {
        if(root==null) {
            return;
        }
        if(k1<=root.data && k2>=root.data) {
            printInRange(root.left, k1, k2);
            System.out.print(root.data + " ");
            printInRange(root.right, k1, k2);
        } else if (root.data>k2) {
            printInRange(root.left, k1, k2);
        } else {
            printInRange(root.right, k1, k2);
        }
    }

    public static void printPath(ArrayList<Integer> path) {
        for(int i=0; i<path.size(); i++) {
            System.out.print(path.get(i)+ " -> ");
        }
        System.out.println("Null");
    }

    public static void rootToLeafPath(Node root, ArrayList<Integer> path) {
        if(root == null) {
            return;
        }
        path.add(root.data);
        if(root.left==null && root.right==null) {
            // System.out.println(path);
            printPath(path);
        }
        rootToLeafPath(root.left, path);
        rootToLeafPath(root.right, path);
        path.remove(path.size()-1);
    }

    public static boolean isValidBST (Node root, Node min, Node max) {
        if(root==null) {
            return true;
        }

        if(min != null && root.data <= min.data) {
            return false;
        } else if (max != null && root.data>= max.data) {
            return false;
        }

        return isValidBST(root.left, min, root) && isValidBST(root.right, root, max);
    }

     

    public static void main(String[] args) {
        int values[] = {8,5,3,1,4,6,10,11,14};
        Node root = null;

        for(int i=0; i<values.length; i++) {
            root = insert(root, values[i]);
        }

        // inorder(root);
        // System.out.println(search(root, 8));

        // root = delete(root, 5);

        // inorder(root);
        // printInRange(root, 1, 6);

    
        // rootToLeafPath(root, new ArrayList<>());

        if(isValidBST(root, null, null)) {
            System.out.println("Valid");
        } else {
            System.out.println("Not Valid");
        }
    }
}
