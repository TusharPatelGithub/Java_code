public class q2 {
    public static int mastery(int a,int b){
        if(b==0){
            return 0;
        }return a+mastery(a,b-1);
    }
    public static void main(String[] args) {
        System.out.println(mastery(3,4));
    }
    
}
