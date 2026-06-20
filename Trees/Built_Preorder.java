public class Built_Preorder{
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
            System.out.println(newNode.data);
            newNode.left = buildTree(nodes);
            newNode.right = buildTree(nodes);

            return newNode;
        }
    }

    

    public static void main(String[] args){
        int nodes[] = {8, 2, 4, -1, -1, 5, -1, -1, 3, -1, 6, -1, -1};
        BinaryTree tree = new BinaryTree();
        Node root = tree.buildTree(nodes);

        System.out.println( root.data);
    }
}