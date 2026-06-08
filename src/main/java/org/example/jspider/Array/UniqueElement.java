package org.example.jspider.Array;

public class UniqueElement {
        public static void main(String[] args) {
            int arr[]={10,20,15,10,15};
            duplicateElement(arr);
        }

        private static void duplicateElement(int[] arr) {
            boolean vis[]=new boolean[arr.length];

            for(int i=0;i<arr.length;i++){
                if(vis[i]==false){
                    int count=0;
                    int num=arr[i];
                    for(int j=0;j<arr.length;j++){
                        if(arr[j] == num){
                            count++;
                            vis[j] =true;
                        }
                    }
                    if(count ==1)
                        System.out.println(arr[i]);
                }
            }
        }


}
