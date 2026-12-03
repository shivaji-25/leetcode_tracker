// Last updated: 03/12/2026, 19:06:29
1class Solution {
2    public void setZeroes(int[][] matrix) {
3        int a=matrix.length;
4        int b=matrix[0].length;
5      int copy[][]=new int[a][b];
6      for(int i=0;i<a;i++){
7        for(int j=0;j<b;j++){
8            copy[i][j]=matrix[i][j];
9        }
10      }
11      for(int i=0;i<a;i++){
12        for(int j=0;j<b;j++){
13            if(copy[i][j]==0){
14                for(int a1=0;a1<b;a1++){
15                    matrix[i][a1]=0;
16                }
17                for(int b1=0;b1<a;b1++){
18                    matrix[b1][j]=0;
19                }
20            }
21        }
22      }
23      
24
25    }
26}