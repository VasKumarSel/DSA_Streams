package recursion;

public class TargetSum {
    public static void main(String[] args) {
        findTargetSumWays(new int[]{1,1,1,1,1}, 3);
    }
    static int findTargetSumWays(int[] nums, int target) {
        int n = nums.length;
        int result = 0;
        int sum = 0;
        // String
        helper(n, result, sum, target, nums, "+");
//        System.out.println(result);
        return result;
    }

    static void helper(int n, int result, int sum, int target, int[] nums, String sign){
        if(sum == target){
            result+=1;
        }

        for(int i=0;i<n;i++){
            if(sum<target){
                sum+=nums[i];
                System.out.println(sum);
//                helper(n, result, sum, target, nums, "+");
//                sum-=nums[i];
            }else {
                sum-=nums[i];
                System.out.println(sum);
//                helper(n, result, sum, target, nums, "_");
//                sum+=nums[i];
            }

        }

    }
}
