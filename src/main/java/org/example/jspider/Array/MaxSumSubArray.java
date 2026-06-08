package org.example.jspider.Array;

public class MaxSumSubArray {
    public static void main(String[] args) {
        int arr[]={2,-4,3,-2,1};
        int max=arr[0];
        int current=arr[0];

        for(int i=1;i<arr.length;i++){
          current=  Math.max(arr[i],arr[i]+current);
           max= Math.max(current,max);
        }
        System.out.println(max);
    }
}
