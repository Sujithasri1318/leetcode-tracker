// Last updated: 12/28/2026, 2:15:12 PM
1class Solution {
2    public int maxProduct(int[] nums) {
3        int max = 0;
4        for(int i = 0; i < nums.length; i++){
5            for(int j = i + 1 ; j < nums.length; j++){
6                int mul = ((nums[i] - 1) * (nums[j] - 1));
7                if( mul > max){
8                    max = mul;
9                }
10            }
11        }
12
13        return max;
14    }
15}