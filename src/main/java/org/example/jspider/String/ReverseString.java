package org.example.jspider.String;

public class ReverseString {
    public static void main(String[] args) {
        String s="abcde";
        String rev="";

        char[] ch=s.toCharArray();

        int i=0,j=ch.length-1;
        while(i<j){
            char temp=ch[i];
            ch[i] = ch[j];
            ch[j] = temp;
            i++;
            j--;
        }

        for(char c:ch){
            rev+=c;
        }
        System.out.println(rev);
    }
}
