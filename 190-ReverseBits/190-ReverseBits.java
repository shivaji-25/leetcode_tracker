// Last updated: 05/12/2026, 13:48:29
1class Solution {
2   
3public int reverseBits(int n) {
4    int result = 0;
5
6    for (int i = 0; i < 32; i++) {
7        int bit = n & 1;
8
9        result = (result << 1) | bit;
10
11        n = n >>> 1;
12    }
13
14    return result;
15}
16
17}