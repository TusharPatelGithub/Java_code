import java.util.Scanner;

public class EvenSum {
    public static void main(String[] args) {
      Scanner sc=new Scanner(System.in);
      int n=sc.nextInt();
      int arr[]=new int[n];
      int sum=0;
      for(int i=0;i<arr.length;i++){
        arr[i]=sc.nextInt();
        if(arr[i]%2==0){
            int num=arr[i];
            sum=sum+num;

        }
      }System.out.println(sum);
    }
    
}
