public class Sort0_1 {
    public static void main(String[] args) {
        int arr[]={0,1,0,0,1,1,1,1};
        int noOfZeroes=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==0){
                noOfZeroes++;
            }
            }
            for(int i=0;i<noOfZeroes;i++){
                arr[i]=0;
            }
            for(int i=noOfZeroes;i<arr.length;i++){
                arr[i]=1;
            
        }
    }
    
}
