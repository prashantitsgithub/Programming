package org.example.TCS.DP_A_Greedy_A_Knapsack;

import java.util.Arrays;
import java.util.Scanner;

public class MockOnThis {
    public static void main(String[] args) {

        Scanner sc= new Scanner(System.in);

        int d = sc.nextInt();
        int s = sc.nextInt();
        int []demand = new int[d];
        for(int i=0;i<d;i++){
            demand[i] = sc.nextInt();
        }
        int []supply = new int[s];
        for(int i=0;i<s;i++){
            supply[i] = sc.nextInt();
        }
        System.out.println(waterTanker(demand,supply));

    }

/*
🧩 Question 1 — Smart Water Distribution (Greedy + Sorting)

A city has N houses, each needing water supply.
Each house has a demand value and there are M water tanks, each with fixed capacity.

You can assign at most one tank to one house.
A tank can supply a house only if capacity >= demand.
 */

    public static int waterTanker(int[] demand, int[] supply) {

        Arrays.sort(demand);
        Arrays.sort(supply);

        int i = 0; // demand pointer
        int j = 0; // supply pointer
        int count = 0;

        while (i < demand.length && j < supply.length) {

            if (supply[j] >= demand[i]) {
                count++;
                i++;
                j++;
            } else {
                j++; // try bigger tank
            }
        }

        return count;
    }
}
