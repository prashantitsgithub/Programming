package org.example.TCS;
import java.util.Arrays;

public class MergeArray {

    public static void main(String[] args) {
            int []arr1={1,4,5,7};
            int []arr2={2,3,4,6,8};
            merge(arr1,arr2);

        }

    static void merge(int []arr1,int[] arr2){
            int []merge=new int[arr1.length+arr2.length];

            int a1=0;
            int a2=0;

            int m=0;

            while(a1<arr1.length && a2<arr2.length){
                if(arr1[a1] <= arr2[a2]){
                    merge[m]=arr1[a1];
                    m++;
                    a1++;
                }else{
                    merge[m] = arr2[a2];
                    m++;
                    a2++;
                }
            }

            while(a1<arr1.length){
                merge[m]=arr1[a1];
                a1++;
            }

            while(a2<arr2.length){
                merge[m]=arr2[a2];
                a2++;
            }

            System.out.println(Arrays.toString(merge));
        }
    }

