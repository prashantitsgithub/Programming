package org.example.jspider.numerical;

public class ImmediatePrime {

    static int nearPrime(int n){
        int prev=n-1;
        int next=n+1;

        while (true) {
            if (isPrime(prev)) {
                return prev;
            }else if(isPrime(next)){
                return next;
            }
            else {
                prev-=1;
                next+=1;
            }
        }

    }

    static boolean isPrime(int n){
        if(n<=1)
            return false;

        for(int i=2;i<=n/2;i++){
            if(n%i==0)
                return false;
        }
        return true;
    }

    public static void main(String[] args) {
        System.out.println(nearPrime(5));
    }
}
