package practice.dsa.longest_substring_epam;

public class Solution {

   // Write a program to find the longest substring with unique characters using core Java.

    public String longestSunstring(String s){

        //

        int n=s.length();

        // s-> "abcabcaaabccrtgftyu";

        int[] map=new int[26];

        int max=0;
        int p1=0,p2=0;
        String res="";

        while(p2<n){
            while(p1<p2 && map[s.charAt(p2)-'a']>0){
                map[s.charAt(p1)-'a']--;
                p1++;
            }

            int currLength=p2-p1+1;
            if(currLength>max){
                max=currLength;
                res=s.substring(p1,p2+1);
            }

            map[s.charAt(p2)-'a']++;
            p2++;
        }
        return res;
    }
}
