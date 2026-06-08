package org.example.jspider.String;

import java.util.Arrays;

public class AnagramChecker {
    public static void main(String[] args) {
        String s1="silent";
        String s2="listen";

        if(isAnagram(s1,s2))
            System.out.println("Anagram");
        else
            System.out.println("Not Anagram");
    }

    static boolean isAnagram(String s1, String s2){
        if(s1.length() != s2.length())
            return false;

        s1=s1.toLowerCase();
        s2=s2.toLowerCase();

        char[] ch1 = s1.toCharArray();
        char[] ch2 = s2.toCharArray();

        Arrays.sort(ch1);
        Arrays.sort(ch2);

        for(int i=0;i<s1.length();i++){
            if(s1.charAt(i) != s2.charAt(i));
        }

    return true;
    }
}
