package org.example.jspider.Array;

import java.util.Arrays;

public class MoveZeroToEnd {
    public static void main(String[] args) {
        int arr[]={10,0,5,0,20,0,9};

        int x=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]!=0){
                arr[x++] = arr[i];
            }
        }

        for(int i=x;i<arr.length;i++){
            arr[i]=0;
        }

        System.out.println(Arrays.toString(arr   ));
    }


}
