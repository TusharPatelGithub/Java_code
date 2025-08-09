class program1 {
   int roll;
   String name;
}
public class main{
    public static void main(String[] args) {
       program1 obj1=new program1();
       System.out.println(obj1.roll);
       System.out.println(obj1.name);

       program1 obj2=new program1();
       obj2.roll=1;
       obj2.name="Tushar";
       System.out.println(obj1.roll);
       System.out.println(obj2.name);
    }
}
