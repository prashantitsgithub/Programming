package org.example.jspider.numerical;

public class DecToBinary {
    static String  converter(int n){
        String s="";

        while(n>0){
            int rem=n%2;
            s=rem+s;
            n/=2;
        }
    return s;
    }

    public static void main(String[] args) {
        System.out.println(converter(2));
    }
}
