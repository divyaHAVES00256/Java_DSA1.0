public class Diameter_Tree {
    static class Node{
        int data;
        Node right;
        Node left;

        Node(int data){
            this.data = data;
            this.right = null;
            this.left = null;
        }
    }

    static class BinaryTree{
        public static int idx = -1;

        public static Node buildTree(int nodes[]){
            idx++;
            if(nodes[idx] == -1){
                return null;
            }

            //preorder = N L R
            Node newNode = new Node(nodes[idx]);
            System.out.println(newNode.data);
            newNode.left = buildTree(nodes);
            newNode.right = buildTree(nodes);

            return newNode;
        }
    }

    static int height(Node root){
        if(root== null){
            return 0;
        }
        int lh = height(root.left);
        int rh = height(root.right);

        return Math.max(lh, rh)+1;
    }

    //n^2
    static int diameter(Node root){
        if(root == null) {
            return 0;
        }
        int lh = height(root.left);
        int ld = diameter(root.left);
        System.out.println("l " + lh + ld);

        int rh = height(root.right);
        int rd = diameter(root.right);
        System.out.println("r " + rh + rd);

  
        int self_d = lh+rh+1;

        return Math.max(self_d, Math.max(ld, rd));

    }
    public static void main(String[] args) {
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.left.right.right = new Node(8);
        root.left.right.right.right = new Node(9);


        System.out.println(diameter(root));
    }
}
