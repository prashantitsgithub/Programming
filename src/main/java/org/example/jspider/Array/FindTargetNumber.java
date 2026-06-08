package org.example.jspider.Array;

public class FindTargetNumber {
    public static void main(String[] args) {
        int []arr={1,2,5,9,6};
        int target=5;

        System.out.println(findingTarget(arr,target));
    }

    private static String findingTarget(int[] arr, int target) {
        for(int i=0;i<arr.length;i++){
            if(arr[i] ==target){
                return ""+i;
            }
        }
    return "not found";
    }
}
