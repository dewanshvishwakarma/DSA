package Two_pointer;

import java.util.Arrays;

public class LC_455_Assign_coke {
    public int findContentChildren(int[] g, int[] s) {
        Arrays.sort(s);
        Arrays.sort(g);
        int count=0;
        int m=s.length;
        int n=g.length;

        int i=0;
        int j=0;
        while(i<n && j<m){
            if(s[j]>=g[i]){
                count++;
                i++;
                j++;
            }else{
                j++;
            }
        }
        return count;

    }
}
