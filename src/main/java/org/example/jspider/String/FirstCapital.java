package org.example.jspider.String;

public class FirstCapital {
    public static void main(String[] args) {
        String s="jAi ShREe raM";
        char[] ch=s.toCharArray();

        for(int i=0;i<s.length();i++){

            if((i==0 || ch[i-1] == ' ') ){

                if((ch[i]>='a' && ch[i]<='z')) {
                    ch[i] = (char) (ch[i] - 32);
                }
            }else if(ch[i]>='A' && ch[i]<='Z'){
                ch[i] = (char)(ch[i]+32);
            }
        }
        System.out.println(ch);

        lastCharacter();
    }


    static void lastCharacter(){
        String s="jAi ShREe raM";
        char[] ch=s.toCharArray();

        for(int i=0;i<s.length();i++){

            if((i==ch.length-1 || ch[i+1] == ' ') ){

                if((ch[i]>='a' && ch[i]<='z')) {
                    ch[i] = (char) (ch[i] - 32);
                }
            }else if(ch[i]>='A' && ch[i]<='Z'){
                ch[i] = (char)(ch[i]+32);
            }
        }
        System.out.println(ch);
    }
}
