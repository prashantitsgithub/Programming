package org.example.jspider.pattern;

public class pattern1 {

    public static void main(String[] args) {
        pattern1();
        System.out.println();
        pattern2();
        System.out.println();
        pattern3();
        System.out.println();
        pattern4();
        System.out.println();
        pattern5();
        System.out.println();
        pattern6();
        System.out.println();
        pattern7();
        System.out.println();
        pattern8();
        System.out.println();
        pattern9();
        System.out.println();
        pattern10();
        System.out.println();
        pattern11();
        System.out.println();
        pattern12();
        System.out.println();
        pattern13();
        System.out.println();
        pattern14();
        System.out.println();
        pattern15();
        System.out.println();
        pattern16();
        System.out.println();
        pattern17();
        System.out.println();
        pattern18();
        System.out.println();
        pattern19();
        System.out.println();
        pattern20();
        System.out.println();
        pattern21();
        System.out.println();
        pattern22();
        System.out.println();
        pattern23();
        System.out.println();
        pattern24();

    }

    static void pattern1(){
        for(int i=1;i<=5;i++){
            for(int j=1;j<=5;j++){
                if(j%2==0)
                    System.out.print(0+" ");
                else
                    System.out.print(1+" ");
            }
            System.out.println();
        }
    }

    static void pattern2(){
        for(int i=1;i<=5;i++){
            for(int j=1;j<=5;j++){
                System.out.print(j+" ");
            }
            System.out.println();
        }
    }


    static void pattern3(){
        int count=0;
        for(int i=1;i<=5;i++){
            for(int j=1;j<=5;j++){
                System.out.print(count++ +"  ");
            }
            System.out.println();
        }
    }


    static void pattern4(){
        int count=65;
        for(int i=1;i<=5;i++){
            for(int j=1;j<=5;j++){
                System.out.print((char) count++ +" ");
            }
            System.out.println();
        }
    }

    static void pattern5(){
        int count=65;
        for(int i=1;i<=5;i++){
            for(int j=1;j<=5;j++){
                System.out.print((char) count +" ");
            }
            System.out.println();
            count++;
        }
    }

    static void pattern6(){

        for(int i=1;i<=5;i++){
            for(int j=1;j<=5;j++){
                System.out.print((char)(j+96) +" ");
            }
            System.out.println();

        }
    }

    static void pattern7(){

            for(int i=1;i<=5;i++){
                for(int j=1;j<=i;j++){
                    System.out.print("* ");
                }
                System.out.println();

            }
    }

    static void pattern8(){
        for(int i=1;i<=5;i++){
            for(int j=1;j<=i;j++){
                System.out.print(i+" ");
            }
            System.out.println();
        }
    }


    static void pattern9(){
        for(int i=1;i<=5;i++){
            for(int j=1;j<=i;j++){
                System.out.print(j+" ");
            }
            System.out.println();
        }
    }

    static void pattern10(){
        for(int i=1;i<=5;i++){
            for(int j=1;j<=i;j++){
                if(i%2==0) {
                    System.out.print((char) (i + 64) + " ");
                }else{
                    System.out.print((char) (i + 96) + " ");
                }
            }
            System.out.println();
        }
    }


    static void pattern11(){
        int n=1;
        for(int i=1;i<=5;i++){
            for(int j=1;j<=i;j++){
                System.out.print(n++ +"  ");
            }
            System.out.println();
        }
    }

    static void pattern12(){

        for(int i=1;i<=5;i++){
            int n=i;
            for(int j=1;j<=i;j++){
                System.out.print(n-- +" ");
            }
            System.out.println();
        }
    }

    static void pattern13(){
        int n=5;
        int sp=n-1;

        for(int i=1;i<=n;i++){
            for(int j=1;j<=sp;j++){
                System.out.print("  ");
            }
            for(int s=1;s<=i;s++){
                System.out.print("* ");
            }
            sp--;
            System.out.println();
        }
    }

    static void pattern14(){
        int n=5;
        int sp=n-1;

        for(int i=1;i<=n;i++){
            for(int j=1;j<=sp;j++){
                System.out.print("  ");
            }
            for(int s=1;s<=i;s++){
                System.out.print(i+" ");
            }
            sp--;
            System.out.println();
        }
    }

    static void pattern15() {
        int n = 5;
        int sp = n - 1;

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= sp; j++) {
                System.out.print("  ");
            }
            for (int s = 1; s <= i; s++) {
                System.out.print(s + " ");
            }
            sp--;
            System.out.println();
        }
    }


    static void pattern16() {
        int n = 5;
        int sp = n - 1;


        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= sp; j++) {
                System.out.print("  ");
            }
            for (int s = 1; s <= i; s++) {
                System.out.print((char)(s+64) + " ");
            }
            sp--;
            System.out.println();
        }
    }


    static void pattern17() {
        int n = 5;
        int sp = n - 1;


        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= sp; j++) {
                System.out.print("  ");
            }
            for (int s = 1; s <= i; s++) {
                if(i%2==0) {
                    System.out.print((char) (s + 64) + " ");
                }else{
                    System.out.print((char) (s + 96) + " ");
                }
            }
            sp--;
            System.out.println();
        }
    }

    static void pattern18() {
        int n = 5;
        int sp = n - 1;
        int start=1;

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= sp; j++) {
                System.out.print("  ");
            }
            for (int s = 1; s <= start; s++) {
                System.out.print("* ");
            }
            sp--;
            start+=2;
            System.out.println();
        }
    }

    static void pattern19() {
        int n = 5;
        int sp = n - 1;
        int star=1;

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= sp; j++) {
                System.out.print("  ");
            }
            for (int s = 1; s <= star; s++) {
                System.out.print(i+" ");
            }
            sp--;
            star+=2;
            System.out.println();
        }
    }

    static void pattern20() {
        int n = 5;
        int sp = n - 1;
        int star=1;

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= sp; j++) {
                System.out.print("  ");
            }
            for (int s = 1; s <= star; s++) {
                System.out.print(s+" ");
            }
            sp--;
            star+=2;
            System.out.println();
        }
    }

    static void pattern21() {
        int n = 7;
        int sp = 0;
        int star=n;

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= sp; j++) {
                System.out.print("  ");
            }

            for (int s = 1; s <= star; s++) {
                System.out.print("* ");
            }

            sp++;
            star-=2;
            System.out.println();
        }
    }


    static void pattern22(){
        int n=5;
        int sp=n-1;

        for(int i=1;i<=n;i++){
            for(int k=1;k<=sp;k++){
                System.out.print(" ");
            }
            sp--;

            for(int j=1;j<=i;j++){
                if(i%2==0) {
                    System.out.print((char)(j+96) +" ");
                }else{
                    System.out.print((char)(j+64) +" ");
                }
            }
            System.out.println();
        }
    }


    static void pattern23(){
        int n=4;
        int sp=n-1;

        int total=1;

        for(int i=1;i<=n;i++){
            for(int j=1;j<=sp;j++){
                System.out.print(" ");
            }

            sp--;
            int count=1;
            for(int k=1;k<=total;k++){
                System.out.print(count +" ");
                if(k<=total/2){
                    count++;
                }else{
                    count--;
                }
            }
            total+=2;
            System.out.println();
        }
    }


    static void pattern24() {
        int n = 19;   // total rows
        int sp = 0;   // spaces
        int star = 10; // stars

        for (int i = 1; i <= n; i++) {
            // print spaces
            for (int j = 1; j <= sp; j++) {
                System.out.print(" ");
            }

            // print stars
            for (int k = 1; k <= star; k++) {
                System.out.print("* ");
            }

            // adjust spaces and stars
            if (i <= n / 2) {   // upper half
                sp++;
                star--;
            } else {           // lower half
                sp--;
                star++;
            }

            System.out.println();
        }
    }

}
