class Solution {
    public int[] topKFrequent(int[] nums, int k) {

        int[] result = new int[k];
        Map<Integer, Integer> freqMap = new HashMap<>();

        for(int num : nums) {
            freqMap.put(num, freqMap.getOrDefault(num, 0) + 1);
        }

        List<List<Integer>> buckets = new ArrayList<>();

        for(int i = 0; i <= nums.length; i++) {
            buckets.add(new ArrayList<>());
        }

        for(int key : freqMap.keySet()) {
            int freq = freqMap.get(key);
            buckets.get(freq).add(key);
        }    

        int index = 0;

        for(int frequency = buckets.size() - 1; frequency >= 0 && index < k; frequency--) {

            for(int num : buckets.get(frequency)) {
                result[index] = num;
                index++;
            }
        }
        return result;
    }
}
