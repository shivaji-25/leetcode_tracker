// Last updated: 09/12/2026, 14:36:34
class Solution {
    public int largestAltitude(int[] gain) {
        int n=gain.length;
       int trip[]=new int[n+1];
       for(int i=0;i<n;i++){
          trip[i+1]=trip[i]+gain[i];
       }
       int max=Integer.MIN_VALUE;
       for(int i=0;i<trip.length;i++){
        max=Math.max(max,trip[i]);
       }
       return max;
    }
}