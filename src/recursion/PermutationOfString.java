package recursion;

import java.util.ArrayList;
import java.util.List;

public class PermutationOfString {

    public static void main(String[] args) {
        String s = "abc";
        List<String> result = new ArrayList<>();

        boolean[] visited = new boolean[s.length()];
        String current = "";
        StringBuilder builder = new StringBuilder(current);
//        builder.deleteCharAt();
                String dd ="124";
        Character cdd = dd.charAt(0);
        Character ch = 'A';
//        dd.charAt(0)
//                Character.to
        Character.isDigit(ch);
//        Character.isLowerCase()

        helper(s, result, builder, visited);
//        System.out.println(result.size());
//        for(String iii: rebuisult){
//            System.out.println(iii);
//        }
    }

    private static void helper(String s, List<String> result, StringBuilder current, boolean[] visited) {

        if(current.length() == s.length()){
//            System.out.println("return is "+current.toString());
            result.add(current.toString());
            return;
        }

        for(int i=0;i<s.length();i++){
            System.out.println("current is "+current+ " index is "+i+" "+visited[i]);
            if(visited[i]){
                continue; //skip the current itr
            }
            current.append(s.charAt(i));
            visited[i] = true;
            helper(s,result, current, visited);
            System.out.println("before > I am here after return "+ "current is "+current+ " index is "+i+" "+visited[i]);
            current.deleteCharAt(current.length()-1);
            visited[i] = false;
            System.out.println("I am here after return "+ "current is "+current+ " index is "+i+" "+visited[i]);
            System.out.println("I am here after return for visured"+ "0 "+visited[0]+ " 1 "+visited[1]+" 2 "+visited[2]);
        }
    }
}
