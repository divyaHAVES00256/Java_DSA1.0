public class Search {
    public static class Node{
        int data;
        Node next;

        public Node(int data){
            this.data=data;
            this.next=null;
        }
    }
    public static Node head;
    public static Node tail;
    public static int len;
    public void addl(int data){
        Node newn = new Node(data);
        len++;
        if(head==null){
            head=tail=newn;
            return;
        }
        tail.next=newn;
        tail=newn;
    }
    public int size(){
        Node temp = head;
        int cnt = 0;
        while(temp!=null){
            cnt++;
            temp=temp.next;
        }
        return cnt;
    }
    //iterativ search
    public int searchkey(int val){
        Node temp = head;
        int i = 0;
        while(temp!=null){
            if(temp.data==val){
                return i;
            }
            temp=temp.next;
            i++;
        }
        return-1;

        // for(int i = 0; i<size(); i++){
        //     if(temp.data==val){
        //         return i;
        //     }
        //     temp=temp.next;
        // }
        // return -1;
    }
    //recursion search
    public int searchkey1(int val, Node temp){
        if(temp==null){
            return -1;
        }
        if(temp.data==val){
            return 0;
        }
        int idx = searchkey1(val, temp.next);
        if(idx==-1){
            return -1;
        }
        return idx+1;
    }
    public int searchkey2(int val, int i, Node temp){
        if(temp==null){
            return -1;
        }
        if(temp.data==val){
            return i;
        }
        return searchkey2(val, i+1, temp.next);
    }

    public static void main(String[] args) {
        Search ll = new Search();
        ll.addl(1);
        ll.addl(2);
        ll.addl(3);
        ll.addl(4);
        ll.addl(-5);
        ll.addl(-8);

        System.out.println(ll.searchkey(-5));

        // Node temp = head;
        // System.out.print(ll.searchkey2(-5, 0, temp));

        Node tem = head;
        System.out.println(ll.searchkey1(10, tem));
    }
}
