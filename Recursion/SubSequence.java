public class SubSequence {
    static void print(String str,int n,String ans,int idx){
        if(idx==n){
            System.out.println(ans);
            return;
        }print(str, n, ans+str.charAt(idx), idx+1);
        print(str, n, ans, idx+1);
    }
    public static void main(String[] args) {
        String str="abc";
        int n=str.length();
        int idx=0;
        String ans="";
        print(str,n,ans,idx);
    }
    N
}
