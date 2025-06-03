package Heap;

import java.util.ArrayList;
import java.util.List;

public class MaxHeapImpl {

    public static void main(String[] args) {
        int[] values = { 13, 16, 31, 41, 51, 100 };
        MaxHeap maxHeap = new MaxHeap();
        for (int i = 0; i < values.length; i++) {
            maxHeap.insert(values[i]);
        }
        maxHeap.print();
        System.out.println("After exraction");
        maxHeap.extract();
        maxHeap.print();
    }

}

class MaxHeap{

    List<Integer> arr = new ArrayList<>();

    void insert(int val){
        arr.add(val);
        int current = arr.size()-1;

        while(current > 0){
            int parent = (current-1)/ 2;
            if(arr.get(parent) < arr.get(current)){
                int temp = arr.get(current);
                arr.set(current, arr.get(parent));
                arr.set(parent, temp);
                current = parent;
            }else break;
        }
    }

    int extract(){
        int min = arr.get(0);
        arr.set(0, arr.get(arr.size()-1));
        arr.remove(arr.size()-1);
        int current = 0;
        while(true){
            int left = 2*current +1;
            int right = 2*current +2;
            int largest = current;

            if(left<arr.size()-1 && arr.get(left) > arr.get(largest))
                largest = left;
            if(right<arr.size()-1 && arr.get(right) > arr.get(largest))
                largest = right;
            if(largest != current){
                int temp = arr.get(current);
                arr.set(current, arr.get(largest));
                arr.set(largest, temp);
                current = largest;
            }else break;
        }

        return min;
    }

    void print(){
        for(Integer list: arr){
            System.out.println(list);
        }

    }

}

