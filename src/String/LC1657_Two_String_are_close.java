package String;

import java.util.Arrays;

public class LC1657_Two_String_are_close {
    public static boolean closeStrings(String word1, String word2) {
        int[] f1=new int[26];
        int[] f2=new int[26];

        if(word1.length()!=word2.length()){
            return false;
        }

        for(int i=0;i<word1.length();i++){
            int index1=word1.charAt(i)-'a';
            int index2=word2.charAt(i)-'a';

            f1[index1]++;
            f2[index2]++;
        }

        for(int i=0;i<26;i++){
            if((f1[i]==0)!=(f2[i]==0)){
                return false;
            }
        }

        Arrays.sort(f1);
        Arrays.sort(f2);

        return Arrays.equals(f1,f2);
    }

    public static void main(String[] args) {
        String a="abc";
        String b="bca";
        boolean ans=closeStrings(a,b);
        System.out.println(ans);

    }
}
