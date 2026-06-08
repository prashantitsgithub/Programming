package org.example.jspider.Array;

public class BoggestNo {
    public static void main(String[] args) {
        int arr[]={2,5,1,8,6};
        int big=arr[0];
        for(int num:arr){
            if(num>big)
                big=num;
        }
        System.out.println(big);
    }
}
