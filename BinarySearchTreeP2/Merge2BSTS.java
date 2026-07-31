
import java.util.ArrayList;

public class Merge2BSTS {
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

    public static void inorder(ArrayList<Integer>bct, Node root) {
        if(root == null) {
            return;
        }

        inorder(bct, root.left);
        bct.add(root.data);
        inorder(bct, root.right);
    }

    public static void merge(ArrayList<Integer>bct1,ArrayList<Integer>bct2, ArrayList<Integer>finalArr) {
        int i=0,j=0;
        while(i<bct1.size()&&j<bct2.size()) {
            if(bct1.get(i)<bct2.get(j)) {
                finalArr.add(bct1.get(i));
                i++;
            } else {
                finalArr.add(bct2.get(j));
                j++;
            }
        }

        while(i<bct1.size()) {
            finalArr.add(bct1.get(i));
            i++;
        }
        while(j<bct2.size()) {
            finalArr.add(bct2.get(j));
            j++;
        }
    }

    public static Node buildBST(ArrayList<Integer> finalArr, int lb, int ub) {
        if(lb>ub) {
            return null;
        }
        int mid = (lb+ub)/2;
        Node root = new Node(finalArr.get(mid));
        root.left = buildBST(finalArr, lb, mid-1);
        root.right = buildBST(finalArr, mid+1, ub);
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
        Node root1 = new Node(2);
        root1.left = new Node(1);
        root1.right = new Node(4);

        Node root2 = new Node(9);
        root2.left = new Node(3);
        root2.right = new Node(12);

        ArrayList<Integer> bct1 = new ArrayList<>();
        ArrayList<Integer> bct2 = new ArrayList<>();
        ArrayList<Integer> finalArr = new ArrayList<>();
        inorder(bct1, root1);
        inorder(bct2, root2);
        merge(bct1, bct2, finalArr);

        Node root = buildBST(finalArr, 0, finalArr.size()-1);
        preorder(root);

    }
}
