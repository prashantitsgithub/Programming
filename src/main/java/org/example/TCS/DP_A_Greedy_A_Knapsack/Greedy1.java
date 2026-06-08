package org.example.TCS.DP_A_Greedy_A_Knapsack;

import java.util.Arrays;

/*
Example Greedy Problem (Important)
Activity Selection
Problem

You are given start times and end times of meetings.

You must schedule maximum number of meetings in one room.

Input
start =  [1 3 0 5 8 5]
finish = [2 4 6 7 9 9]
Output
4 meetings
Greedy Idea

Always choose the meeting that finishes earliest.

Steps:

1. Sort meetings by finish time
2. Pick first meeting
3. Pick next meeting whose start ≥ previous finish
 */
public class Greedy1 {

    public static void main(String[] args) {
        int[] start = {1 ,3, 0, 5, 8, 5};
        int[] end = {2 ,4, 6, 7, 9, 9};
        System.out.println(meeting(start,end));

    }

    public static int meeting(int[] start,int[] end){
        int[][] arr=new int[start.length][2];

        for(int i=0;i< start.length;i++){
            arr[i][0] = start[i];
            arr[i][1] = end[i];
        }




        //sort by end
        Arrays.sort(arr,(a,b)->a[1]-b[1]);

        int count = 1;
        int lastMeeting =arr[0][1];

        for(int i=1;i< start.length;i++){
            if(arr[i][0]<lastMeeting){
                count++;
                lastMeeting = arr[i][1];
            }
        }
        return count;
    }

}
