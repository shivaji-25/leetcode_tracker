// Last updated: 09/12/2026, 14:36:22
class Solution {
    public int[] leftRightDifference(int[] nums) {
        int left[]=new int[nums.length];
        int right[]=new int[nums.length];
        for(int i=0;i<nums.length-1;i++){
            left[i+1]=left[i]+nums[i];
        }
        for(int i=nums.length-1;i>0;i--){
            right[i-1]=right[i]+nums[i];
        }
        for(int i=0;i<nums.length;i++){
            nums[i]=Math.abs(left[i]-right[i]);
        }
        return nums;
    }
}