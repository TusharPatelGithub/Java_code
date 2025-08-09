import java.util.Arrays;

public class Anagram {
    public static void main(String[] args) {
        String strs[] = {"eat","tea","tan","ate","nat","bat"};
        String strs1[]=new String[strs.length];
        for(int i=0;i<strs.length;i++){
            System.out.print(strs[i]+" ");
        }
		System.out.println();
		for(int i=0;i<strs.length;i++){
            char a[]=strs[i].toCharArray();
            Arrays.sort(a);
            strs1[i]=new String(a);
        }for(int i=0;i<strs1.length;i++){
            System.out.print(strs1[i]+" ");
        }
    }
    
}
