class Solution {
    public static int m = 1000000007;

    long power(long n, long k) {
        long ans = 1;

        while (k > 0) {
            if (k % 2 == 1) {
                ans = (ans * n) % m;
            }

            n = (n * n) % m;
            k = k / 2;
        }

        return ans;
    }

    public int countValidStrings(int n, int k) {

        long same = power(26, k);
        long diff = power(25, n - k);

        return (int)((same * diff) % m);
    }
}