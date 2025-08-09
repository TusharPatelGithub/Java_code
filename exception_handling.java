public class exception_handling {
    public static void main(String[] args) {
        int a=10; int b=0;int c;
       try{ c=a/b;
        System.out.println(c);
       }
       catch(ArithmeticException ss){
        System.out.println("any number can't devide by zero: ");

       }

    }
    
}
