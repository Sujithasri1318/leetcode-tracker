// Last updated: 12/30/2026, 9:39:31 AM
1class Solution {
2    public int[] intersection(int[] nums1, int[] nums2) {
3        ArrayList<Integer> list = new ArrayList<>();
4
5        for(int i = 0; i < nums1.length; i++){
6            for(int j = 0; j < nums2.length; j++){
7                if(nums1[i] == nums2[j] && !list.contains(nums1[i])){
8                    list.add(nums1[i]);
9                }
10            }
11        }
12        int[] result = new int[list.size()];
13
14        for(int i = 0; i < list.size(); i++){
15            result[i] = list.get(i);
16        }
17
18        return result;
19    }
20}