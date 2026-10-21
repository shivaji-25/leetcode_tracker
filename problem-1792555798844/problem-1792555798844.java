// Last updated: 21/10/2026, 09:39:58
1class Solution {
2    public void merge(int[] nums1, int m, int[] nums2, int n) {
3        ArrayList<Integer> n1=new ArrayList<>();
4        for(int i=0;i<m;i++){
5            n1.add(nums1[i]);
6        }
7        for(int j=0;j<n;j++){
8            n1.add(nums2[j]);
9
10        }
11        Collections.sort(n1);
12        for(int i=0;i<m+n;i++){
13            nums1[i]=n1.get(i);
14        }
15    }
16}