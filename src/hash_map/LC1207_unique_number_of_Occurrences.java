package hash_map;

import java.util.HashMap;
import java.util.HashSet;

public class LC1207_unique_number_of_Occurrences {

    public static boolean Unique(int[] a){
    HashMap<Integer,Integer> map=new HashMap<>();
    HashSet<Integer> set=new HashSet<>();
        int n=a.length;
        for(int i=0;i<n;i++){
            map.put(a[i],map.getOrDefault(a[i],0)+1);
        }

        for(int ferq:map.values()){
            if(!set.add(ferq)){
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        int[] a={1,5,5};
        boolean ans=Unique(a);
        System.out.println(ans);
    }

}
