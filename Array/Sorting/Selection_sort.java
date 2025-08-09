public class Selection_sort {
    public static void S_short(int arr[]){
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]+ " ");
        }
    }
    public static void main(String[] args) {
        int arr[]={1,-2,-4,8,0,3};
        
        for (int i = 0; i < arr.length-1; i++) {
            int min_idx = i; // Start from i, as the first element of the unsorted part
            for(int j = i+1; j < arr.length; j++) { // Loop through unsorted part only
                if(arr[j] < arr[min_idx]) {
                    min_idx = j;
                }
            }
            // Swap the found minimum element with the element at index i
            int temp = arr[i];
            arr[i] = arr[min_idx];
            arr[min_idx] = temp;
        }
        
        S_short(arr); // Print the sorted array
    }
}
