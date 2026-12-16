// Last updated: 16/12/2026, 09:42:01
class Solution {
    public String reverseVowels(String s) {
        char []a=s.toCharArray();
        String vowels="aeiouAEIOU";
        int i=0;
        int j=s.length()-1;
        while(i<j){
            while(i<j && vowels.indexOf(a[i]) == -1){
                i++;
            }
            while(i<j && vowels.indexOf(a[j]) == -1){
                j--;
            }
            char temp=a[i];
            a[i]=a[j];
            a[j]=temp;
            i++;
            j--;
        }
        String a1=new String(a);
        return a1;
    }
}