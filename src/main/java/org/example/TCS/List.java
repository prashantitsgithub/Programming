package org.example.TCS;

import java.util.ArrayList;
import java.util.Arrays;

public class List {

    public static void main(String[] args) {

        ArrayList<int[]> list =new ArrayList<>();
        list.add(new int[]{1,3});
        list.add(new int[]{1,3});
        list.add(new int[]{1,3});
        list.add(new int[]{1,3});
        System.out.println(list.size());
        for(int i=0;i<list.size();i++){
            System.out.print(Arrays.toString(list.get(i)));
        }

        System.out.println();


        int[][] arr = list.toArray(new int[0][]);
        System.out.println(arr[0][0]);
        System.out.println(Arrays.deepToString(arr));




    }
}
