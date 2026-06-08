package org.example.jspider.String;

public class Frequency {
    public static void main(String[] args) {
        String s="abacbad";

        char[] ch=s.toCharArray();
        boolean[] vis=new boolean[ch.length];
        for(int i=0;i<ch.length;i++){
            if(vis[i] == false){
                int count=11;
                for(int j=i+1;j<ch.length;j++){
                    if(ch[j] == ch[i]){
                        count++;
                        vis[j] =true;
                    }
                }
                System.out.println(ch[i] + " -> "+count);
            }
        }
    }
}
