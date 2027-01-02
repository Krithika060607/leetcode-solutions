class Solution {
    public String convertToBase7(int num) {
        if (num == 0) {
            return "0";
        }

        boolean isNegative = num < 0;
        int n = Math.abs(num);
        String result = "";

        while (n > 0) {
            int rem = n % 7;
            result = rem + result;
            n = n / 7;
        }

        if (isNegative) {
            result = "-" + result;
        }

        return result;
    }
}