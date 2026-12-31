 class Solution {
    public int majorityElement(int[] nums) {
        java.util.HashMap<Integer, Integer> maps = new java.util.HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            maps.put(nums[i], maps.getOrDefault(nums[i], 0) + 1);
            if (maps.get(nums[i]) > nums.length / 2) {
                return nums[i];
            }
        }
        return 0;
    }
}