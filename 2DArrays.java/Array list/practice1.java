import java.util.ArrayList;

public class practice1 {
    public static void main(String[] args) {
        ArrayList <Integer>l2=new ArrayList<>();
        // int x=l1.size();
        ArrayList <Integer>l1=new ArrayList<>();
        l1.add(9);
        l1.add(9);
        l1.add(9);
        l1.add(9);
        l1.add(9);
        l1.add(9);
        l2.add(9);
        l1.add(9);
        l1.add(9);
        l2.add(9);
        l2.add(9);
        l1.add(9);
        l1.add(9);
        l2.add(9);
        l2.add(9);
        l2.add(9);
        int x=l1.size();
        // System.out.println(x);
        int y=l2.size();
        // System.out.println(y);
        int x1=l1.size();
        int y1=l2.size();
        int max=Math.max(x, y);
        int min=Math.min(x,y);
        if(y>x){
            int temp=y;
            y=x;
            x=temp;
            l2.add(0);
        }   else{
            l1.add(0);
        }     
        // System.out.println(l1);
        // System.out.println(l2);
        for(int i=min;i<=max;i++){
            if(x1>y1) l2.add(0);
            else{
                l1.add(0);
            }
        // }System.out.println(l1);
        // System.out.println(l2);
    }
    
}
