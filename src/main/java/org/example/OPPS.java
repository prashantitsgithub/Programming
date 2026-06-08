package org.example;

import java.util.HashSet;

public class OPPS {

    //Student info
    public static class Student {
        String name;
        int r_no;
        double percentage;
    }

    //mafia
    public static void check(int []arr){
        int result=0;
        int k=1;
        for(int i=0;i< arr.length;i++){
            for(int j=0;j< arr.length;j++){
                if(arr[i]<arr[j] && arr[j]-arr[i] == k){
                    result+=1;
                }
            }
        }
        System.out.println(result);
    }


///   aabcdebd



    public static void maxStringLength(String s){
        HashSet<Character> set = new HashSet<>();

        int left =0;
        int max=0;
        for(int right=0;right<s.length();right++) {
            if (set.contains(s.charAt(left))) {
                set.remove(s.charAt(left));
                left++;
            }else{
                set.add(s.charAt(left));
                left++;
        }


        }

    }










    public static  void main(String[] args) {
//        Student s1 =new Student();
//        s1.name="Aman";
//        s1.r_no=23;
//        s1.percentage=45;
//        System.out.println(s1.name+" "+s1.percentage);

        int []arr = {1,2,2,1};
        check(arr);

    }
}
