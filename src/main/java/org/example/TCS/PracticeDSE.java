package org.example.TCS;

import java.util.HashMap;
import java.util.HashSet;
 public class PracticeDSE {

    public static void main(String[] args) {
        int []arr = {1 ,3, 2, 3, 4, 1, 3};;
        highestFrequency(arr);
        longestStringLength("abcabcbb");

    }



    /*
    PROBLEM 1 — HashMap (Frequency + Logic)
Problem:

Given an array of N integers, find the element that appears maximum number of times.
If multiple elements have same maximum frequency, print the smallest one.

Input Format:
First line: N
Second line: N space-separated integers
Sample Input:
7
1 3 4 3 4 4 3
Sample Output:
3
     */

    public static void highestFrequency(int []arr){

        HashMap<Integer,Integer> map = new HashMap<>();

        for(int num:arr){
            if(map.containsKey(num)){
                map.put(num, map.getOrDefault(num, 0)+1);
            }else{
                map.put(num,0);
            }
        }

        int max=arr[0];
        for(int num:arr){
            if(map.get(num)>max){
                max=num;
            }
        }

        System.out.println(max);
    }




    /*
    Problem:

Given a string, find the length of the longest substring without repeating characters.

Input:
Single string
Sample Input:
abbb
Sample Output:
3
     */



public static void longestStringLength(String s){
    HashSet<Character> set = new HashSet<>();

    int max=0;
    int count = 0;
    for(int i=0;i<s.length();i++){
        int j=i;
        if(!set.contains(s.charAt(j))){
            set.add((s.charAt(j)));
            count++;
            j++;
        }else{
            set.remove(s.charAt(j));
            count=0;
        }
        max= Math.max(count,max);

    }
    System.out.println(max);
}

      //prashant
     //shantpra

     /*
     1. String Rotation Check
Problem Statement:
Given two strings, check if one string is a rotation of the other.
Input Format:
- First line: string A
- Second line: string B
Output Format:
- Print "YES" if B is a rotation of A, else "NO".
Constraints:
- 1 ≤ length(A), length(B) ≤ 1000

      */





}
