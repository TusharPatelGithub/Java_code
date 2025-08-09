public class Merge_Two_Sorted_array {
    public static void print(int c[]){
        for (int i = 0; i < c.length; i++) {
            System.out.println(c[i]);  // Fixed to use c[i] instead of c[k]
        }
    }

    public static void merge(int a[], int b[], int c[], int i, int j, int k){
        while(i < a.length && j < b.length){
            if(a[i] <= b[j]){  // Fixed to compare a[i] and b[j] instead of a[i] and b[i]
                c[k] = a[i];
                i++;
            } else {
                c[k] = b[j];
                j++;
            }
            k++;
        }
        
        if(i == a.length){
            while(j < b.length){
                c[k] = b[j];
                j++;
                k++;  // Fixed to increment k
            }
        } else if(j == b.length){  // Changed to else if
            while(i < a.length){
                c[k] = a[i];
                i++;
                k++;
            }
        }
    }

    public static void main(String[] args) {
        int a[] = {1, 3, 5, 7, 9};
        int b[] = {2, 4, 6, 8, 10};
        int i = 0, j = 0, k = 0;
        int c[] = new int[a.length + b.length];
        merge(a, b, c, i, j, k);
        print(c);
    }
}
