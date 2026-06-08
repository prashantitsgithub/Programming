package org.example.jspider.numerical;

public class GCDof2No {
    public static void main(String[] args) {
        int n=15;
        int m=20;
        int gcd=0;

        for(int i=1;i<=m && i<=n;i++){
            if(n%i ==0 && m%i==0){
                gcd=i;
            }
        }
        System.out.println(gcd);
    }
}
