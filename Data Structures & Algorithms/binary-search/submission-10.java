class Solution {
    public int search(int[] nums, int target) {
        //int mid = (nums.length/2);
        int i=0, n = nums.length-1;
        int mid = i+(n-i)/2;
        while(i<=n){
             mid = i+(n-i)/2;
            if(nums[mid] == target)
                return mid;
            else if(nums[mid] > target){
                n = mid-1;
                //mid = (mid + i)  / 2;
                

            }else if(nums[mid] < target)
                {
                    i = mid+1;
                    //mid = (n+mid) / 2  ;
                    
                }

        }
     if(nums[mid] == target)
            return mid;
    return -1;
    }
}
