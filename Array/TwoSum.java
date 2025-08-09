public class TwoSum {
    public static void main(String[] args) {
        int arr[]={3,2,7,-1};
        int num=9;
        for(int i=1;i<arr.length;i++){
            for(int j=i+1;j<arr.length;j++){
                if(arr[i]+arr[j]==num){
                    System.out.println(arr[i]+" "+ arr[j]);
                }
            }
            
        }
    }
    
}
