// import java.util.HashSet;

// import java.util.Arrays;

public class q1876 {
    public static void main(String[] args) {
        // Scanner sc=new Scanner(System.in);
      int temperatures[]={73,74,75,71,69,72,76,73};
       int i=0;
        int j=i+1;
        int n=temperatures.length;
        int ans[]=new int[n];
        while(i<n&&j<n){
            if(temperatures[i]<temperatures[j]){
                ans[i]=j-i;
                i++;
                j=i+1;
            }else{
                j++;
            }
        }

    }
}
