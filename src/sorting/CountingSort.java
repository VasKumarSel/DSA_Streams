package sorting;

// Counting sort in Java programming

import java.util.Arrays;

public class CountingSort {
    void countSort(int array[], int size) {
        int[] output = new int[size + 1];//array = 1,2,2,3,4,2,1

        // Find the largest element of the array
        int max = array[0];
        for (int i = 1; i < size; i++) { // max = 4
            if (array[i] > max)
                max = array[i];
        }
        System.out.println("Max :"+ max);
        int[] count = new int[max + 1]; // array 0f 5 elements

        // Initialize count array with all zeros.
        for (int i = 0; i < max; ++i) { // 0,0,0,0,0
            count[i] = 0;
        }

        // Store the count of each element
        for (int i = 0; i < size; i++) {// 1->2,2->3,3->1,4->1 => 2,3,1,1
            count[array[i]]++;
        }

        for (int i = 0; i < count.length; i++) {// 1->2,2->3,3->1,4->1 => 2,3,1,1
            System.out.println("count array :"+ i+" "+count[i]);
        }

        // Store the cummulative count of each array
        for (int i = 1; i <= max; i++) {
            count[i] += count[i - 1]; // 2,5,6,7
        }

        for (int i = 0; i < count.length; i++) {// 1->2,2->3,3->1,4->1 => 2,3,1,1
            System.out.println("cumu count array :"+ i+" "+count[i]);
        }

        // Find the index of each element of the original array in count array, and
        // place the elements in output array
        for (int i = size - 1; i >= 0; i--) {
//            System.out.println("output array :"+ count[i] + " "+array[i]);
            output[count[array[i]] - 1] = array[i];
            count[array[i]]--;
        }

        // Copy the sorted elements into original array
        for (int i = 0; i < size; i++) {
            array[i] = output[i];
        }
    }

    // Driver code
    public static void main(String args[]) {
        int[] data = { 4, 2, 2, 8, 3, 3, 1 };
        int size = data.length;
        CountingSort cs = new CountingSort();
        cs.countSort(data, size);
        System.out.println("Sorted Array in Ascending Order: ");
        System.out.println(Arrays.toString(data));
    }
}
