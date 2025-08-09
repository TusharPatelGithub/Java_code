public class linkedList {
    public static class InsertAtLast{

    }
    public static class Node{
        int data;
        Node next;
        Node(int data){
            this.data=data;
        }
    }
    public static void main(String[] args) {
        Node a=new Node(10);
        Node b=new Node(20);
        a.next=b;
        System.out.println(a.data);
    }
    
}
