// Last updated: 04/12/2026, 19:39:06
1class Solution {
2    public int[][] transpose(int[][] matrix) {
3       int res[][] =new int[matrix[0].length][matrix.length];
4       for(int i=0;i<matrix.length;i++){
5        for(int j=0;j<matrix[0].length;j++){
6            res[j][i]=matrix[i][j];
7        }
8       }
9       return res;
10    }
11}