

public class Height_Tree {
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

    //Build tree
    //O(n)
    static class BinaryTree{
        public static int idx = -1;

        public static Node buildTree(int nodes[]){
            idx++;
            if(nodes[idx] == -1){
                return null;
            }

            //preorder = N L R
            Node newNode = new Node(nodes[idx]);
            // System.out.println(newNode.data);
            newNode.left = buildTree(nodes);
            newNode.right = buildTree(nodes);

            return newNode;
        }

        //find height O(n) using dfs
        static int  height(Node root){
            if (root == null){
                return 0; //leaf node
            }

            int lh = height(root.left);
            System.out.println("lh " + lh);
            int rh = height(root.right);
            
            System.out.println("rh " + rh);


            int max_h = Math.max(lh, rh)+1;

            return max_h;
        }
    }

    

   public static void main(String[] args) {
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.left.right.right = new Node(8);
        root.left.right.right.right = new Node(9);


        System.out.println(BinaryTree.height(root));

    } 
}
