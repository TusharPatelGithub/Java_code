import java.util.*;
public class Hashmap {
    public static void main(String[] args) {
        HashMap<String,Integer> hm=new HashMap<>();

        // insertion 
        hm.put("tushar",53);
        hm.put("ayush",59);
        hm.put("tushar",57);
        // System.out.println(hm);

        //for searching key
        // System.out.println(hm.containsKey("tushar"));

        // for geting element of a key
        System.out.println(hm.get("tushar"));

        // // how to iterate over each value
        // for(Map.Entry<String,Integer> e:hm.entrySet()){
        //     System.out.print(e.getValue());
            // 
            // System.out.print(e.getKey());
            // System.out.println();
        // }
    }
    
}
