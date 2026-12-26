class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> indices = new HashMap<>();

        for(int i = 0 ; i < nums.length ; i++){
            int compliment = target - nums[i];
            if(indices.containsKey(compliment)){
                return new int[]{indices.get(compliment),i};
            }
            indices.put(nums[i] , i);
        }
        return new int[0];
    }
}
