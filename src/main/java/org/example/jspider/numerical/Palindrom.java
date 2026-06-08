package org.example.jspider.numerical;

public class Palindrom {

    static boolean isPalindrome(int n){
        int org=n;
        int rev=0;
        while (n>0){
            rev=rev*10+n%10;
            n/=10;
        }
        return org==rev;
    }

    public static void main(String[] args) {
        if(isPalindrome(12)){
            System.out.println("Palindrome");
        }else{
            System.out.println("Not Palindrome");
        }
    }
}
