package org.example.jspider.numerical;

public class PrimeNumber {

    //beteen 0-50

    static void printPrime(int first,int last){
        for(int i=first;i<=last;i++){
            if(isPrime(i))
                System.out.print(i+" ");
        }
    }

    private static boolean isPrime(int n) {
        if(n<=1)
            return false;
        for(int i=2;i<=n/2;i++){
            if(n%i==0)
                return false;
        }
    return true;
    }

    public static void main(String[] args) {

        printPrime(1,50);
    }
}
