// Last updated: 16/12/2026, 09:40:58
class Solution {
    public int numWaterBottles(int numBottles, int numExchange) {
        return numBottles +(numBottles-1) /(numExchange-1);
    }
}