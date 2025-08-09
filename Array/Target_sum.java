import java.util.Scanner;

public class Target_sum {
    static int Triplet_sum(int n[],int t){
        int count =0;
        for (int i = 0; i < n.length; i++) {
            for (int j = i+1; j < n.length; j++) {
                for (int j2=j+1 ; j2 < n.length; j2++) {
                    if(n[i]+n[j]+n[j2]==t){
                        count++;
                    }
                }
            }
        }return count;
    }
    static int pair_sum(int n[],int t){
        int count =0;
        for (int i = 0; i < n.length; i++) {
            for (int j = i+1; j < n.length; j++) {
                if(n[i]+n[j]==t){
                    count++;
                }
            }
        }return count;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n[]=new int[5];
        System.out.println("Enter the target sum: ");
        int t=sc.nextInt();
        for (int i = 0; i < n.length; i++) {
            n[i]=sc.nextInt();
        }
        System.out.println(Triplet_sum(n, t));
    }
    
}
