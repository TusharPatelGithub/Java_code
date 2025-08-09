public class Basic{
    public static void bubble(int n[]){
        
        for (int i = 0; i < n.length-1; i++) {
            for (int j = 0; j < n.length-i-1; j++) {
                if(n[j]>n[j+1]){
                    int temp=n[j];
                    n[j]=n[j+1];
                    n[j+1]=temp;
                }
            }
        }for (int i = 0; i < n.length; i++) {
            System.out.print(n[i]+" ");
        }
        System.out.println();
    }
    public static void Selection(int n[]){
        for (int i = 0; i < n.length-1; i++) {
            int min_idx=i;
            for (int j = i+1; j < n.length; j++) {
                if(n[min_idx]>n[j]){
                    min_idx=j;
                }
            }int temp=n[i];
            n[i]=n[min_idx];
            n[min_idx]=temp;

        }
        for (int i = 0; i < n.length; i++) {
            System.out.print(n[i]+" ");
        }
        System.out.println();
    }
    // public static void Insertion(int n[]){
    //     for (int i = 0; i < n.length-1; i++) {
    //         for (int j = i+1; j >=1; j--) {
    //             if(n[j]<n[j-1]){
    //                 int temp=n[j];
    //                 n[j]=n[j-1];
    //                 n[j-1]=temp;
    //             }
    //             else break;
    //         }
    //     }for (int i = 0; i < n.length; i++) {
    //         System.out.print(n[i]+" ");
    //     }
    //     System.out.println();
    // }
    public static void main(String[] args) {
        int n[]={4,5,3,2,1};
        bubble(n);
        Selection(n);
        // Insertion(n);
        }
}
