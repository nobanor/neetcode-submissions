/*
Ideas:

- Create a frequency map? But how is it sorted?
- Can I use heap and store elements based on occurence? How do I add vs heapify?
- How to greedely pick which one to remove? Can I sort the list based on occurence? Remove least occurence first? 
*/

class Solution {
    public int findLeastNumOfUniqueInts(int[] arr, int k) {

        Map<Integer, Integer> freqMap = new HashMap<>();

        for(int num : arr) {
            freqMap.put(num, freqMap.getOrDefault(num, 0) + 1);
        }

        PriorityQueue<Integer> minHeap = new PriorityQueue<>((a,b) -> freqMap.get(a) - freqMap.get(b));

        for(int key : freqMap.keySet()) {
            minHeap.add(key);
        }

        while(k > 0) {
            int currNum = minHeap.poll();
            int currCount = freqMap.get(currNum);

            while(currCount > 0 && k > 0) {
                currCount--;
                k--;
            }

            freqMap.put(currNum, currCount);
        }

        
        //Only count values with counts greater than 0 
        int uniqueInts = 0;
        for(int key : freqMap.keySet()) {
            if(freqMap.get(key) > 0) {
                uniqueInts++;
            }
        }

        return uniqueInts;
    }


}
