package org.example.jspider.Array;

import java.lang.reflect.Array;
import java.util.Arrays;

public class ReplaceWithSum {
    public static void main(String[] args) {
        int arr[]={24,12,53,5};

        for(int i=0;i<arr.length;i++){
            arr[i]=sumOf(arr[i]);
        }

        System.out.println(Arrays.toString(arr));
    }

    static int sumOf(int n){
        int sum=0;

        while(n>0){
            sum+=n%10;
            n/=10;
        }
    return sum;
    }
}
