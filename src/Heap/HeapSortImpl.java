package Heap;

import java.util.ArrayList;
import java.util.List;

public class HeapSortImpl {

    public static void main(String[] args) {
        int[] values = { 6,5,3,2,8,10,9 };
        int n = values.length;
        int non_leaf_index = n/2 - 1;

        for(int i=non_leaf_index;i>=0;i--){
            heapify(values, i, n);
        }
        for(int i=0;i<n;i++){
            System.out.println(values[i]);
        }
        for(int i=n-1;i>0;i--){

            swap(values, 0, i);
            heapify(values, 0 , i);
        }
//        for(int i=0;i<n;i++){
//            System.out.println(values[i]);
//        }


    }

    private static void heapify(int[] values, int i, int n) {
        int left = 2*i + 1;
        int right = 2*i + 2;
        int largest = i;

        if(left<n && values[left] > values[largest]) largest = left;
        if(right<n && values[right] > values[largest]) largest = right;
        if(i != largest){
            swap(values, i, largest);
            heapify(values, largest, n);
        }
    }

    private static void swap(int[] values, int i, int largest) {
        int temp = values[largest];
        values[largest] = values[i];
        values[i] = temp;
    }

}

