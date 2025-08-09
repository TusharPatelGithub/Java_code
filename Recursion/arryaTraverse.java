public class arryaTraverse {
    public static void print(int i,int arr[]){
        if(i==arr.length){
            return;
        }else{
            System.out.println(arr[i]);
            print(i+1, arr);
        }
    }
    public static void main(String[] args) {
        int arr[]={5,69,36,14,75,58,30};
        print(0,arr);

    }
    
}
