public class Newll {
    
    public static class Node {
    int data;
    Node Next;
    Node(int data){
        this.data=data;
    }
    }
    public static void display(Node head){
        while(head!=null){
            System.out.print(head.data+" ");
            head=head.Next;
        }   
    }
    public static void displayrRec(Node head){
        if(head==null){
            return;
        }System.out.print(head.data+" ");
        displayrRec(head.Next);
    }
    public static int lengthList(Node head){
        int count=0;
        while(head!=null){
           count++;
            head=head.Next;
        }   
        return count;
    }
    public static void main(String[] args) {
        Node x1 =new Node(5);
        Node x2 =new Node(6);
        Node x3 =new Node(7);
        Node x4 =new Node(8);
        Node x5 =new Node(1);
        x1.Next=x2;
        x2.Next=x3;
        x3.Next=x4;
        x4.Next=x5;
        // printing the linked list using for loop
        // Node temp=x1;
        // for(int i=0;i<5;i++){
        //     System.out.print(temp.data+" ");
        //     temp=temp.Next;
        // }


        // printing the linked list by using while loop
        Node temp=x1;
        // while(temp!=null){
        //     System.out.print(temp.data+" ");
        //     temp=temp.Next;
        // }

        // Pirinting the list by using function
        display(temp);


        // printing the list by using recursion
        // displayrRec(temp);

        // finding the length of the list
        // System.out.println(lengthList(temp));


    }
    
}
