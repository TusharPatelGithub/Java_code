public class InsersionLL {
    public static class Node{
        int data;
        Node next;
        Node(int data){
            this.data=data;
        }
    }
    public static class linkedList {
        Node head=null;
        Node tail=null;
        int size=0;
        void insertAthead(int val){
            Node temp=new Node(val);
            if(head==null){
                head=temp;
                tail=temp;
                
            }else{
                temp.next=head;
                head=temp;
            }
            size++;
        }
        int getValue(int idx){
            Node temp=head;
            for(int i=1;i<=idx;i++){
                temp=temp.next;
            }
            return temp.data;
        }
        void insertAt(int idx,int val){
            Node t=new Node(val);
            Node temp = head;
            if(idx==size){
                InserAtlast(val);
                return;
            }
            else if(idx==0){
                insertAthead(val);
                return;
            }
            for (int i = 0; i <idx-1; i++) {
                temp=temp.next;
            }
            t.next=temp.next;
            temp.next=t;
            size++;
        }
        void InserAtlast(int val){
           Node temp=new Node(val);
            if(head==null){
                head=temp;
                
            }
            else{
                tail.next=temp;
                
            }
            tail=temp;
            size++;
            } 
            void deleteAtidx(int idx){
                if(idx==0){
                    head=head.next;
                }
                Node temp=head;
                for(int i=1;i<=idx-1;i++){
                    temp=temp.next;
                }
                temp.next=temp.next.next;
                if(idx==size-1){
                    tail=temp;
                }size--;
            }
            void display(){
                Node temp=head;
                while (temp!=null) {
                    System.out.print(temp.data+" ");
                    temp=temp.next;
                }
                System.out.println();
        }
    }
    public static void main(String[] args) {
        linkedList ll=new linkedList();
        ll.InserAtlast(5);
        ll.InserAtlast(6);
        ll.InserAtlast(7);
        ll.InserAtlast(8);
        // ll.display();
        ll.insertAt(1, 11);
        ll.display();
        // System.out.println(ll.size);
        // System.out.println(ll.getValue(4));
        ll.deleteAtidx(2);
        ll.display();

    }
    
}
