import java.util.*;

public class LCA {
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
    public static boolean  path(Node root, Node n, ArrayList<Node> path){
        if(root == null) return false;
        if(root == n) {
            path.add(root);
            return true;
        }
        
        //insert
        path.add(root);

        ///left right child
        if(path(root.left, n, path) == false && path(root.right, n, path) == false){
            if(!path.isEmpty()){
                path.remove(path.size()-1);//remove last ele
            }
            return false;
        } else {
            return true;
        }

        
    }

    public static int lca(Node root, Node n1, Node n2){
        ArrayList<Node> a1 = new ArrayList<>();
        ArrayList<Node> a2 = new ArrayList<>();

        boolean p1 = path(root, n1, a1);
        boolean p2 = path(root, n2, a2);
        int ans = -1;
        if(p1 == false || p2 == false){
            return -1;
        }

        int i;
        for(i = 0; i < a1.size() && i < a2.size(); i++) {
            if(a1.get(i) != a2.get(i)) {
            break;
            }
            ans = a1.get(i).data;
        }
        return ans;

    }

    public static void main(String[] args) {
        // 0
        // 1
        //2 3
        //4 5 6 7
        // 9
       
        Node root = new Node(1);

        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.left.left.right = new Node(9);
        root.right.right = new Node(7);
        root.right.left = new Node(6);
        ArrayList<Node> path = new ArrayList<>();
        ArrayList<Node> path1 = new ArrayList<>();


        path(root, root.right.left,path );
        path(root, root.left.left.right,path1 );
        
        System.out.println(lca(root, root.right.left, root.left.left.right));

        for(int i =0; i<path.size(); i++){
            System.out.print(" " + path.get(i).data);
        }
        System.out.println();

        for(int i =0; i<path1.size(); i++){
            System.out.print(" " + path1.get(i).data);
        }

    }
}
