// Last updated: 12/31/2026, 9:26:59 AM
1class Solution {
2    public String longestPalindrome(String s) {
3        if( s == null || s.length() < 1){
4            return "";
5        }
6
7        int start = 0;
8        int end = 0;
9
10        for(int i = 0; i < s.length(); i++){
11            int len1 = expandFromCenter(s, i, i);
12            int len2 = expandFromCenter(s, i, i+1);
13            int len = Math.max(len1, len2);
14            if(len > end - start){
15
16                start = i - (len - 1) / 2;
17                end = i + len / 2;
18            }
19        }
20        return s.substring(start, end+1);
21    }
22    public int expandFromCenter(String s, int left, int right){
23        while(left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)){
24            left--;
25            right++;
26        }
27        return right - left - 1;
28    }
29}