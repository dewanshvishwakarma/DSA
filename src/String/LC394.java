package String;

import TREE.LC662_max_bidth_in_binary_tree;

import java.util.Stack;

public class LC394 {
        public String decodeString(String s) {
            Stack<LC662_max_bidth_in_binary_tree.Solution.Pair<StringBuilder, Integer>> stack = new Stack<>(); // (prevStr, repeatCount)
            StringBuilder currStr = new StringBuilder();
            int currNum = 0;

            for (final char c : s.toCharArray())
                if (Character.isDigit(c)) {
                    currNum = currNum * 10 + (c - '0');
                } else {
                    if (c == '[') {
                        stack.push(new LC662_max_bidth_in_binary_tree.Solution.Pair<>(currStr, currNum));
                        currStr = new StringBuilder();
                        currNum = 0;
                    } else if (c == ']') {
                        final LC662_max_bidth_in_binary_tree.Solution.Pair<StringBuilder, Integer> pair = stack.pop();
                        final StringBuilder prevStr = pair.getKey();
                        final int n = pair.getValue();
                        currStr = prevStr.append(currStr.toString().repeat(n));
                    } else {
                        currStr.append(c);
                    }
                }
            return currStr.toString();


        }

}
