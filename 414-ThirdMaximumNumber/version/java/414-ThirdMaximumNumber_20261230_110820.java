// Last updated: 12/30/2026, 11:08:20 AM
1class Solution {
2    public int thirdMax(int[] nums) {
3        long max = Long.MIN_VALUE;
4        long sec_max = Long.MIN_VALUE;
5        long third_max = Long.MIN_VALUE;
6
7
8        for(int i = 0; i < nums.length; i++){
9
10            if(nums[i] > max){
11                third_max = sec_max;
12                sec_max = max;
13                max = nums[i];
14            }
15            else if(nums[i] > sec_max && nums[i] != max){
16                third_max = sec_max;
17                sec_max = nums[i];
18            }
19            else if(nums[i] > third_max && nums[i] != sec_max && nums[i] != max){
20                third_max = nums[i];
21            }
22
23        }
24        if(third_max == Long.MIN_VALUE){
25            return (int) max;
26        }
27        return (int) third_max;
28    }
29}