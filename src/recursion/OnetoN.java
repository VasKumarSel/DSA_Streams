package recursion;

public class OnetoN{
    public static void main(String[] args) {
        int n = 20;
        int[] result = new int[n];
        helper(result, n);
        for(int res: result){
            System.out.println(res);
        }
    }

    private static void helper(int[] result, int n){
        if(n == 0){
            return;
        }

        int num = n-1;
        helper(result, num);
        result[num] = num+1;
    }
}