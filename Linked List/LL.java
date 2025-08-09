import java.util.LinkedList;

public class LL {

    public static class Node{
        int data;// store value
        Node Next;//store address
        Node(int x){
        this.data=x;
        this.Next=null;
    }
    }
    public static void main(String[] args) {
        Node N1=new Node(5);
        Node N2=new Node(7);
        Node N3=new Node(1);
        Node N4=new Node(2);
        Node N5=new Node(3);
        N1.Next=N2; 
        N2.Next=N3;
        N3.Next=N4;
        N4.Next=N5;

        LinkedList n1=new LinkedList<>();


        Node temp=N1; //printing the list
        while(temp!=null){
            System.out.print(temp.data+" ");
            temp=temp.Next;
        }
    }
    
}
