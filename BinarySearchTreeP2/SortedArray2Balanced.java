public class SortedArray2Balanced {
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
    public static Node BalancedBST(int arr[], int lb, int ub) {
        if(lb>ub) {
            return null;
        }
        int mid = (lb+ub)/2;
        Node root = new Node(arr[mid]);
        root.left = BalancedBST(arr, lb, mid-1);
        root.right = BalancedBST(arr, mid+1, ub);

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
        int arr [] = {3,5,6,8,10,11,12};
        Node root = BalancedBST(arr, 0, arr.length-1);
        preorder(root);
    }
}
