package org.example.jspider.String;

public class CountDiffernt {
    public static void main(String[] args) {
        int num=0, sc=0, ch=0;
        String s="abc@123";
        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);
            if(c >='0' && c<='9'){
                num++;
            }else if (c>='A' && c<='Z' || c>='a' && c<='z'){
                ch++;
            }else{
                sc++;
            }
        }

        System.out.println("numbers: "+num +"  Character: "+ch+"  Special Character: "+sc);
    }
}
