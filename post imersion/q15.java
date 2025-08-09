public class q15 {
    public static void fun(int n) {
        if(n<1) return;
        fun(n/2);
        System.out.println(n); 
    }
    public static void main(String[] args) {
        fun(8);
    }
    
}
