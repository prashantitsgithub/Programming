package org.example.TCS;

import java.util.HashMap;
public class pro1 {

        public static void main(String[] args) {
            int []arr = {1,2,1,1,1,3};
            int k=3;
            System.out.println(sumK(arr,k));
        }

        static int sumK(int[] arr, int k){
            HashMap<Integer,Integer> map =new HashMap<>();
            map.put(0,1);
            int max =1;
            int pref =0;

            for(int num:arr){
                pref +=num;

                if(map.containsKey(pref-k)){
                    max = Math.max(max, map.get(num-pref));
                }else{
                    map.put(pref,map.getOrDefault(pref,0)+1);
                }
            }
            return max;
        }
    }

