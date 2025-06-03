package stack;

import java.util.PriorityQueue;
import java.util.Stack;

public class ExpressionReduntnt {

    public static void main(String[] args) {
        PriorityQueue<int[]> heap = new PriorityQueue<>();
        Solution so = new Solution();
        int res = so.checkRedundancy("(b+c-d+(c))");
        System.out.println(res);
    }
}
class Solution {
    public static int checkRedundancy(String s) {
        // code here
        Stack<Character> stack = new Stack<>();
        int result = 0;
        for(int i=0;i<s.length();i++){
            if(s.charAt(i) == ')'){
                boolean operand = false;
                while(stack.peek() != '(' ){
                    Character popped = stack.pop();
                    if(popped.equals('+') || popped.equals('-') ||
                            popped.equals('*') || popped.equals('/')){
                        operand = true;
                    }
                    // if(popped == )
                }
                stack.pop();
                if(!operand == true) return -1;
            }else {
                stack.push(s.charAt(i));
            }
        }
        return result;
    }
}