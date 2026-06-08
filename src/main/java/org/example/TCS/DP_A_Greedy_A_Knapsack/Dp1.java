package org.example.TCS.DP_A_Greedy_A_Knapsack;

/*
Simplest DP Problem (Very Important)
Climbing Stairs

You can climb:

1 step
2 steps

How many ways to reach step n?

Example
n = 4

Ways:

1+1+1+1
1+1+2
1+2+1
2+1+1
2+2

Answer = 5

Pattern
ways(n) = ways(n-1) + ways(n-2)
 */
public class Dp1 {

    public static void main(String[] args) {
        int n=4;
        int[] dp = new int[n+1];

        dp[1] = 1;
        dp[2] = 2;

        for(int i=3;i<=n;i++){
            dp[i] = dp[i-1] + dp[i-2];
        }

        System.out.println(dp[n]);
    }
}
