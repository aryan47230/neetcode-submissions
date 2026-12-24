class Solution {
    public boolean hasDuplicate(int[] nums) {
        int n = nums.length;
        if (n <= 1) return false;

        int size = 1;
        while (size < (n << 1)) size <<= 1;
        int mask = size - 1;

        int[] table = new int[size];
        boolean seenZero = false;

        for (int num : nums) {
            if (num == 0) {
                if (seenZero) return true;
                seenZero = true;
                continue;
            }

            int idx = (num * 0x9E3779B9) & mask; // better bit mixing than raw num
            while (table[idx] != 0) {
                if (table[idx] == num) {
                    return true;
                }
                idx = (idx + 1) & mask;
            }
            table[idx] = num;
        }
        return false;
    }
}
