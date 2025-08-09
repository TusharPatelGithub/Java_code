public class q4 {
    public static void fun(int n){
        if(n==0) return;
        else{
            fun(n-1);
            System.out.println(n);
        }
    }
    public static void main(String[] args) {
        fun(3);
    }
}
