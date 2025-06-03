package sorting;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class BucketSort {

    public static void bucketSort(int[] array) {
        if (array == null || array.length == 0) {
            return;
        }

        // Find the minimum and maximum values in the array
        int min = array[0];
        int max = array[0];
        for (int value : array) {
            if (value < min) {
                min = value;
            }
            if (value > max) {
                max = value;
            }
        }

        // Determine the number of buckets
        int numberOfBuckets = array.length;
        List<List<Integer>> buckets = new ArrayList<>(numberOfBuckets);

        // Initialize buckets
        for (int i = 0; i < numberOfBuckets; i++) {
            buckets.add(new ArrayList<>());
        }

        // Distribute the elements into buckets
        for (int value : array) {
            int bucketIndex = (int) Math.floor((value - min) / (double) (max - min) * (numberOfBuckets - 1));
            buckets.get(bucketIndex).add(value);
        }

        // Sort each bucket and concatenate the results
        int index = 0;
        for (List<Integer> bucket : buckets) {
            Collections.sort(bucket); // Using Collections.sort for simplicity
            for (int value : bucket) {
                array[index++] = value;
            }
        }
    }

    public static void main(String[] args) {
        int[] array = {78, 17, 39, 26, 72, 94, 21, 12, 23, 68};
        System.out.println("Original array: " + java.util.Arrays.toString(array));
        bucketSort(array);
        System.out.println("Sorted array: " + java.util.Arrays.toString(array));
    }
}