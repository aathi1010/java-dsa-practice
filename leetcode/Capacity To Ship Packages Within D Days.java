class Solution {
    public int shipWithinDays(int[] weights, int days) {
        
        int n = weights.length;

        int low = 0;
        int high = 0;

        for(int i:weights){
            high+=i;
            if(low<i){
                low = i;
            }
        }

        while(low<high){
            int mid = low+(high-low)/2;

            if(findDays(mid,weights,days)){
                high = mid;
            }else{
                low = mid+1;
            }
        }

        return low;
    }

    public boolean findDays(int s, int[] arr, int days){
        int sum = 0;
        int d = 0;

        for(int i:arr){
            sum+=i;
            if(sum>s){
                sum = i;
                d++;
            }
        }
        d++;

        return d<=days ? true : false;
    }
}
