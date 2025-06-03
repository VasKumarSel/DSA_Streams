package recursion;

public class NtoOne{
    public static void main(String[] args) {
        int n = 7;
        int[] result = new int[n];
        helper(result, 0, n);
        for(int res: result){
            System.out.println(res);
        }
    }

    private static void helper(int[] result, int initial, int n){
        if(n == initial){
            return;
        }

        int num = initial+1;
        helper(result, num, n);
        result[n-num] = num;
    }
}