package Heap;

import java.util.ArrayList;
import java.util.List;

public class MinHeapImpl {

    public static void main(String[] args) {
        int[] values = { 13, 16, 31, 41, 51, 100 };
        MinHeap minHeap = new MinHeap();
        for (int i = 0; i < values.length; i++) {
            minHeap.insert(values[i]);
        }
        minHeap.print();
        System.out.println("After exraction");
        minHeap.extract();
        minHeap.print();
    }

}

class MinHeap{

    List<Integer> arr = new ArrayList<>();

    void insert(int val){
        arr.add(val);
        int current = arr.size()-1;

        while(current > 0){
            int parent = (current-1)/ 2;
            if(arr.get(parent) > arr.get(current)){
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
            int smallest = current;

            if(left<arr.size()-1 && arr.get(left) < arr.get(smallest))
                smallest = left;
            if(right<arr.size()-1 && arr.get(right) < arr.get(smallest))
                smallest = right;
            if(smallest != current){
                int temp = arr.get(current);
                arr.set(current, arr.get(smallest));
                arr.set(smallest, temp);
                current = smallest;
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
