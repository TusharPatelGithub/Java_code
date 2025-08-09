public class Implementation2 {
    public static class Node{
        int data;
        Node next;
        Node(int data){
            this.data=data;
        }

    }
    public static class linkedlist{
        int size=0;
        Node head=null;
        Node tail=null;
        void addatlast(int val){
            Node temp=new Node(val);
            if(head==null){
                head=temp;
                tail=temp;
            }else{
                tail.next=temp;
                tail=temp;
            }
            size++;

        }
        void insertAtfirst(int val){
            Node temp=new Node(val);
            if(head==null){
              addatlast(val);
            }else{
                temp.next=head;
                head=temp;
            }
            size++;
        }
        void addAtidx(int idx,int val){
            Node temp=new Node(val);
            Node t=head;
            if(idx==1){
                insertAtfirst(val);
            }else if(idx==size){
                addatlast(val);
            }else{
                for(int i=1;i<=idx-1;i++){
                    
                    if(i==idx-1){
                    temp.next=t.next;
                    t.next=temp;
                    break;
                    }
                    t=t.next;
                }
            }
        }
        void display(){
            Node temp=head;
            while(temp!=null){
                System.out.print(temp.data+" ");
                temp=temp.next;
            }
        }
    }
    public static void main(String[] args) {
        linkedlist ll=new linkedlist();
        ll.addatlast(5);
         ll.addatlast(8);
         ll.addatlast(10);
        ll.insertAtfirst(4);
        ll.addAtidx(4,100);
        ll.display();
    }
    
}
