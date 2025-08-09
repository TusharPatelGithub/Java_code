import java.util.ArrayList;

public class practice{
    public static void main(String[] args) {
        ArrayList <Integer> l=new ArrayList<>();
        l.add(10);
        l.add(20);
        l.add(30);
        l.add(40);
        int max=Math.max(0, 0)
        int s=l.size();
        l.sort();
        for (int i = 0; i < s/2; i++) {
            int temp=Integer.valueOf(l.get(i));
            l.set(i,l.get(s-1));
            l.set(s-1, temp);
            s--;
           
        }
        System.out.println(l);
    }
}