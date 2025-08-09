
// Implementaion of linked list by using oops concept

public class Implementation {
    public static class Node{
        int data;
        Node next;
        Node(int data){
            this.data=data;
        }
    }
    public static class linkedlist{
        int size;
        Node head=null;
        Node tail=null;

       void delete(int idx) {
    if (idx < 0 || idx >= size) {
        System.out.println("Invalid index");
        return;
    }

    if (idx == 0) {
        head = head.next;
        if (head == null) {
            tail = null;  // list becomes empty
        }
        size--;
        return;
    }

    Node temp = head;
    for (int i = 1; i <= idx - 1; i++) {
        temp = temp.next;
    }

    temp.next = temp.next.next;

    if (idx == size - 1) {
        tail = temp;  // if last node is deleted, update tail
    }

    size--;
}
        void addAtindex(int idx,int val){
            if(idx>size+1){
                System.out.println("Enter the valid index:");
            }
            else if(idx<1){
                System.out.println("Enter the valid index:");
            }
            if(idx==size+1){
                insertatLast(val);
                return;
            }else if(idx==1){
                inserAtbegining(val);
                return;
            }
            Node temp=new Node(val);
            Node t =head;
            for(int i=1;i<=size-1;i++){
                
              if(i==idx-1){
                temp.next=t.next;
                t.next=temp;
              }
              t=t.next;
            }

        }
        void inserAtbegining(int val){
            Node temp=new Node(val);
            if(head==null){
                head=temp;
                tail=temp;
            }else{
                temp.next=head;
                head=temp;
            }
            size++;
            // System.out.println();
        }
        void insertatLast(int val){
            Node temp=new Node(val);
            if(head==null){
                head=temp;
                tail=temp;
            }else{
                
                tail.next=temp;
                tail=temp;
            }
            // System.out.println();
            size++;
        }
        void display(){
            Node temp=head;
            while(temp!=null){
                System.out.print(temp.data+" ");
                temp=temp.next;
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        linkedlist ll=new linkedlist();
        ll.insertatLast(1);
        ll.insertatLast(2);
        ll.insertatLast(4);
        ll.insertatLast(8);
        ll.insertatLast(16);
        ll.insertatLast(32);
        // ll.display();
        // System.out.println(ll.size);
        ll.addAtindex(7,10 );
        ll.display();
        // ll.delete(0);
        // ll.display();
    }
    
}
