// Last updated: 16/12/2026, 21:13:52
class Solution {
    public int hIndex(int[] citations) {
       Arrays.sort(citations);
       int length=citations.length;
       int rem=length;
       int i=0;
       int count=0;
       while(i<length){
          rem=length-i;
          if(citations[i]>=rem){
            return rem;
          }
          else{
            i++;
          }
       }
       return 0;
    }
}