import java.util.*;
class A{
    int a=100;
    int b=200;
    void sum(){
        int s1=a+b;
        System.out.println("Sum is: " + s1);
    }
    int u=500;
    int v=100;
    void sub(){
        int s2=a-b;
        System.out.println("Sub is: " + s2);
    }
}
class B extends A{
    int x=10;
    int y=5;
    void multiply(){
        int s3=x*y;
        System.out.println("multiply is: " + s3);
    }
    int a=200;
    int b=100;
    void div(){
        int s4=a/b;
        System.out.println("Division  is: " + s4);
    }
}
class C extends B{
    int m=10;
    int n=5;
    void modulus(){
        int s5=m%n;
        System.out.println("modulus  is: " + s5);
    }

}


public class inheritance {
    public static void main(String[] args) {
        C t=new C();
        t.sum();t.sub();t.multiply();t.div();t.modulus();
        
    }

    
}