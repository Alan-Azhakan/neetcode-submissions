class Solution {
    public int[] twoSum(int[] nums, int target) {
        java.util.HashMap<Integer,Integer> map = new java.util.HashMap<>();
        int n=nums.length;
        for(int i=0;i<n;i++){
            int complement=target-nums[i];
            if(map.containsKey(complement)){
                return new int[]{map.get(complement),i};
            }map.put(nums[i],i);
        }return new int[]{};
    }
}
