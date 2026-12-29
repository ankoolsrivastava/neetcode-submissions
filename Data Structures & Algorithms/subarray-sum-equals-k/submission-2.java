class Solution {
    public int subarraySum(int[] nums, int k) {
        int n = nums.length;
        int prefixSum = 0;
        int count = 0;
        HashMap<Integer, Integer> map = new HashMap<>();

        map.put(0, 1);

        for (int j = 0; j < n; j++) {
            prefixSum += nums[j];
            int target = prefixSum - k;
            if (map.containsKey(target)) {
                int freq = map.get(target);
                count += freq;
            }
            map.put(prefixSum, map.getOrDefault(prefixSum, 0) + 1);
        }

        return count;
    }
}