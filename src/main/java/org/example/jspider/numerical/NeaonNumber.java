package org.example.jspider.numerical;

public class NeaonNumber {

    static boolean check(int n){
        int square=n*n;
        int sum=0;

        while(square>0){
            sum+=square%10;
            square/=10;
        }
        return n==sum;
    }

    public static void main(String[] args) {
        if(check(89)){
            System.out.println("neon number");
        }else {
            System.out.println("not neon number");
        }
    }

}
