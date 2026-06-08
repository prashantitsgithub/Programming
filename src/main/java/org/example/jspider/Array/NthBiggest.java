package org.example.jspider.Array;

public class NthBiggest {
    public static void main(String[] args) {
        int arr[]={30,20,10,40,50};
        int target=2;


        for(int i=0;i<arr.length;i++){
            int count=0;
            for(int j=0;j<arr.length;j++){
                if(arr[i]>arr[j])
                    count++;
            }
            if(count==arr.length-target)
                System.out.println(arr[i]);
        }
    }
}
