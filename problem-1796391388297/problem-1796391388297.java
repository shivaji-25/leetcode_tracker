// Last updated: 04/12/2026, 19:06:28
1class Solution {
2    public int maximumWealth(int[][] accounts) {
3        int max=Integer.MIN_VALUE;
4    
5     for(int i=0;i<accounts.length;i++){
6            int sum=0;
7        for(int j=0;j<accounts[0].length;j++){
8            sum+=accounts[i][j];
9        }
10        if(sum>max){
11            max=sum;
12        }
13     }
14     return max;
15    }
16}