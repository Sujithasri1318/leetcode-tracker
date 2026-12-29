// Last updated: 12/29/2026, 3:02:57 PM
1class Solution {
2    public int findMaxConsecutiveOnes(int[] nums) {
3        int count = 0;
4        int max = 0;
5
6        for(int i = 0; i < nums.length; i++){
7            if(nums[i] == 1){
8                count++;
9            }
10            else{
11                count = 0;
12            }
13            if(count > max){
14                max = count;
15            }
16        }
17        return max;
18    }
19}