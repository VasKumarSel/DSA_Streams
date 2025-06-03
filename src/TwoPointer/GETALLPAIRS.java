package TwoPointer;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class GETALLPAIRS {
    public static void main(String[] args) {

        List<Integer> pairs = allPairs(9, new int[]{1, 2, 4, 5, 7}, new int[]{5, 6, 3, 4, 8});
        for(Integer pair: pairs){
            System.out.println(pair);
        }
    }

    public static List<Integer> allPairs(int target, int arr1[], int arr2[]) {
        List<Integer> pairs = new ArrayList<>();
        Arrays.sort(arr1);
        for(int i = 0;i<arr2.length;i++){
            int result = target - arr2[i];
            int resultIndex = binarySearch(arr1, result, pairs);
            if(resultIndex != -1)
                System.out.println(result+ " "+arr2[i]);
        }
        return pairs;
    }

    private static int binarySearch(int[] arr1, int result, List<Integer> pairs) {
        int l = 0, r = arr1.length-1;
        while(l<r){
            int mid = l+((r-l)/2);
            if(arr1[mid] == result){
                return mid;
            }else if(arr1[mid] < result){
                l = mid+1;
            }else r = mid;
        }
        return -1;
    }

}
