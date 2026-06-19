class Solution {
    public boolean hasDuplicate(int[] nums) {
        int n = nums.length;

        HashSet<Integer> hashCache = new HashSet<>();
        for(int i=0;i<n;i++){
            if(hashCache.contains(nums[i]))
                return true;
            hashCache.add(nums[i]);
        }
        return false;
    }
}