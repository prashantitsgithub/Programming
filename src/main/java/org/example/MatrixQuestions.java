//package org.example;
//
//import java.util.Scanner;
//
//public class MatrixQuestions {
//
//
//
//
///*
//🧠 Main Diagonal Rule
// */
//public static void matrixDigonals(int[][] matrix) {
//
//    for (int i = 0; i < matrix.length; i++) {
//        for (int j = 0; j < matrix[0].length; j++) {
//
//            if (i == j) {
//                System.out.print(matrix[i][j] + " ");
//            }
//        }
//    }
///* OR WITH SINGLE LOOP
//public static void matrixDigonals(int[][] matrix){
//
//    for(int i = 0; i < matrix.length; i++){
//        System.out.print(matrix[i][i] + " ");
//    }
//}
//
//
//FOR OPPOSITE DIAGONALS
//
//public static void secondaryDiagonal(int[][] matrix){
//
//    int n = matrix.length;
//
//    for(int i = 0; i < n; i++){
//        System.out.print(matrix[i][n - 1 - i] + " ");
//    }
//}
// */
//
//
///*
//🔥 Now We Move to a VERY Important Pattern
//
//This is required for matrix rotation.
//
//Transpose Matrix
//
//Example:
//
//Original
//
//1 2 3
//4 5 6
//7 8 9
//
//Transpose
//
//1 4 7
//2 5 8
//3 6 9
// */
//
//
//    public static void matrixDigonals ( int[][] matrix){
//
//        for (int i = 0; i < matrix.length; i++) {
//            for (int j = i + 1; j < matrix.length; j++) {
//                int temp = matrix[i][j];
//                matrix[i][j] = matrix[j][i];
//                matrix[j][i] = temp;
//            }
//        }
//
//
//        for (int i = 0; i < matrix.length; i++) {
//            for (int j = 0; j < matrix.length; j++) {
//                System.out.print(matrix[i][j] + " ");
//            }
//            System.out.println();
//        }
//    }
//
//
//
//
//
//
//
///*
//
//🔥 Now Important Interview Question
//
//Using transpose we solve:
//
//Rotate Matrix 90° Clockwise
//
//Example:
//
//1 2 3
//4 5 6
//7 8 9
//
//Output:
//
//7 4 1
//8 5 2
//9 6 3
// */
//
//    /*✅ Row Reverse Code
//    🚀 Full Rotation Algorithm
//    1. Transpose matrix
//    2. Reverse each row
//     */
//    int n = matrix.length;
//    for (int i = 0; i < n; i++) {
//
//        int left = 0;
//        int right = n - 1;
//
//        while (left < right) {
//            int temp = matrix[i][left];
//            matrix[i][left] = matrix[i][right];
//            matrix[i][right] = temp;
//
//            left++;
//            right--;
//        }
//    }
//
//}
//
//
///*
//✅ Spiral Matrix Traversal (Java)
//
//
//import java.util.*;
//
//    class Main {
//        public static void main(String[] args) {
//
//            int[][] matrix = {
//                    {1,2,3},
//                    {4,5,6},
//                    {7,8,9}
//            };
//
//            spiral(matrix);
//        }
//
//        public static void spiral(int[][] matrix){
//
//            int top = 0;
//            int bottom = matrix.length - 1;
//            int left = 0;
//            int right = matrix[0].length - 1;
//
//            while(top <= bottom && left <= right){
//
//                // Left → Right
//                for(int i = left; i <= right; i++){
//                    System.out.print(matrix[top][i] + " ");
//                }
//                top++;
//
//                // Top → Bottom
//                for(int i = top; i <= bottom; i++){
//                    System.out.print(matrix[i][right] + " ");
//                }
//                right--;
//
//                // Right → Left
//                if(top <= bottom){
//                    for(int i = right; i >= left; i--){
//                        System.out.print(matrix[bottom][i] + " ");
//                    }
//                    bottom--;
//                }
//
//                // Bottom → Top
//                if(left <= right){
//                    for(int i = bottom; i >= top; i--){
//                        System.out.print(matrix[i][left] + " ");
//                    }
//                    left++;
//                }
//            }
//        }
//
// */
//
//
//    // which row has highest sum
//
//    public static void highSum(int[][] matrix){
//        int maxSum=0;
//        int col = 0;
//        for(int i=0;i<matrix.length;i++){
//            int count =0;
//            for(int j=0;j< matrix.length;j++){
//                count+=matrix[i][j];
//            }
//            if(count>maxSum){
//                maxSum=count;
//                col=i;
//            }
//        }
//
//        System.out.println(col);
//    }
//    }
//
