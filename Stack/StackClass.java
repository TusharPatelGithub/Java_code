public class StackClass {
    static class Node{
        int data;
        Node next;
        public Node(int data){
            this.data=data;
            next=null;
        }
    }
    static class stack{
        public static Node head;
        public static boolean isEmpty(){
            return head==tail;
        }
        //push function
        public static void push(int data){
            Node newNode=new Node(data);
            if(isEmpty()){
                head =newNode;
                return;


            }
            newNode.next=head;
            head=newNode;
        }
        // pop function
        public static int pop(int data){
            if(isEmpty()){
                return -1;
            }
            int top=head.next;
            return top;
        }
        // peek
        public static int peek(int data){
            if(isEmpty()){
                return -1;
            }
            return head.data;
        }


    }
    public static void main(String[] args) {
        stack s=new stack();
        s.push(1);
        s.push(2);
        s.push(3);
        s.push(4);
        s.push(5);
        s.push(6);
        s.push(7);

    }
    }
    
}
