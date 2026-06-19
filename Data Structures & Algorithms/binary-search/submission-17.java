class Solution {
    public int search(int[] nums, int target) {
        
        int i=0, n = nums.length-1;
        
        while(i<=n){
            int mid = (i+n)/2;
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
      if(nums.length>i && nums[i] == target)
                return i;
    return -1;
    }
}
