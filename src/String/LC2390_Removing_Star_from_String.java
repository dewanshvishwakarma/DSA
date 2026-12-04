package String;

import java.util.Stack;

public class LC2390_Removing_Star_from_String {
    public String removeStars(String s) {
        Stack<Character> stack = new Stack<>();
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)=='*'){
                stack.pop();
            }else{
                stack.push(s.charAt(i));
            }
        }

        StringBuilder ans=new StringBuilder();
        for(char ch:stack){
            ans.append(ch);
        }

        return ans.toString();
    }
}
