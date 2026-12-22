class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> freqMap = new HashMap<>();
        for(int i = 0; i < nums.length; i++){
            if(freqMap.getOrDefault(target - nums[i], -1) != -1) return new int[] {freqMap.get(target - nums[i]), i};
            freqMap.put(nums[i], i);
        }
        return new int[] {-1, -1};
    }
}
