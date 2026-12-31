class Solution {
    public long countSubarrays(int[] nums) {
        List<long[]> prev = new ArrayList<>();

        long ans = 0;

        for (int x : nums) {
            List<long[]> curr = new ArrayList<>();

            curr.add(new long[]{x, x, 1});

            for (long[] arr : prev) {
                long g = gcd(arr[0], x);
                long a = arr[1] & x;
                long cnt = arr[2];

                long[] last = curr.get(curr.size() - 1);

                if (last[0] == g && last[1] == a) {
                    last[2] += cnt;
                } else {
                    curr.add(new long[]{g, a, cnt});
                }
            }

            for (long[] arr : curr) {
                if (arr[0] == arr[1]) {
                    ans += arr[2];
                }
            }

            prev = curr;
        }

        return ans;
    }

    private long gcd(long a, long b) {
        while (b != 0) {
            long temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }
}