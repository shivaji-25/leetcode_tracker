// Last updated: 17/09/2026, 10:15:23
class Solution {
    public boolean isMonotonic(int[] nums) {
       boolean inc=true;
       boolean dec=true;
       for(int i=1;i<nums.length;i++){
        if(nums[i]>nums[i-1]){
            dec=false;
        }
        else if (nums[i]<nums[i-1]){
            inc=false;
        }
       }
       return inc||dec;
    }
}