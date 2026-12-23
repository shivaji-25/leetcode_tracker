// Last updated: 23/12/2026, 22:10:48
class Solution {
    public int lengthOfLongestSubstring(String s) {
     HashSet<Character> set=new HashSet<>();
     int i=0;
     int length=0;
     for(int j=0;j<s.length();j++){
        char a=s.charAt(j);
        while(set.contains(a)){
            set.remove(s.charAt(i));
            i++;
        }
        set.add(a);
        length=Math.max(length,j-i+1);
     }
     return length;
    }
}