// Last updated: 11/12/2026, 09:08:30
1class Solution {
2    public void moveZeroes(int[] nums) {
3      int i=0;
4      int j=0;
5     while(i<nums.length){
6        if(nums[i]!=0){
7            int temp=nums[i];
8            nums[i]=nums[j];
9            nums[j]=temp;
10            j++;
11        }
12        i++;
13     }
14    }
15}