class Solution {
    public int splitArray(int[] nums, int k) {
        
        int low = 0;
        int high = 0;

        for(int i:nums){
            high+=i;

            if(low<i){
                low =i;
            }
        }

        while(low<high){
            int mid = low+(high-low)/2;

            if(findArr(mid, nums, k)){
                high = mid;
            }else{
                low = mid+1;
            }
        }

        return low;
    }


    public boolean findArr(int gap, int[] arr, int k){
        int sum = 0, d=1;

        for(int i:arr){
            sum+=i;
            if(sum>gap){
                d++;
                sum= i;
            }
        }

        return d<=k ? true : false;
    }
}
