package org.example.jspider.Array;

import java.lang.reflect.Array;
import java.util.Arrays;

public class ZeroToFirst {
    public static void main(String[] args) {
        int arr[]={10,0,5,0,20,0,9};
        int x=arr.length-1;

        for(int i=arr.length-1;i>=0;i--){
            if(arr[i]!=0){
                arr[x--] = arr[i];
            }
        }

        for(int i=x;i>=0;i--){
            arr[i]=0;
        }

        System.out.println(Arrays.toString(arr));
    }
}
