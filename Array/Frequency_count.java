import java.util.Scanner;

public class Frequency_count {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the Searched Element: ");
        int x=sc.nextInt();
        int count =0;
        
        int arr[]=new int[5];
        for (int i = 0; i < arr.length; i++) {
            arr[i]=sc.nextInt();
        }
    //   System.out.println(CountOccurance(arr, x, count));
        // System.out.println(LastIndex(arr, x));
        System.out.println(Greater_than(arr, x));
        
    }static int CountOccurance(int arr[],int x,int count){
        for (int i = 0; i < arr.length; i++) {
            if(arr[i]==x){
                count++;
            }
        }return count;
    }
    static int LastIndex(int arr[],int x){
        int lastI=-1;
        for (int i = 0; i < arr.length; i++) {
            if(arr[i]==x){
                lastI=i;
            }
        }return lastI;
    }
    static int Greater_than(int arr[],int x){
        int count=0;
        for (int i = 0; i < arr.length; i++) {
            if(arr[i]>x){
                count++;
            }
        }return count;
    }
    
}
