class Solution {
    public int lastStoneWeight(int[] stones) {
        int n = stones.length;
        for (int i = 0; i < n - 1; i++) {
            Arrays.sort(stones);
            int y = stones[n - 1];
            int x = stones[n - 2];
            if (x == y) {
                stones[n - 1] = 0;
                stones[n - 2] = 0;
            } else {
                int r = y - x;
                stones[n - 1] = r;
                stones[n - 2] = 0;
            }
        }
        return stones[n - 1];
    }
}