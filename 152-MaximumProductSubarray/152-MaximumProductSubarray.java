// Last updated: 16/12/2026, 09:42:42
class Solution {
    public int maxProduct(int[] nums) {
       int i=0;
       int j=nums.length-1;
       int prev=1;
       int suff=1;
       int max=Integer.MIN_VALUE;
       while(i<nums.length){
        if(prev==0) prev=1;
        if(suff==0) suff=1;
        prev*=nums[i];
        suff*=nums[j];
        max=Math.max(max,Math.max(prev,suff));
        i++;
        j--;
       }
       return max;
    }
}