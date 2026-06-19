class Solution {
    public int[] twoSum(int[] nums, int target) {
        int j,k;
        int []op = new int[2];
        int t = target;
        HashMap<Integer, Integer> hMap = new HashMap<Integer, Integer>();
        for(int i=0;i<nums.length;i++){
            hMap.put(nums[i],i);
        }
        for(int i=0;i<nums.length;i++){
            int tar = t - nums[i];
            if(hMap.containsKey(tar) && hMap.get(tar)!=i){
                op[0] = i;
                op[1] = hMap.get(tar);
                  return op;
            }
            

        }
      return op;
    }
}
