class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        List<Integer>[] Bucket = new List[nums.length + 1];
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int n : nums) {
            map.put(n, map.getOrDefault(n, 0) + 1);
        }

        for (int key : map.keySet()) {
            int freq = map.get(key);
            if (Bucket[freq] == null) {
                Bucket[freq] = new ArrayList<>();
            }
            Bucket[freq].add(key);
        }

        int[] res = new int[k];
        int counter = 0;

        for (int i = Bucket.length - 1; i >= 1 && counter < k; i--) {
            if (Bucket[i] != null) {
                for (Integer integer : Bucket[i]) {
                    res[counter++] = integer;
                    if (counter == k) {
                        break;
                    }
                }
            }
        }
        return res;
    }
}
