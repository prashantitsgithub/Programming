package org.example.jspider.Array;

import java.util.Arrays;

public class RotateArray {
    public static void main(String[] args) {
        int arr[]={1,2,3,4,5};
        int rotate=3;

        for(int i=1;i<=rotate;i++){
            int tar = arr[0];

            for(int j=0;j<arr.length-1;j++){
                arr[j]=arr[j+1];
            }
            arr[arr.length-1]=tar;
        }

        System.out.println(Arrays.toString(arr));
    }
}
