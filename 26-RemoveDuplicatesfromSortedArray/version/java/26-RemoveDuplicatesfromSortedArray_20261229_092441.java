// Last updated: 12/29/2026, 9:24:41 AM
1class Solution {
2    public int removeDuplicates(int[] nums) {
3
4        int i = 0;
5
6        for (int j = 1; j < nums.length; j++) {
7
8            if (nums[i] != nums[j]) {
9                i++;
10                nums[i] = nums[j];
11            }
12        }
13
14        return i + 1;
15    }
16}