class Solution {
    public int thirdMax(int[] nums) {
        Long max = null;
        Long secmax = null;
        Long thirdmax = null;

        for (int num : nums) {
            if ((max != null && num == max) || 
                (secmax != null && num == secmax) || 
                (thirdmax != null && num == thirdmax)) {
                continue;
            }

            if (max == null || num > max) {
                thirdmax = secmax;
                secmax = max;
                max = (long) num;
            } else if (secmax == null || num > secmax) {
                thirdmax = secmax;
                secmax = (long) num;
            } else if (thirdmax == null || num > thirdmax) {
                thirdmax = (long) num;
            }
        }

        return thirdmax != null ? thirdmax.intValue() : max.intValue();
    }
}
