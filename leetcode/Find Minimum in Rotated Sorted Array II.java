class Solution {
    public int findMin(int[] nums) {
        
        int n = nums.length;

        int l=0,r=n-1;

        while(l<r){
            int mid = l+(r-l)/2;

            // if(nums[l] == nums[mid] && nums[mid] == nums[r]){
            //     l++;
            //     r--;
            //     continue;
            // }

            // if(nums[mid]>nums[r]){
            //     l = mid+1;
            // }else{
            //     r = mid;
            // }

            if(nums[mid]>nums[r]){
                l = mid+1;
            }else if(nums[mid]<nums[r]){
                r=mid;
            }else{
                r--;
            }
        }

        return nums[l];
    }
}
