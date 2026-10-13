
class Solution {
    public int alternateDigitSum(int n) {
        int sum = 0;
        int count = 0;
        int digit;

        int temp = n;

        while (temp > 0) {
            count++;
            temp = temp / 10;
        }

        while (n > 0) {
            int digits = n % 10;

            if (count % 2 != 0) {
                digit = digits;
            } else {
                digit = -digits;
            }

            sum = sum + digit;
            count--;
            n = n / 10;
        }

        return sum;
    }
}
