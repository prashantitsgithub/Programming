package org.example.jspider.Array;

public class MissingNumber {
    public static void main(String[] args) {
approach2();
    }


    /* Missing Number with different approach */

   static void approach1(){
       int arr[]={2,1,0,4};

       int sum=0;

       for(int num:arr){
           sum+=num;
       }
       int number = arr.length * (arr.length+1)/2;
       System.out.println(number-sum);
   }


   static void approach2() {
       int arr[] = {2, 5, 7, 1};

       int small = arr[0];
       int big = arr[0];

       for (int num : arr) {
           if (num > big)
               big = num;

           if (num < small)
               small = num;
       }

       for (int i = small; i <= big; i++) {
           if (!isMissing(i, arr))
               System.out.println(i);
       }
   }

       static boolean isMissing(int n, int[] arr){
           for(int num:arr){
               if(n == num)
                   return true;
           }
       return false;
       }

}
