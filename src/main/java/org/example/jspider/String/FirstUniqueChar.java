package org.example.jspider.String;

public class FirstUniqueChar {
    public static void main(String[] args) {
        String s="abaac";

        for(int i=0;i<s.length();i++){
            if(s.indexOf(s.charAt(i)) == s.lastIndexOf(s.charAt(i))){
                System.out.println(s.charAt(i));
                break;
            }
        }
    }
}
