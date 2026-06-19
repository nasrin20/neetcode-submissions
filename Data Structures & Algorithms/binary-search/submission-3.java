class Solution {
    public int search(int[] nums, int target) {
        int mid = (nums.length/2);
        int i=0, n = nums.length,j;
        if(nums[mid] == target)
            return mid;
        while(mid < n && mid > i){
            if(nums[mid] == target)
                return mid;
            else if(nums[mid] > target){
                n = mid;
                mid = (mid + i)  / 2;

            }else if(nums[mid] < target)
                {
                    i = mid;
                    mid = (n+mid) / 2 ;
                }
                System.out.println("miss->"+mid);
        }
    if(nums[mid] == target)
        return mid;
    return -1;
    }
}
