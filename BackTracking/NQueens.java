public class NQueens {
    public static void main(String[] args) {
        int n=4;
        char ch[][]=new char[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                ch[i][j]='.';
            }
            System.out.println();
        }
        queen(ch,0);
    }
    public static void queen(char ch[][],int row){
        int n=ch.length;
        if(row==n){
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    System.out.print(ch[i][j]);
                }
                System.out.println();
            }
            System.out.println();
            return;
        }
        for(int i=0;i<n;i++){
            if(IsSafe(ch,i,row)){
                ch[row][i]='Q';
                queen(ch, row+1);
                ch[row][i]='.';
            } 
        }
    }
    public static boolean IsSafe(char ch[][],int col,int row){
        //row
        int n=ch.length;
        for(int i=0;i<n;i++){
            if(ch[row][i]=='Q') return false;
        }
        //column
        for(int i=0;i<n;i++){
            if(ch[i][col]=='Q') return false;
        }
         // Check upper-left diagonal
        for (int i = row - 1, j = col - 1; i >= 0 && j >= 0; i--, j--) {
            if (ch[i][j] == 'Q') return false;
        }

        // Check upper-right diagonal
        for (int i = row - 1, j = col + 1; i >= 0 && j < n; i--, j++) {
            if (ch[i][j] == 'Q') return false;
        }

        return true;
    }

}
