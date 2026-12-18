// Last updated: 18/12/2026, 11:41:21
class Solution {
    public int maxVowels(String s, int k) {
        char a[]=s.toCharArray();
        int sum=0;
        for(int i=0;i<k;i++){
            if(isVowels(a[i])){
                sum++;
            }
        }
        int max=sum;
        for(int j=k;j<a.length;j++){
            if(isVowels(a[j])) sum++;
            if(isVowels(a[j-k])) sum--;
            max=Math.max(sum,max);

        }
        return max;
        
    }
    private boolean isVowels(char c){
            return c=='a' || c=='e' || c=='i' ||c=='o' ||c=='u';
        }
}