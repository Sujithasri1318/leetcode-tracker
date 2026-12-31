// Last updated: 12/31/2026, 9:25:13 AM
1class Solution {
2    public int lengthOfLongestSubstring(String s) {
3        String str = "";
4        int max = 0;
5
6        for(int i = 0; i < s.length() ; i++){
7            while(str.indexOf(s.charAt(i)) != -1){
8                str = str.substring(1);
9            }
10
11            str = str + s.charAt(i);
12            max = Math.max(max, str.length());
13        }
14
15        return max;
16    }
17}