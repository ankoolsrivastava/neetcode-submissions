class Solution {
    public int subarraySum(int[] nums, int k) {
        int n = nums.length;
        int[] prefixSum = new int[n];
        int count = 0;
        prefixSum[0] = nums[0];
        for (int i = 1; i < n; i++) {
            prefixSum[i] = prefixSum[i - 1] + nums[i];
        }
        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(0, 1);
        for (int j = 0; j < n; j++) {
            int target=prefixSum[j] - k;
            if (map.containsKey(target)) {
                int freq = map.get(target);
                count += freq;
            }
             map.put(prefixSum[j], map.getOrDefault(prefixSum[j], 0) + 1);
        }

        return count;
    }
}