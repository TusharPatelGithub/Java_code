public class method1 {
    public static void main(String[] args) {
        Algebra A1=new Algebra(10,20);
        System.out.println(A1.add);
    }
    public static int sum(int x,int y){
        return x+y;

    }
    
}
class Algebra{
    Algebra(int x,int y){
       int add=x+y;

    }
}
