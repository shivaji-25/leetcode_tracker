// Last updated: 23/12/2026, 22:10:36
class Solution {
    public int threeSumClosest(int[] nums, int target) {
        Arrays.sort(nums);
        int sum=nums[0]+nums[1]+nums[2];
        for(int i=0;i<nums.length-2;i++){
            
            int left=i+1;
            int right=nums.length-1;
            while(left<right){
            int close=nums[i]+nums[left]+nums[right];
            if(Math.abs(target-close)<Math.abs(target-sum)){
                sum=close;
            }
            else if(close==target){
                return target;
            }
            else if(close<target){
                left++;
            }
            else{
                right--;
            }
            }
        }
        return sum;
    }
}