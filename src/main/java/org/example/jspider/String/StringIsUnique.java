package org.example.jspider.String;

import java.util.HashSet;

public class StringIsUnique {
    public static void main(String[] args) {
        String s="abc";
        if(isUnique2(s))
            System.out.println("It is Unique");
        else System.out.println("It is not Unique");
    }

    static boolean isUnique(String s){
        for(int i=0;i<s.length();i++){
            for(int j=i+1;j<s.length();j++){
                if(s.charAt(j) == s.charAt(i))
                    return false;
            }
        }
        return true;
    }


    static boolean isUnique2(String s){
        HashSet<Character> set=new HashSet<>();
        for(char ch:s.toCharArray()){
            if(set.contains(ch))
                return false;
            else
                set.add(ch);
        }
        return true;
    }
}
