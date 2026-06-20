
public class LCA2 {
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

    static Node lca(Node root, int n1, int n2){
        //either null, or node is found
        if(root == null) return  root;
        if( root.data == n1 || root.data == n2){
            System.out.println(root.data + " root ");
            return root;
        }

        Node lefttree = lca(root.left, n1, n2);
        Node righttree = lca(root.right, n1, n2);

        //both nodes in left subtree
        if(righttree == null){
            System.out.println(root.data + " left root ");
            return lefttree;
        }

        //bot nodes in right subtree
        if(lefttree == null){
            System.out.println(root.data + " right root ");
            return righttree;
        }

        System.out.println(root.data + " rootlast ");
        return root; //when both lefttree n righttree is not null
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
        
        
        System.out.println(lca(root, root.left.data, root.left.left.right.data).data);

        

    }
}
