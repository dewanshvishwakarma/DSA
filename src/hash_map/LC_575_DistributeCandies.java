package hash_map;

import java.util.HashMap;

public class LC_575_DistributeCandies {
    public int distributeCandies(int[] c) {
        int n=c.length;
        int p=n/2;

        HashMap<Integer,Integer> map=new HashMap<>();

        for(int num:c){
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        int s=map.size();

        if(p==s){
            return p;
        }
        if(p<s){
            return p;
        }

        if(s<p){
            return s;
        }
        return -1;
    }
}
