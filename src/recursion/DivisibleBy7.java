package recursion;

public class DivisibleBy7 {

    public static void main(String[] args) {
        boolean result = checkDivisible(30);
        System.out.println(result);
    }

    private static boolean checkDivisible(int n) {
        if(n == 0){
            return true;
        }
        if(n < 0){
            return false;
        }

        return checkDivisible(n-7);
    }
}
