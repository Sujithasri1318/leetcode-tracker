// Last updated: 12/28/2026, 6:58:51 PM
1class Solution {
2    public void rotate(int[] nums, int k) {
3        int n = nums.length;
4        k %= n;
5
6        reverse(nums, 0, n - 1);
7        reverse(nums, 0, k - 1);
8        reverse(nums, k, n - 1);
9    }
10    private void reverse(int[] nums, int left, int right){
11        while(left < right){
12            int temp = nums[left];
13            nums[left] = nums[right];
14            nums[right] = temp;
15            left++;
16            right--;
17            
18        }
19    }
20}