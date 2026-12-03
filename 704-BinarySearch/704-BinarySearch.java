// Last updated: 03/12/2026, 13:01:56
1class Solution {
2    public int search(int[] nums, int target) {
3        int l = 0;
4        int r = nums.length - 1;
5
6        while (l <= r) {
7            int mid = (l + r) / 2;
8
9            if (nums[mid] == target) {
10                return mid;  
11            } 
12            else if (nums[mid] < target) {
13                l = mid + 1; 
14            } 
15            else {
16                r = mid - 1; 
17            }
18        }
19
20        return -1;
21    }
22}