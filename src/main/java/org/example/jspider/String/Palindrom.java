package org.example.jspider.String;

public class Palindrom {
    public static void main(String[] args) {
        String s="nayan";

        if(isPalindrom(s))
            System.out.println("Palindrom");
        else
            System.out.println("Not Palindrom");
    }

    static boolean isPalindrom(String s){
        int i=0,j=s.length()-1;
        while(i<j){
            if(s.charAt(i)!=s.charAt(j)){
                return false;
            }else {
                i++;
                j--;
            }
        }
        return true;
    }
}
