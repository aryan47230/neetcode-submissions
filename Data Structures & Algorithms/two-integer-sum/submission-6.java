class Solution {
    public int[] twoSum(int[] nums, int target) {
        int[] ans = new int[2]; 
        Map<Integer, Integer> hash = new HashMap<>(); 
        for (int i = 0; i < nums.length; i++) {
            int diff = target - nums[i]; 
            if (hash.containsKey(diff)) {
                ans[0] = hash.get(diff);
                ans[1] = i;  
            }
            hash.put(nums[i], i); 
        }
        return ans;
    }
}
