package org.example.jspider.String;

public class ReverseEachWord {
    public static void main(String[] args) {
        String s="ram is good";
        String rev="";

        String[] s1=s.split(" ");
        for(int i=0;i<s1.length;i++){
            rev+=(new StringBuffer(s1[i]).reverse().toString()+ " ");

        }
        System.out.println(rev);
    }
}
