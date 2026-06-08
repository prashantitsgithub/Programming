package org.example.jspider.numerical;

public class DecToHexaDecimal {
    public static void main(String[] args) {
        int n=31;
        String hex="";
        while(n>0){
            int rem=n%16;
            if(n>9){
                hex=(char)(rem+55)+hex;
            }else{
                hex=rem+hex;
            }
            n/=16;
        }
        System.out.println(hex);
    }
}
