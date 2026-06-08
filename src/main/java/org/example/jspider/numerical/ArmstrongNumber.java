package org.example.jspider.numerical;

public class ArmstrongNumber {
    static boolean isArmstrong(int n){
        int org=n;
        int size=count(n);
        int total=0;
        while(n>0){
            total+=Math.pow(n%10,size);
            n/=10;
        }
        return org==total;

    }

    private static int count(int n) {
        int total=0;
        while(n>0){
            total+=1;
            n/=10;
        }
        return total;
    }

    public static void main(String[] args) {
        if(isArmstrong(153)){
            System.out.println("Armstrong");
        }else{
            System.out.println("Not Armstrong");
        }
    }
}
