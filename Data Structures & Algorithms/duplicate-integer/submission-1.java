class Solution {
    public boolean hasDuplicate(int[] nums) {
        int n = nums.length;
        if (n <= 1) return false;

        // Power-of-2 capacity >= 2 * n for low collision rate & fast bitmasking
        int size = 1;
        while (size < (n << 1)) size <<= 1;
        int mask = size - 1;

        int[] table = new int[size];
        boolean[] occupied = new boolean[size];

        for (int num : nums) {
            int idx = num & mask;
            while (occupied[idx]) {
                if (table[idx] == num) {
                    return true;
                }
                idx = (idx + 1) & mask;
            }
            occupied[idx] = true;
            table[idx] = num;
        }
        return false;
    }
}
