// Last updated: 29/11/2026, 19:02:04
1class Solution {
2    public int[] intersection(int[] nums1, int[] nums2) {
3        HashSet<Integer> map=new HashSet<>();
4        HashSet<Integer> map1=new HashSet<>();
5        for(int x:nums1){
6            map.add(x);
7        }
8        for(int y:nums2){
9            map1.add(y);
10        }
11        map.retainAll(map1);
12        int arr[]=new int[map.size()];
13       int i=0;
14       for(int a:map){
15        arr[i]=a;
16        i++;
17       }
18       return arr;
19    }
20}