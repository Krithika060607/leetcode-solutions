class Solution {
    public int[] constructRectangle(int area) {
        int bestL = area;
        int bestW = 1;
        for (int w = 1; w * w <= area; w++) {
            if (area % w == 0) {
                int l = area / w;
                bestL = l;
                bestW = w;
            }
        }
        return new int[]{bestL, bestW};
    }
}