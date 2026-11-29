class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer , Integer> HMap = new HashMap<>();
        for(int i=0;i<nums.length;i++){
            int need = target - nums[i];
            if(HMap.containsKey(need)) return new int[]{HMap.get(need) , i};
            HMap.put(nums[i], i);
        }
        return new int[]{-1, -1};
    }
}