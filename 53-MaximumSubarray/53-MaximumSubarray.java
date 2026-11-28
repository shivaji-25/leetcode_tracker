// Last updated: 28/11/2026, 20:05:47
1
2class Solution {
3    public int maxSubArray(int[] nums) {
4
5        int max = Integer.MIN_VALUE;
6        int sum = 0;
7        int i = 0;
8
9        while (i < nums.length) {
10
11            sum += nums[i];
12
13            if (sum > max) {
14                max = sum;
15            }
16
17            if (sum < 0) {
18                sum = 0;
19            }
20
21            i++;
22        }
23
24        return max;
25    }
26}
27