// Genrate all binary strings of length n without consecutive 1's

import java.util.Scanner;

public class Binary_Strings {
    public static void print(int n,String s){
        int m=s.length();
        if(m==n){
            System.out.println(s);
            return;
        }
        if(m==0||s.charAt(m-1)=='0'){
            print(n, s+'0');
            print(n, s+'1');
        }else{
            print(n, s+'0');
        }
       
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        print(n,"");
    }
    
}
