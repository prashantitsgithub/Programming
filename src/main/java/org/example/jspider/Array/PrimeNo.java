package org.example.jspider.Array;

public class PrimeNo {
    public static void main(String[] args) {
        int arr[]={10,15,5,7,13};

        for(int num:arr){
            if(isPrime(num))
                System.out.println(num);
        }
    }

    static boolean isPrime(int n){
        if(n<=1)
            return false;

        for(int i=2;i<=n/2;i++){
            if(n%i == 0)
                return false;
        }
    return true;
    }
}
