class Solution {
    public boolean hasDuplicate(int[] nums) {
        int n = nums.length;

        List<Integer> hashCache = new ArrayList<Integer>();
        for(int i=0;i<n;i++){
            if(hashCache.contains(nums[i]))
                return true;
            hashCache.add(nums[i]);
        }
        return false;
    }
}