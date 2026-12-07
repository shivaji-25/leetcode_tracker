// Last updated: 07/12/2026, 19:51:11
class Solution {
    public int minimumBuckets(String b) {
        int count=0;
        char a[]=b.toCharArray();
         for(int i=0;i<a.length;i++){
            if(a[i]=='H'){
                if(i+1<a.length && a[i+1]=='.'){
                    count++;
                    i+=2;
                }
                 else if(i-1>=0 && a[i-1]=='.')count++;
            else{
                return -1;
            }

            }
           
         }
         return count;

    }
}