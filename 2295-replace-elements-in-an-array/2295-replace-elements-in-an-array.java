class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer, Integer> map = new HashMap<>();

        // Store each number with its index
        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], i);
        }

        // Perform all operations
        for (int[] op : operations) {
            int oldVal = op[0];
            int newVal = op[1];

            // Get index of the old value
            int index = map.get(oldVal);

            // Update the array
            nums[index] = newVal;

            // Update the HashMap
            map.remove(oldVal);
            map.put(newVal, index);
        }

        return nums;
    }
}