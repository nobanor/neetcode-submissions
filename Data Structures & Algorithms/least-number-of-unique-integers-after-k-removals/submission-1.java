class Solution {
    public int findLeastNumOfUniqueInts(int[] arr, int k) {

        Map<Integer, Integer> freqMap = new HashMap<>();

        for(int num : arr) {
            freqMap.put(num, freqMap.getOrDefault(num, 0) + 1);
        }

        List<Integer> frequencies = new ArrayList<>(freqMap.values());

        Collections.sort(frequencies);

        int remaining = frequencies.size();

        for(int freq : frequencies) {
            if(freq > k) break;
            k -= freq;
            remaining--;
        }

        return remaining;
    }
}
