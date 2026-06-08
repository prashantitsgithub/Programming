package org.example;

import java.util.Arrays;

public class Jspider_exam {
    public static void main(String[] args) {
        int []arr = {10,20,15,8};
        System.out.println(Arrays.toString(replace_no(arr)));
    }

    public static int[] replace_no(int []arr){
        int n = arr.length;
        int[] newArr = new int[n];

        for(int i=0; i<n; i++){
            // find next prime
            int number = arr[i] + 1;
            while(!is_prime(number)) {
                number++;
            }
            int next_prime = number;

            // find previous prime safely
            int number2 = arr[i] - 1;
            while(number2 >=2 && !is_prime(number2)) {
                number2--;
            }
            int pre_prime = number2 >=2 ?number2:next_prime;

            // store difference
            newArr[i] = next_prime - pre_prime;
        }
        return newArr;
    }

    public static boolean is_prime(int number){
        if(number < 2) return false;
        int limit = (int)Math.sqrt(number);
        for(int i=2; i<=limit; i++){
            if(number % i == 0){
                return false;
            }
        }
        return true;
    }
}