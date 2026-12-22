class Solution {
    public int[] searchRange(int[] nums, int target) {

        int first = findFirst(nums,target);
        if(first == -1){
            return new int[] {-1,-1};
        }
        int last = findLast(nums,target);
        return new int[]{first,last};
        
    }

    public int findFirst(int[] nums, int target){
        int n = nums.length;

        int l = 0, r = n-1, indx = -1;

        while(l<=r){
            int mid = l+(r-l)/2;

            if(nums[mid] == target){
                indx = mid;
                r = mid-1;
            }else if(target>nums[mid]){
                l = mid + 1;
            }else{
                r = mid - 1;
            }
        }

        return indx;
    }

    public int findLast(int[] nums, int target){
        int n = nums.length;

        int l = 0, r = n-1, indx = -1;

        while(l<=r){
            int mid = l+(r-l)/2;

            if(nums[mid] == target){
                indx = mid;
                l = mid+1;
            }else if(target>nums[mid]){
                l = mid + 1;
            }else{
                r = mid - 1;
            }
        }

        return indx;
    }
}
