package org.example.jspider.numerical;

public class LeapYear {
    static void check(int year){
        if(year%4==0 && year%100 !=0){
            System.out.println("leap year");
        }else if(year%4==0){
            System.out.println("leap year");
        }else{
            System.out.println("not leap year");
        }
    }

    public static void main(String[] args) {
        check(2004);
    }
}
