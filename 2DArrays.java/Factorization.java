import java.util.ArrayList;

public class Factorization {
    public static void main(String[] args) {
        int n=60;
        ArrayList <Integer>l=new ArrayList<>();
        for(int i=1;i*i<=n;i++){
            if(n%i==0){
                l.add(i);
                l.add(n/i);
            }
        }System.out.println(l);
    }
    
}
