package org.example.jspider.Array;

public class MaxLenOfContiArray {
    public static void main(String[] args) {
        int arr[]={2,7,8,9,14,15};
         findMaxLenArray(arr);
    }

    private static void findMaxLenArray(int[] arr) {
        int start=0;
        int count=1;
        for(int i=1;i<arr.length;i++){
            if(arr[i] == arr[i-1]+1){
                count=Math.max(count,i-start+1);
            }else{
                start=i;
            }
        }

        System.out.println(count);
    }
}
