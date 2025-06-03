package recursion;

public class Palindrome {

    public static void main(String[] args) {
        String str = "malajyalam";
        boolean res = checkPalindrome(str, 0, str.length()-1);
        int i = str.toCharArray().length;
        System.out.println(res);
    }

    private static boolean checkPalindrome(String str, int l, int r) {
        if(l>r){
            return true;
        }
        if(str.charAt(l) == str.charAt(r))
            return checkPalindrome(str, l+1, r-1);
        else return false;
    }
}
