package org.example.TCS;

import java.util.Scanner;

public class Matrix1 {

    // 1. which row has highest sum
    public static void highSum(int[][] matrix){
        int maxSum=0;
        int col = 0;
        for(int i=0;i<matrix.length;i++){
            int count =0;
            for(int j=0;j< matrix.length;j++){
                count+=matrix[i][j];
            }
            if(count>maxSum){
                maxSum=count;
                col=i;
            }
        }

        System.out.println(col+1);
    }









    //2. FIND THE MINIMUM ELEMENT OUT OF ALL THE MAXIMUM ELEMENT OF EACH ROW

    public static void minFromMax(int[][] matrix){


        int min = Integer.MAX_VALUE;

        for(int i=0;i< matrix.length;i++){
            int max = Integer.MIN_VALUE;
            for(int j=0;j< matrix.length;j++){
                if(matrix[i][j] > max){
                    max = matrix[i][j];
                }
            }
            min = Math.min(min,max);
        }

        System.out.println(min);
    }






/*
    //3.
    -print the elemnt column wise
    -CAN BE SAY SWAPING
    -CAN BE SAY TRANSPOSE
 */

    public static void printCol(int[][] matrix){

        for(int i=0;i< matrix.length;i++){
            for(int j=0;j< matrix.length;j++){
                System.out.print(matrix[j][i] + " ");
            }
            System.out.println();
        }
    }




    

/*
PRINT THE ELEMENT FROM MATRIX IN SNACK PATTERN/ ZIGZAG PATTERN
 */

    public static void snakePatter(int[][] matrix){


        for(int i =0;i< matrix.length;i++){
            int j;
            if(i%2 == 0){
                for(j=0;j< matrix.length;j++){
                    System.out.print(matrix[i][j] + " ");
                }
            }else{
                for(j=matrix.length-1;j>=0;j--){
                    System.out.print(matrix[i][j] + " ");
                }
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("ee");
        int n =sc.nextInt();

        int[][] matrix = new int[n][n];

        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                matrix[i][j] = sc.nextInt();
            }
        }


        //1
        // highSum(matrix);

        //2
        // minFromMax(matrix);

        //3
        // printCol(matrix);

        //4
        snakePatter( matrix);

    }
}
