package org.example.TCS.DP_A_Greedy_A_Knapsack;


import java.util.Arrays;

/*
🔴 Problem — Minimum Coins to Make an Amount (Greedy)
Problem Statement (TCS-style)

A vending machine must return change using the minimum number of coins.
You are given coin denominations and a target amount.

Your task is to determine the minimum number of coins required to make the amount.

Input Format
N
N coin denominations
Amount
Output Format

Print the minimum number of coins required.

Constraints
1 ≤ N ≤ 100
1 ≤ coin value ≤ 1000
1 ≤ amount ≤ 10^6
Sample Input
4
1 2 5 10
18
Sample Output
4
 */

// some times it fails so need to use dp in this--------------------
public class Greedy2 {

    public static void main(String[] args) {
        int[] arr = {1 ,2 ,5 ,10};
        int total=18;
        Arrays.sort(arr);
        int countCoins=0;
        for(int i= arr.length-1;i>=0;i--){
            while(total>=arr[i]){
                countCoins++;
                total = total-arr[i];
            }
        }
        System.out.println(countCoins);

        int[] arr1 = {1 ,3 ,4};
        int amount = 6;

    }





    /* with help of dp */
    public static void coinsWithDP(int []coins,int amount){

        int[] dp = new int[amount+1];

        Arrays.fill(dp, Integer.MAX_VALUE);

        dp[0] = 0;

        for(int i=1;i<=amount;i++){

            for(int coin : coins){

                if(i >= coin && dp[i-coin] != Integer.MAX_VALUE){

                    dp[i] = Math.min(dp[i], dp[i-coin] + 1);
                }
            }
        }

        System.out.println(dp[amount]);
    }
    }

