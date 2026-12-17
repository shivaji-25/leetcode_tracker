// Last updated: 17/12/2026, 10:29:45
public class Solution extends GuessGame {
    public int guessNumber(int n) {
        int i = 1;
        int j = n;
        
        while (i <= j) {
            int mid = i + (j - i) / 2;
            int res = guess(mid);
            
            if (res == 0) {
                return mid;      // Found the exact number
            } else if (res == -1) {
                j = mid - 1;     // mid is higher than the picked number
            } else {
                i = mid + 1;     // mid is lower than the picked number
            }
        }
        
        return -1; // Unreachable if the picked number is guaranteed to be between 1 and n
    }
}
