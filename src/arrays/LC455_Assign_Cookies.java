package arrays;

import java.util.Arrays;

public class LC455_Assign_Cookies {

    public static int findContentChildren(int[] g, int[] s) {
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

    public static void main(String[] args) {
        int[] g={1,2,3};
        int[] s={1,1};

       int ans= findContentChildren(g,s);
        System.out.println(ans);

    }
}
