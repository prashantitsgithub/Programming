package org.example.jspider.String;

public class ReverseSentence {
    public static void main(String[] args) {
        String s="Ram is Good";

        System.out.println(revesedString(s));
    }

    private static String revesedString(String s) {

        String[] ss=s.split(" ");
        String rev="";

       for(int i=ss.length-1;i>=0;i--){
           rev+=ss[i]+" ";
       }
       return rev;
    }
}
