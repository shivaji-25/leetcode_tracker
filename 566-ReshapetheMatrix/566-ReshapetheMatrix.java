// Last updated: 04/12/2026, 19:22:08
1class Solution {
2    public int[][] matrixReshape(int[][] mat, int r, int c) {
3        if(mat.length*mat[0].length!=r*c)return mat;
4        int res[][]=new int[r][c];
5        int col=0;
6        int row=0;
7        for(int i=0;i<mat.length;i++){
8            for(int j=0;j<mat[0].length;j++){
9               res[row][col] = mat[i][j];
10                col++;
11
12                if (col == c) {
13                    col = 0;
14                    row++;
15                }
16            }
17        }
18        return res;
19    }
20}