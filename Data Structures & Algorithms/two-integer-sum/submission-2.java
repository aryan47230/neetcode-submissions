class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> hash = new HashMap<>((int) (nums.length / 0.75) + 1);

        for (int i = 0; i < nums.length; i++) {
            Integer idx = hash.get(target - nums[i]);
            if (idx != null) {
                return new int[] { idx, i };
            }
            hash.put(nums[i], i);
        }

        return new int[0];
    }
}
