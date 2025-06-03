package sorting;

import java.util.HashMap;
import java.util.Map;

public class InsertionSort {

    public static void main(String[] args) {
        StringBuilder aa = new StringBuilder("");
//        Integer.parseInt();
        aa.append("(");
        Map<Integer, Integer> numsMap = new HashMap<>();

//        aa.deleteCharAt(0);
        System.out.println(aa.length());
        int[] a = {4,6,8,5,1,7};
        int n = a.length;
        for(int i = 1;i<n;i++){
            int key = a[i];
            int j = i-1;
            while(j>=0 && a[j] > key){
                a[j+1] = a[j];
                j--;
            }
            a[j+1] = key;

        }

        for(int i = 0;i<n;i++){
            System.out.println(a[i]);
        }
    }
}
