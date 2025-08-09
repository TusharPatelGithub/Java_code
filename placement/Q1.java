// take positive integer and tell it is divisible by 5 or 3 but not divisible by 15

import java.util.Scanner;

public class Q1 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        if(n%5==0 || n%3==0 ){
            if(n%15!=0){
                System.out.println("Yes:");
            }
        }else{
            System.out.println("Wrong number:");
        }
    }
    
}
