class Solution {
    public int findMirrorException(int[] nums) {
        Set<Integer> set = new HashSet<>();

        for (int num : nums) {
            set.add(num);
        }

        for (int num : nums) {
            int x = num;
            int rev = 0;

            while (x > 0) {
                rev = rev * 10 + x % 10;
                x /= 10;
            }

            if (!set.contains(rev)) {
                return num;
            }
        }

        return -1;
    }
}