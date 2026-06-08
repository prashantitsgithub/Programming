package org.example.TCS;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;

public class AutoRabbit {
    public static void main(String[] args) {
        int []duplicate = {1,1,2,2,3,4,4};
        int k=removeDuplicate(duplicate);
        for(int i=0;i<k;i++){
            System.out.print(duplicate[i]+" ");
        }
        System.out.println();

        int []secondLargest={10, 20, 4, 45, 99};
        System.out.println(secondLargest(secondLargest));

        int []moveZero={0, 1, 0, 3, 12};
        moveZeroEnd(moveZero);


        int []majority ={3, 3, 4, 2, 3, 3, 5};
        System.out.println(majorityElement(majority));


        int []rotate ={1, 2, 3, 4, 5, 6, 7};
        System.out.println(Arrays.toString(rotateArray(rotate,3)));


        int []maxSum = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
        System.out.println(kadansAlgo(maxSum));


        String s="hello";
        System.out.println(reversString(s));


        String s2="aabbc";
        frequency(s2);


        String s3=" hello ga world";
        reverseSentence(s3);

    }

    //two sum
    static int[] twoSum(int []arr,int k){
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i=0;i<arr.length;i++){
            int complement = k-arr[i];
            if(map.containsKey(complement)){
                return new int[]{map.get(complement),i};
            }else{
                map.put(arr[i],i);
            }
        }
        return new int[]{-1};
    }

    //remove duplicate from the sorted array
    static int removeDuplicate(int []duplicate){
        int n=duplicate.length;
        if(n == 0)
            return 0;

        int i=0;
        for(int j=1;j<n;j++){

            if(duplicate[i]!=duplicate[j]){
                i++;
                duplicate[i]=duplicate[j];
            }
        }
    return i+1;
    }



    // find the second largest no
    static int secondLargest(int arr[]){
        if(arr.length<=1)
            return -1;

        int smallest=Integer.MIN_VALUE;
        int largest=smallest;
        int secondLargest=smallest;

        for (int num:arr){
            if(largest==smallest ||num>largest){
                secondLargest=largest;
                largest=num;
            } else if (secondLargest == smallest|| (num>secondLargest && num<largest)){
                secondLargest=num;
            }
        }
        return secondLargest!=smallest?secondLargest:smallest;
    }


    //move all zeros to end
    static void moveZeroEnd(int []arr){

        int k=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]!=0) {
                arr[k] = arr[i];
                k++;
            }
        }
        for(int i=k;i<arr.length;i++){
            arr[i] =0;
        }
        System.out.println(Arrays.toString(arr));
    }


    //majority element
    static int majorityElement(int arr[]){

        HashMap<Integer,Integer>map =new HashMap<>();
        for(int num:arr){
            map.put(num,map.getOrDefault(num,0)+1);
            if(map.get(num)>arr.length/2){
                return num;
            }
        }
    return -1;
    }
    
    
    
    //Rotate the Array by K position
    static int[] rotateArray(int []arr,int k){
        if(arr.length==0)
            return arr;

        k=k%arr.length;
        revese(arr,0,arr.length-1);
        revese(arr,0,k-1);
        revese(arr,k,arr.length-1);
    return arr;
    }

    private static void revese(int []arr,int start,int end) {
        int i=start;
        int j=end;

        while(i<j){
            int temp=arr[i];
            arr[i] = arr[j];
            arr[j] =temp;
            i++;
            j--;
        }
    }


    //maximum subarray
    static int kadansAlgo(int []arr){
        int current=arr[0];
        int max=arr[0];


        for(int num:arr){
            current= Math.max(num,num+current);
            max= Math.max(current,max);
        }
    return max;
    }


    //reverse a string
    static String reversString(String str){
        String rev="";
        char []ch=str.toCharArray();
        int j=ch.length-1;
        while(j>=0){
            rev+=ch[j];
            j--;
        }
    return rev;
    }


    //character frequency
    static void frequency(String s){
        HashMap<Character,Integer> map = new HashMap<>();
        HashSet<Character>set = new HashSet<>();


        for(char ch:s.toCharArray()){
            map.put(ch,map.getOrDefault(ch,0)+1);
        }

        for(char ch:s.toCharArray()){
            if(!set.contains(ch)){
                set.add(ch);
                System.out.println(ch+" = "+map.get(ch));
            }
        }
        System.out.println(set.size());
    }


    //reverse a sentence
    static void reverseSentence(String str){
        str.trim();
        String []ch=str.split(" ");
        String rev = "";

        int j=ch.length-1;
        while (j>=0){
            rev+=ch[j]+" ";
            j--;
        }
        System.out.println(rev);
    }
}
