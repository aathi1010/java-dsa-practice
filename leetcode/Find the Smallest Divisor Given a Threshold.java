class Solution {
    public int smallestDivisor(int[] nums, int threshold) {
        
        int low = 1;
        int high = 0;

        for(int i:nums){
            if(high<i){
                high = i;
            }
        }

        while(low<high){
            int mid = low+(high-low)/2;

            if(findSmall(mid,nums,threshold)){
                high = mid;
            }else{
                low = mid + 1;
            }
        }

        return low;
    }

    public boolean findSmall(int div, int[] arr, int thrs){
        int sum = 0;
        for(int i:arr){
            sum+=Math.ceil((double)i/div);
        }

        return sum<=thrs ? true : false;
    }
}
