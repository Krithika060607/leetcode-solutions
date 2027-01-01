class Solution {
    public int[] findIndices(int[] nums, int iD, int vD) {
        int n = nums.length;
        int[] ans = {-1, -1};
        for (int i = 0; i < n; i++) {
            for (int j = i + iD; j < n; j++) {
                if (Math.abs(nums[i] - nums[j]) >= vD) {
                    ans[0] = i;
                    ans[1] = j;
                    return ans;
                }
            }
        }
        return ans;
    }
}