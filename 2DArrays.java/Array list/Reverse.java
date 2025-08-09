import java.util.ArrayList;

public class Reverse {
    static void ReverseList(ArrayList<Integer> l1){
        int i=0; int j=l1.size()-1;

        int temp=Integer.valueOf(l1.get(i));
        l1.set(i,l1.get(j));
        l1.set(j,temp);


        i++;
        j--;
    }
    public static void main(String[] args) {
        ArrayList <Integer> l1=new ArrayList<>();
        l1.add(10);
        l1.add(20);
        l1.add(30);
        l1.add(40);
        l1.add(50);
        l1.add(60);
        System.out.println(l1);
        ReverseList(l1);
        System.out.println(l1);
        
    }
    
}
