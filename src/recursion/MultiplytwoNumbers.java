package recursion;

public class MultiplytwoNumbers {

    public static void main(String[] args) {
        int result = multipleTwoNum(3, 4);
        System.out.println(result);
    }

    private static int multipleTwoNum(int a, int b) {
        if(b==0) return 0;
        if(b<0) return -multipleTwoNum(a, -b);
        return a + multipleTwoNum(a,b-1);
    }
}
