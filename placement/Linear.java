import java.util.Scanner;
public class Linear {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the searching element: ");
        int x=sc.nextInt();
        System.out.println("Enter the size of element: ");
        int n=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        boolean flag=false;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==x){
                flag=true;
                break;
            }
        }if(flag==false){
            System.out.println("Not found:");
        }else{
            System.out.println("Found: ");
        }
    }
    
}
