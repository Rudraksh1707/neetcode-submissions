class Solution {
    public int[] twoSum(int[] nums, int target) {
        
        Map<Integer,Integer> map = new HashMap<>();

        for(int i = 0; i < nums.length;i++ ){
            int dhundho = target - nums[i];
            if(map.containsKey(dhundho)){
                return new int [] {map.get(dhundho) , i};
            
            }
          map.put(nums[i], i);
        }
        return null;
            
        
    }
}
