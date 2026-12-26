package hash_map;

import java.util.HashSet;

public class LC202_HappyNumber {

    public static boolean isHappy(int n) {
        HashSet<Integer> set=new HashSet<>();

        while (true){

            int sum=0;

            while (n!=0){
                int digit=n%10;
                int s=digit*digit;
                sum+=s;

                n=n/10;
            }

            n=sum;

            if (sum==1){
                return true;
            }

            if (set.contains(n)){
                return false;
            }
            set.add(n);
        }
    }


    public static void main(String[] args) {
        int num=2;
        boolean ans=isHappy(num);
        System.out.println(ans);
    }
}
