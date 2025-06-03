package TwoPointer;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class ThreeSum {

    public static void main(String[] args) {
        List<List<Integer>> res = threeSum(new int[]{-1,0,1,2,-1,-4});
    }
    public static List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        // HashMap<String, List<Integer>> map = new HashMap<>();//use set instead
        Arrays.sort(nums);
        int n = nums.length;
        for(int i = 0;i<n;i++){
            int l = i+1;
            int r = n-1;
            if(i>0 && nums[i] == nums[i-1]){
                continue;
            }
            while(l<r){
                List<Integer> zero_sum = new ArrayList<>();
                int sum = nums[i]+nums[l]+nums[r];
                if(sum == 0){
                    zero_sum.add(nums[i]);
                    zero_sum.add(nums[l]);
                    zero_sum.add(nums[r]);
                    result.add(new ArrayList<>(zero_sum));
                    while(l<n-1 && nums[l] == nums[l+1])
                        l++;
                    while(r>0 &&nums[r] == nums[r-1])
                        r--;
                }else if(sum > 0){
                    r--;
                }else {
                    l++;
                }
            }
        }

        // for(Map.Entry<String, List<Integer>> res: map.entrySet()){
        //     result.add(res.getValue());
        // }

        return result;

    }
}
