public class MergTwoSortedArray {
    public static void print(int arr[]){
        for(int ele : arr){
            System.out.print(ele+ " ");
        }
    }
    public static void merge(int a[], int b[], int c[]){
        int i=0, j=0, k=0;
        while(i<a.length && j<b.length){
            if(a[i]<=b[j]) c[k++] = a[i++];
            else c[k++] = a[i++];
        }  
        while(j<b.length) c[k++] = b[j++];
        while(i<a.length) c[k++] = a[i++];
    }
    public static void main(String[] args) {
        int a[] = {10,20,30,40,50,60,70,80,90};
        int b[]= {21,22,32,52,62};
        // print(a);
        // print(b);
        int c[] = new int[a.length+b.length];
        merge(a,b,c);
        print(c);
        
    }
    
}
