public class CircularQ_Array {
    public static class Queue {
        static int arr[];
        static int size;
        static int rear;
        static int front;

        Queue(int n) {
            arr = new int[n];
            size = n;
            rear = -1;
            front = -1;
        }

        //isEmpty
        public boolean isEmpty() {
            return rear==-1 && front==-1;  
        }

        //isFull
        public boolean isFull() {
            return (rear+1)%size == front;
        }

        //add to last
        public void add(int data) {
            if(isFull()){
                System.out.println("Overflow");
                return;
            }
            //add first element
            if(front==-1){
                front=0;
            }
            rear = (rear+1)%size;
            arr[rear] = data;
        }

        //remove front front
        public int remove(){
            if(isEmpty()){
                System.out.println("Underflow");
                return -1;
            }

            int res = arr[front];

            //last ele deletion
            if(rear == front){
                rear = front = -1;
            } else {
                front = (front+1)%size;
            }

            return res;
        }

        //peek
        public int peek(){
            if(isEmpty()){
                System.out.println("Underflow");
                return -1;
            }
            return arr[front];
        }
    }

    public static void main(String[] args) {
        Queue q = new Queue(5);
        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);
        q.add(5);

        q.remove(); //1
        q.add(6);

        q.remove(); //2
        q.add(7);

        // 6 7(R) 3(F) 4 5
        //op 3 4 5 6 7
        while(!q.isEmpty()) {
            System.out.println(q.peek());
            q.remove();
        }
    }
}
