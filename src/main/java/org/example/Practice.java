// Online Java Compiler
// Use this editor to write, compile and run your Java code online

package org.example;
import java.util.Scanner;

public class Practice {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a valid String: ");
        String s = sc.nextLine().toLowerCase();
        Stringa(s);
    }
    public static void Stringa(String s){
        char[] ch= s.toCharArray();
        String s1 ="";
        for(int i=ch.length-1;i>=0;i--){

            s1 = s1 + ch[i];
        }
        System.out.println(s1);
    }
}
