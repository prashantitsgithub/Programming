package org.example.TCS;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Scanner;
public class Prime {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter:");
        int n1 = sc.nextInt();
        int[] arr = new int[n1];
        for (int i = 0; i < n1; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("Enter k:");
        int k = sc.nextInt();

//        kSum(arr,k);
//        System.out.println(kSum1(arr,5));

        System.out.println(SumDivideByK(arr, k));

    }

    // with nested
    public static int kSum(int[] arr, int k) {
        int n = arr.length;

        int count = 0;
        int[] pref = new int[n];
        pref[0] = arr[0];
        for (int i = 1; i < n; i++) {
            pref[i] = arr[i] + pref[i - 1];
        }

        for (int i = 0; i < n - 1; i++) {
            int j = i + 1;
            while (j < n) {
                if (pref[j] - pref[i] == k) {
                    count++;
                }
                j++;
            }
        }
        return count;
    }


    /*
    🧠 Problem  --> hash map

Given an array of N integers and an integer K,
find the number of subarrays whose sum equals K.

Input Format
N
N space-separated integers
K
Sample Input
5
1 2 3 -2 5
5
Sample Output
2
     */

    public static int kSum1(int[] arr, int k) {

        HashMap<Integer, Integer> map = new HashMap<>();

        map.put(0, 1);
        int prefixSum = 0;
        int count = 0;

        for (int num : arr) {
            prefixSum += num;
            if (map.containsKey(prefixSum - k)) {
                count += map.get(prefixSum - k);
            } else {
                map.put(prefixSum, map.getOrDefault(prefixSum, 0) + 1);
            }
        }
        return count;
    }


    public static int SumDivideByK(int[] arr, int k) {

        HashMap<Integer, Integer> map = new HashMap<>();

        map.put(0, 1);
        int prefixSum = 0;
        int count = 0;

        for (int num : arr) {
            prefixSum += num;
            if (map.containsKey((prefixSum - k) % k == 0)) {
                count += map.get(prefixSum - k);
            } else {
                map.put(prefixSum, map.getOrDefault(prefixSum, 0) + 1);
            }
        }
        return count;
    }





/*
🚀 Next Problem (Slight Upgrade)
Majority Element (> n/2 times)

Return the majority element.
If none, return -1.

⚠ Do NOT use HashMap
⚠ Use O(1) space
⚠ Use Boyer-Moore Voting Algorithm

This is Prime filter level.
 */


    public static int majorityElement(int[] arr) {
        int candidate = 0;
        int count = 0;

        // Step 1: Find potential candidate
        for (int num : arr) {
            if (count == 0) {
                candidate = num;
            }

            if (num == candidate) {
                count++;
            } else {
                count--;
            }
        }

        // Step 2: Verify candidate
        count = 0;
        for (int num : arr) {
            if (num == candidate) {
                count++;
            }
        }

        if (count > arr.length / 2) {
            return candidate;
        }

        return -1;
    }








        /*
        Given array of 0s and 1s, find the longest subarray with equal 0s and 1s.
         */


    public static int longestEqual01(int[] arr) {
        // Step 1: Convert 0s to -1s
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == 0) arr[i] = -1;
        }

        // Step 2: Use HashMap to store prefix sums
        HashMap<Integer, Integer> map = new HashMap<>();
        int pref = 0;
        int max = 0;

        for (int i = 0; i < arr.length; i++) {
            pref += arr[i];

            if (pref == 0) {
                max = i + 1; // subarray from start
            }

            if (map.containsKey(pref)) {
                max = Math.max(max, i - map.get(pref));
            } else {
                map.put(pref, i); // store first occurrence
            }
        }
        return max;
    }











    /*
    java program to find the longest subarray with sum equal to k
     */


    public static int longestSum(int[] arr, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int pref = 0;
        int max = 0;

        for (int i = 0; i < arr.length; i++) {
            pref += arr[i];

            if (pref == k) {
                max = i + 1; // subarray from start
            }

            if (map.containsKey(pref - k)) {
                max = Math.max(max, i - map.get(pref - k));
            }

            // store first occurrence of prefix sum
            if (!map.containsKey(pref)) {
                map.put(pref, i);
            }
        }
        return max;
    }


// longest length when sum is 0(no.of 1 = no. of 0) arr = 1 0 1 0 1


    public static int maxSub(int[] arr) {
        HashMap<Integer, Integer> map = new HashMap<>();


        int max = 0;
        int pref = 0;
        map.put(0, -1);
        for (int i = 0; i < arr.length; i++) {


            if (arr[i] == 0) {
                pref -= 1;
            } else {
                pref += 1;
            }

            if (map.containsKey(pref)) {
                max = Math.max(max, i - map.get(pref));
            } else {
                map.put(pref, i);
            }
        }
        return max;


    }


//count sum divided by k


    public static int maxSub(int[] arr, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();

        map.put(0, 1);

        int count = 0;
        int pref = 0;
        for (int i = 0; i < arr.length; i++) {
            pref += arr[i];

            int p = (pref % k + k) % k;

            if (map.containsKey(p)) {
                count += map.get(p);
            }
            map.put(p, map.getOrDefault(p, 0) + 1);
        }

        return count;


    }








        /*
        Rotate array right by k.

Example:

[1,2,3,4,5,6,7], k=3
Output: [5,6,7,1,2,3,4]
         */


    //for clock wise rotation -------------

    //✅ Final Clean Rotation Code (Right Rotation--------)

    public static void rotate(int[] arr, int k) {
        int n = arr.length;

        k = k % n;   // Important edge case

        reverse(arr, 0, n - 1);
        reverse(arr, 0, k - 1);
        reverse(arr, k, n - 1);


        /*
        ⚡ Quick Check

If rotation is LEFT rotation by k?

You would do:

reverse(arr, 0, k - 1);
reverse(arr, k, n - 1);
reverse(arr, 0, n - 1);
         */
    }

    public static void reverse(int[] arr, int start, int end) {
        while (start < end) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }

    }





/*
✅ Count Subarrays Divisible by K (Prime-level prefix pattern)

This is one of the most important HashMap + Prefix remainder problems for TCS Digital/Prime.

🧠 Core Idea (Very Important)

If:

prefix[i] % k == prefix[j] % k

Then:

subarray(i+1 → j) is divisible by k

So we:

Maintain running prefix sum
Track remainder = prefix % k
Store remainder frequency in HashMap
If remainder repeats → valid subarray exists
 */


    

        static int countSubarrays(int[] arr, int k){

            HashMap<Integer,Integer> map = new HashMap<>();

            map.put(0,1);

            int prefix = 0;
            int count = 0;

            for(int num : arr){

                prefix += num;

                int rem = prefix % k;

                if(rem < 0)
                    rem += k;

                if(map.containsKey(rem)){
                    count += map.get(rem);
                }

                map.put(rem, map.getOrDefault(rem,0)+1);
            }

            return count;
        }





/*
🧪 PROBLEM 1 — Merge Intervals (Very High Probability)
📖 Problem Statement

Given N intervals, merge all overlapping intervals and print the merged result.

📥 Input
N
start1 end1
start2 end2
...
📤 Output

Merged intervals

Example

Input

4
1 3
2 6
8 10
15 18

Output

1 6
8 10
15 18
 */


         static void mergeInterval(int [][]arr){
            /*
            for(int i = 0; i < n; i++){;
                arr[i][0] = sc.nextInt();
                arr[i][1] = sc.nextInt();
            }
*/
            Arrays.sort(arr, (a, b) -> a[0] - b[0]);

            int n=7;
            int start = arr[0][0];
            int end = arr[0][1];

            for(int i = 1; i < n; i++){

                if(arr[i][0] <= end){
                    end = Math.max(end, arr[i][1]);
                }
                else{
                    System.out.println(start + " " + end);
                    start = arr[i][0];
                    end = arr[i][1];
                }
            }

            System.out.println(start + " " + end);
        }



/*
// Online Java Compiler
// Use this editor to write, compile and run your Java code online
import java.util.Arrays;
class Main {
    public static void main(String[] args) {
        System.out.println("Try programiz.pro");

        int[] start = {1, 2, 8, 10, 15};
        int[] end   = {3, 6, 9, 12, 18};

        int n=start.length;
        int [][]mat = new int[n][2];
        for(int i=0;i<n;i++){
            mat[i][0]=start[i];
            mat[i][1] = end[i];
        }

        Arrays.sort(mat,(a,b) -> a[0]-b[0]);

        int s = mat[0][0];
        int e = mat[0][1];

        for(int i=1;i<n;i++){
            if(mat[i][0] <= e){
                e = Math.max(e,mat[i][1]);

            }else{
                System.out.println(s +" "+e);
                s= mat[i][0];
                e = mat[i][1];
            }
        }
        System.out.println(s +" "+e);

    }

}
 */
    }
    


