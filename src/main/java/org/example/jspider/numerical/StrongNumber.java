package org.example.jspider.numerical;

public class StrongNumber {

    static boolean isStrong(int n){
        int sum=0;
        int org=n;

        while(n>0){
            sum+=factorial(n%10);
            n/=10;
        }
        return sum==org;
    }

    static int factorial(int n){
        if(n==0||n==1)
            return 1;
        int fact=1;
        for(int i=2;i<=n;i++){
            fact*=i;
        }
        return fact;
    }


    public static void main(String[] args) {
        if(isStrong(145)){
            System.out.println("it is strong");
        }else{
            System.out.println("it is not strong");
        }
    }
}
