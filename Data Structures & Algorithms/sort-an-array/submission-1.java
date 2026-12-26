class Solution {
    public int[] sortArray(int[] nums) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int min = nums[0];
        int max = nums[0];

        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
            if (num < min) min = num;
            if (num > max) max = num;
        }

        int i = 0;
        for (int n = min; n <= max; n++) {
            int count = map.getOrDefault(n, 0);
            while (count > 0) {
                nums[i++] = n;
                count--;
            }
        }

        return nums;
    }
}
