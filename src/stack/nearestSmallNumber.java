package stack;

import java.util.ArrayList;
import java.util.*;

public class nearestSmallNumber {
    public static void main(String[] args) {
        List<Integer> res = leftSmaller(7, new int[]{19, 19, 19, 19, 19, 19, 19});
        for(Integer r: res){
            System.out.println(r);
        }
    }
    static List<Integer> leftSmaller(int n, int a[])
    {
        //code here
        List<Integer> result = new ArrayList<>();
        java.util.Stack<Integer> values = new java.util.Stack<>();
        for(int i=0;i<n;i++){

            while(!values.isEmpty() && a[i] <= values.peek()){
                values.pop();
            }

            if(values.isEmpty()){
                result.add(-1);
                values.push(a[i]);
            }

            int top = values.peek();
            if(a[i]>top){
                values.push(a[i]);
                result.add(top);
            }

        }
        return result;
    }
}
