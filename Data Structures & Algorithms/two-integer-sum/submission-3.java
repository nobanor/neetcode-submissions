class Solution {
    public int[] twoSum(int[] nums, int target) {
        
        Map<Integer, Integer> numToIndexMap = new HashMap<>();
        int[] result = new int[2];
        
        for(int i = 0; i < nums.length; i++) {
            int diff = target - nums[i];

            if(numToIndexMap.containsKey(diff)) {
                result[0] = numToIndexMap.get(diff);
                result[1] = i;
                break;
            }

            numToIndexMap.put(nums[i], i);
        }

        return result;
    }
}
