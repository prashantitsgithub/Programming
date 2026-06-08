package org.example.jspider.numerical;

public class DecToOctal {
    public static void main(String[] args) {
        int n=64;
        String s="";
        while(n>0){
            int rem=n%8;
            s=rem+s;
            n/=8;
        }
        System.out.println(s);
    }
}
