package org.example;

import java.util.Arrays;
public class Copilot {
    public static void main(String[] args) {
//        int []arr = {50,2,0,5,0,2};
//        moveZeros(arr);


//
//        int []arr1 = {2, 2, 6, 8};
//        int k = 4;
//        countPairs(arr1,k);
        int n=3;
//        int[][] matrix = new int[3][3];
        int[][] matrix = {
                {0, 1, 1},
                {0, 0, 1},
                {1, 1, 1}
        };
        maxRow(matrix,n);

    }
    public static void moveZeros(int []arr){

        int[] arrNew = new int[arr.length];
        int index =0;
        for(int i=0;i<arr.length;i++){
            if(arr[i] != 0){
                arrNew[index++] = arr[i];
            }
        }
        System.out.println(Arrays.toString(arrNew));
    }


    //cont pairs
    public static void countPairs(int[] arr1, int k){

        int count=0;
        for(int i=0;i<arr1.length-1;i++){

            for(int j=i+1;j< arr1.length;j++){
                if(arr1[i]+arr1[j] == k){
                    count++;
                }
            }

        }
        System.out.println(count);
    }


    // - Row with Maximum 1s in a Matrix
    //Given a binary matrix (containing only 0s and 1s), find the row with the maximum number of 1s.

    public static void maxRow(int[][] matrix, int n){

        int row = -1;
        int max = 0;

        for(int i=0;i<n;i++){
            int curr = 0;
            for(int j=0;j<n;j++){
                if(matrix[i][j] == 1){
                    curr+=1;
                }
            }
            if(curr>max){
                max = curr;
                row = i;
            }

        }
        System.out.println(row+1);
    }
}
