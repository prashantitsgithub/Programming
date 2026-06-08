package org.example;

import java.util.Arrays;
import java.util.Stack;

public class DP {
    public static void main(String[] args) {


        String s = "Hello World";
        reverseString(s);

//        String[] arr = s.split(" ");
//
//        for (int i = 0; i < arr.length; i++){
//            char[] ch = arr[i].toCharArray();
//            int k =0;
//            int j = ch.length-1;
//            while(k<j){
//                char temp = ch[k];
//                ch[k] = ch[j];
//                ch[j] = temp;
//
//                k++;
//                j--;
//            }
//            arr[i] = new String(ch);
//
//        }
//        System.out.println(Arrays.toString(arr));
    }


    public static void reverseString(String s) {
        Stack<Character> st = new Stack<>();
        s = s.trim();
        StringBuilder reverse = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) != ' ') {
                st.push(s.charAt(i));
            } else {
                while (!st.isEmpty()) {
                    reverse.append(st.pop());
                }
                reverse.append(" ");
            }
        }
        while (!st.isEmpty()) {
            reverse.append(st.pop());
        }


        System.out.println(reverse);
    }


}