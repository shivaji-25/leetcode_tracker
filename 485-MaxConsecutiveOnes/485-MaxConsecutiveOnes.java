// Last updated: 09/12/2026, 14:37:23
class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
     int max=0;
     int i=0;
     int count=0;
     while(i<nums.length){
        if(nums[i]==1){
            count++;
        }
        else{
            count=0;
        }
        max=Math.max(count,max);
        i++;
     }
     
     return max;
    }
    
}