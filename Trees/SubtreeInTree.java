public class SubtreeInTree {
    static class Node{
        int data;
        Node left;
        Node right;

        Node(int data){
            this.data = data;
            this.right = null;
            this.left = null;
        }
    }
    //check heigt from where node becomes element of subtree
    static int height(Node root){
        if(root==null){
            return 0;
        } else {
            int leftHeight = height(root.left);
            int rightHeight = height(root.right);
            return Math.max(leftHeight, rightHeight) + 1;
        }
    }

    static boolean sub2(Node root1, Node root2){
        if (root1 == null && root2 == null) return true;
        if (root1 == null || root2 == null) return false;
        if(root1.data == root2.data){
            if(height(root1)==height(root2)){
                // Both node values and heights match, check left and right
                return sub(root1.left, root2.left) && sub(root1.right, root2.right);
            } else {
                return false;
            }
        } else {
            // Try to find a match in left or right subtree of root1
            return sub(root1.left, root2) || sub(root1.right, root2);
        }
    }
    
    static boolean isIdentical(Node root1, Node root2) {
        if (root1 == null && root2 == null) return true;
        if (root1 == null || root2 == null) return false;
        if (root1.data != root2.data) return false;

       
        return isIdentical(root1.left, root2.left) && isIdentical(root1.right, root2.right);
    }

    static boolean sub(Node root1, Node root2) {
        if (root2 == null) return true;
        if (root1 == null) return false;
        if (root1.data == root2.data && isIdentical(root1, root2)) {
            return true;
        }
        return sub(root1.left, root2) || sub(root1.right, root2);
    }

   public static void main(String[] args) {
        Node root = new Node(1);
        // root.left = new Node(2);
        // root.right = new Node(3);
        // root.left.left = new Node(4);
        // root.left.right = new Node(9);
        // // root.left.left.right = new Node(6);
        // root.right.right = new Node(8);
        

        Node root2 = new Node(2);
        // root2.left = new Node(4);
        // root2.right = new Node(5);
        // root2.right.right = new Node(6);

        System.out.println( sub(root, root2));
       
    } 
}
