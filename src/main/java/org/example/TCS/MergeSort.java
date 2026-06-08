package org.example.TCS;

import java.util.Arrays;

public class MergeSort {
    public static void main(String[] args) {
        int arr[] = {2, 5, 4, 1, 0, 3, 2};
        mergeSort(arr);
        System.out.println(Arrays.toString(arr));
    }

    // Entry point for merge sort
    static void mergeSort(int[] arr) {
        int n = arr.length;
        divide(arr, 0, n - 1);
    }

    // Recursive divide function
    static void divide(int[] arr, int start, int end) {
        if (start >= end) {   // base case: single element
            return;
        }

        int mid = (start + end) / 2;

        // Divide left half
        divide(arr, start, mid);

        // Divide right half
        divide(arr, mid + 1, end);

        // Merge sorted halves
        merge(arr, start, mid, end);
    }

    // Merge two sorted halves
    static void merge(int[] arr, int start, int mid, int end) {
        int[] temp = new int[end - start + 1];
        int i = start;     // pointer for left half
        int j = mid + 1;   // pointer for right half
        int k = 0;         // pointer for temp array

        // Compare and merge
        while (i <= mid && j <= end) {
            if (arr[i] <= arr[j]) {
                temp[k++] = arr[i++];
            } else {
                temp[k++] = arr[j++];
            }
        }

        // Copy remaining elements from left half
        while (i <= mid) {
            temp[k++] = arr[i++];
        }

        // Copy remaining elements from right half
        while (j <= end) {
            temp[k++] = arr[j++];
        }

        // Copy back to original array
        for (int x = 0; x < temp.length; x++) {
            arr[start + x] = temp[x];
        }
    }
}
