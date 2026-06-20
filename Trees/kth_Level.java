
import java.util.*;

public class kth_Level {
    public static class Node{
        int data;
        Node left;
        Node right;

        Node(int data){
            this.data = data;
            this.right = null;
            this.left = null;
        }
    }
    //using levelorder
    public static void kthLevel(Node root, int k){
        Queue<Node> q = new LinkedList<>();
        ArrayList<Integer> ans = new ArrayList<>();
        q.add(null);
        q.add(root);
        int level = 0;

        while(!q.isEmpty()){
            //find node
            Node node = q.remove();

            //if null
            if(node == null){
                //increse levvel
                level++;
                //if levvel is equal to k
                q.add(null);

                if(level==k){
                    //add all elements in the queue to ans
                    while(!q.isEmpty() && q.peek() != null){
                        ans.add(q.remove().data);
                    }
                    break;
                }
            } else {
                //add left child
                if(node.left != null){
                    q.add(node.left);
                }

                //add right child
                if(node.right != null){
                    q.add(node.right);
                }
            }
            
        }

        System.out.println(ans);

    }
    //using preorder
    public static void level(Node root, int level, int k){
        if(root == null){
            return;
        }
        if(level == k) {
             System.out.print(root.data + " ");
        }
        level(root.left, level+1, k);
        level(root.right, level+1, k);
    }

    public static void main(String[] args) {
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.left.left.right = new Node(9);
        root.right.right = new Node(7);
        root.right.left = new Node(6);

        kthLevel(root, 3);
        level(root, 1, 4);
    }
}
