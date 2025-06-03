package recursion;

public class PowerOfThree {
    public static void main(String[] args) {
        int n = 81;
        String nn = "123";
        boolean result = powerOfThree(n);
        System.out.println(result);
    }

    private static boolean powerOfThree(int n) {
        if((double)n/3 == 1 || n == 1){
            return true;
        }
        if(n%3 == 0) {
            return powerOfThree(n/3);
        }
        return false;
    }
}