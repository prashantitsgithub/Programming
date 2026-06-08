package org.example.jspider.String;

public class LongestPalindrom {
    public static void main(String[] args) {
        String s="ababasa";
        int maxLen=0;
        String s1=null;
        for(int i=0;i<s.length();i++){

            for(int j=i+1;j<=s.length();j++){
                String sub=s.substring(i,j);

                    if (isPlindrom(sub)) {
                        if (sub.length() > maxLen) {
                            maxLen = sub.length();
                            s1 = sub;
                        }

                }
            }
        }
        System.out.println(maxLen + " "+ s1);
    }

    private static boolean isPlindrom(String sub) {
        int i=0,j= sub.length()-1;

        while(i<j){
            if(sub.charAt(i) != sub.charAt(j))
                return false;
            else {
                i++;
                j--;
            }
        }
        return true;
    }
}
