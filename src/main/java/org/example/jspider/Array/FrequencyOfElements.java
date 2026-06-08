package org.example.jspider.Array;

public class FrequencyOfElements {
    public static void main(String[] args) {
        int arr[]={10,20,15,10,15};
        frequency(arr);
    }

    static void frequency(int[] arr){
        boolean []vis=new boolean[arr.length];

        for(int i=0;i<arr.length;i++){
            if(vis[i] == false){
                int count=0;
                int num=arr[i];
                for(int j=0;j<arr.length;j++){
                    if(arr[j]==num){
                        count++;
                        vis[j] = true;
                    }
                }
                System.out.println(arr[i]+ " -> "+ count);

            }
        }
    }
}
