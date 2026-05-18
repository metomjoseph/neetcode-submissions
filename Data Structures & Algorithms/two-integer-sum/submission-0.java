class Solution {
    public int[] twoSum(int[] nums, int target) {
        int[] result = new int[2];
        Map<Integer, Integer> intMap = new HashMap<>();
        for(int i = 0; i < nums.length; i++){
            if (intMap.containsKey(target - nums[i])) {
                result[0] = intMap.get(target - nums[i]);
                result[1] = i;
                break;
            } else {
                intMap.put(nums[i], i);
            }
        } 
        return result;    
    }
}
