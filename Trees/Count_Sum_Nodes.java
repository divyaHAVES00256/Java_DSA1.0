
public class Count_Sum_Nodes{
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

        //count nodes O(n)
        static int  count(Node root){
            if (root == null){
                return 0; //nulll node
            }

            int lh = count(root.left);
            System.out.println("lh " + lh); 

            int rh = count(root.right);
            System.out.println("rh " + rh);

            return lh+rh+1;
        }

        //sum of nodes O(n)
        static int  sum(Node root){
            if(root==null){
                return 0;
            }

            int lh = sum(root.left);
            int rh = sum(root.right);

            return lh+rh+root.data;

            // Queue<Node> q = new LinkedList<>();
            // q.add(root);
            // int sum =0;
            // while(!q.isEmpty()){
            //     //remove node
            //     Node node = q.remove();

            //     //add it to the sum
            //     sum+=node.data;
            //     System.out.println(sum);

            //     //add L and R child of the node
            //     if(node.left != null){
            //         q.add(node.left);
            //     }
            //     if(node.right != null){
            //         q.add(node.right);
            //     }
            // }

            // return sum;
        }
    }

   public static void main(String[] args) {
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.right.right = new Node(6);
        root.right.right.right = new Node(7);

        // System.out.println(BinaryTree.count(root));

        System.out.println(BinaryTree.sum(root));
    } 
}
