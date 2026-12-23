class Solution {
    int countFreq(int arr[], int target) {
        int first = findFirst(arr,target);
            if(first == -1){
                return 0;
            }
        int last = findLast(arr,target);
        int occur = last-first+1;
        return occur;
    }
    
    int findFirst(int[] nums, int target){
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
    
    int findLast(int[] nums, int target){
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


