public class q8 {
    public static int fun(int n){
        if(n==0) return 0;
        return fun(n-1);
    }
    public static void main(String[] args) {
        System.out.println(fun(3));
    }
    
}
