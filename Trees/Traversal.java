import java.util.*;
public class Traversal{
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

        //PreorderTraversal O(n);
        public static void preorder(Node root){
            if(root == null){
                // System.out.print(-1 + " ");
                return;
            }

            System.out.print(root.data + " "); //N
            preorder(root.left); //L
            preorder(root.right); //R
        }

        //inorder traversal O(n);
        public static void inorder(Node root){
            if(root == null){
                // System.out.print(-1 + " ");
                return;
            }

            inorder(root.left); //L
            System.out.print(root.data + " "); //N
            inorder(root.right); //R
        }

        //postorder traversal O(n);
        public static void postorder(Node root){
            if(root == null){
                System.out.print(-1 + " ");
                return;
            }

            postorder(root.left); //L
            postorder(root.right); //R
            System.out.print(root.data + " "); //N
            
        }

        //levelorder traversal
        public static void levelorder(Node root){
            Queue<Node> q = new LinkedList<>();
            int hgt  = 0;
            if(root == null){
                hgt = 0;
            }
            q.add(root);
            q.add(null);

            while(!q.isEmpty()){
                Node node = q.remove();

                if(node == null){
                    hgt++;
                    System.out.println();  //new line
                    if(q.isEmpty()){
                        break;
                    } else {
                        q.add(null);
                    }
                } else {
                    //node in the quue
                    System.out.print(node.data+" ");
                    if(node.left != null){
                        q.add(node.left);
                    } 
                    if(node.right != null){
                        q.add(node.right);
                    }
                }
            }
            System.out.println(" height " + hgt);

            // Queue<Node> q = new LinkedList<>();
            // q.add(root);

            // while(!q.isEmpty()){
            //     //remove node
            //     Node node = q.remove();
            //     System.out.print(node.data);
            //     //add L and R child of the node
            //     if(node.left != null){
            //         q.add(node.left);
            //     }
            //     if(node.right != null){
            //         q.add(node.right);
            //     }
            // }
        }
    }

    

    public static void main(String[] args){
        int nodes[] = {1, 2, 4, -1, -1, 5, -1, -1, 3, -1, 6, -1, -1}; //preoder  -> tree
        BinaryTree tree = new BinaryTree();
        Node root = tree.buildTree(nodes);

        // System.out.println( root.data);
        System.out.println( "traversal preorder");
        // tree.preorder(root); // tree -> preorder

        System.out.println( "traversal inorder");
        // tree.inorder(root);

        System.out.println( "traversal postorder");
        // tree.postorder(root);

        System.out.println( "traversal levelorder");
        tree.levelorder(root);
    }
}