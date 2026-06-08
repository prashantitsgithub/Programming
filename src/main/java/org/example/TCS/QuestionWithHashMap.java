package org.example.TCS;
import java.util.*;
public class QuestionWithHashMap {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
//        System.out.print("Enter of Element: ");
//        int n = sc.nextInt();
//        System.out.print("Enter the Elements with space: ");
//        int[] arr = new int[n];
//        for (int i = 0; i < n; i++) {
//            arr[i] = sc.nextInt();
//        }
//
//        int target = sc.nextInt();
//        frequencyPrint(arr);

//        printFirstUnique(arr);

//        System.out.println(Arrays.toString(twoSum(arr, target)));


//        System.out.print("Enter first String: ");
//        String s1=sc.nextLine().toLowerCase();
//        System.out.println("Enter second String: ");
//        String s2 = sc.nextLine().toLowerCase();
//        checkAnagram(s1,s2);

        int []arr={2 ,4, 2, 4, 3, 2};
        frequencyPrint(arr);
        System.out.println(longestSubring("abbsctgg"));
    }

    /* 1-->Problem

Given an array of N integers, print frequency of each element in ascending order of element.

Input
6
2 3 2 4 3 2
Output
2 3
3 2
4 1  */

    public static void frequencyPrint(int[] arr) {
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int num : arr) {
            if (map.containsKey(num)) {
                map.put(num, map.getOrDefault(num, 0) + 1);
            } else {
                map.put(num, 1);
            }
        }

        for (int num : map.keySet()) {
            System.out.println(num + " " + map.get(num));
        }
        System.out.println(map.keySet());
    }




    /*Print first element that appears only once.

Input
5
4 5 1 2 1
Output
4

If none:

-1   */


    public static void printFirstUnique(int[] arr) {
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int num : arr) {
            if (map.containsKey(num)) {
                map.put(num, map.getOrDefault(num, 0) + 1);
            } else {
                map.put(num, 1);
            }
        }

        for (int num : arr) {
            if (map.get(num) == 1) {
                System.out.println(num);
                break;

            }
        }
    }



    /*
    ✅ 3️⃣ Two Sum (Very Common in Digital)
Problem

Given array and target, print indices of two numbers whose sum equals target.

Input
5
2 7 11 15 3
9
Output
0 1
     */

    public static int[] twoSum(int[] arr, int target) {
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < arr.length; i++) {
            int findNum = target - arr[i];
            if (map.containsKey(findNum)) {
                return new int[]{map.get(findNum), i};
            }
            map.put(arr[i], i);
        }
        return new int[]{-1, -1};
    }


    /*
    ✅ 4️⃣ Check Anagram
Problem

Check if two strings are anagrams.

Input
listen
silent
Output
Anagram
     */


    public static void checkAnagram(String s1, String s2) {
        if (s1.length() != s2.length()) {
            System.out.println("Not Anagram");
            return;
        }

        HashMap<Character, Integer> map = new HashMap<>();

        // Count frequency of characters in s1
        for (char ch : s1.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        // Decrease frequency based on s2
        for (char ch : s2.toCharArray()) {
            if (!map.containsKey(ch)) {
                System.out.println("Not Anagram");
                return;
            }
            map.put(ch, map.get(ch) - 1);
        }

        // Check if all counts are zero
        for (int count : map.values()) {
            if (count != 0) {
                System.out.println("Not Anagram");
                return;
            }
        }

        System.out.println("Anagram");
    }



    /*
    ✅ 7️⃣ Longest Consecutive Sequence (Prime Pattern)
Input
6
100 4 200 1 3 2
Output
4

(Sequence: 1,2,3,4)
     */



        public static int longestConsecutive(int[] nums) {
            HashSet<Integer> set = new HashSet<>();
            for (int num : nums) {
                set.add(num);
            }

            int longest = 0;

            for (int num : set) {
                // Only start counting if it's the beginning of a sequence
                if (!set.contains(num - 1)) {
                    int currentNum = num;
                    int length = 1;

                    while (set.contains(currentNum + 1)) {
                        currentNum++;
                        length++;
                    }

                    longest = Math.max(longest, length);
                }
            }

            return longest;
        }

        public static int longestSubring(String s){
            HashSet<Character> set = new HashSet<>();

            int left=0;
            int maxCount=0;
            for(int right=0;right<s.length();right++){

                while(set.contains(s.charAt(right))){
                    set.remove(s.charAt(left));
                    left++;
                }
                set.add(s.charAt(right));
                maxCount = Math.max(maxCount,right-left+1);

            }
            return maxCount;
        }
    }

