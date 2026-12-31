// Last updated: 12/31/2026, 9:59:43 AM
1class Solution {
2    public int countSubstrings(String s) {
3        int count = 0;
4        for(int i = 0; i < s.length(); i++){
5            count += expand(s, i, i);
6            count += expand(s, i, i+1);
7        }
8        return count;
9    }
10    public int expand(String s, int left, int right){
11        int count = 0;
12
13        while(left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)){
14            count++;
15            left--;
16            right++;
17        }
18        return count;
19    }
20}