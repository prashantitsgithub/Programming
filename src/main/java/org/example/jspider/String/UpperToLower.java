package org.example.jspider.String;

public class UpperToLower {
    public static void main(String[] args) {
        String s="abcDEF";
        char []chars=s.toCharArray();

        for(int i=0;i<s.length();i++){
            char ch=chars[i];

            if(ch>='A' && ch<='Z' ){
                chars[i] = (char)(ch+32);
            }else if (ch>='a'&&ch<='z'){
                chars[i] = (char)(ch-32);
            }
        }

        System.out.println(chars);
    }
}
