package org.example.jspider.numerical;

public class BinaryToDec {
    public static void main(String[] args) {
        int bin=11;
       int dec=0;
        int count=0;

        while(bin>0){
            int deg=bin%10;
            int pow=(int) Math.pow(2,count++);
            dec=dec+pow*deg;
            bin/=10;
        }
        System.out.println(dec);
    }
}
