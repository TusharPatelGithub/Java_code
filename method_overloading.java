//This program is also an example of compile time polymorphism



class A{
    int a=10;
    int b=20;
    int  c=a+b;
    void sum(){
    System.out.println(c);
    }
    void sum(int x,int y){
      int z=x+y;
    System.out.println(z);
}
 void sum(int u,double v){
      double w=u+v;
    System.out.println(w);
 }
}




public class method_overloading {
    public static void main(String[] args) {
        A r=new A();
        r.sum();
        r.sum(100, 200.5);
        r.sum(200, 500);

        
    }
    
}
