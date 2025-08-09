public class Testing {
    public static void print(Student s1){
        System.out.println(s1.name+" "+s1.marks+" "+s1.roll);
        return;
    }
    public static void main(String[] args) {
        Student s1=new Student();
        s1.roll=62;
        s1.marks=96.5;
        s1.name="Tushar";
        print(s1); 
        // System.out.println(s1.name);
    }
    
}
