class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        
        int n = piles.length;

        int low = 1;

        int high = 0;

        for(int i:piles){
            if(high<i){
                high = i;
            }
        } 

        while(low < high){
            int mid = low+(high-low)/2;

            if(findSpeed(mid,piles,h)){
                high = mid;
            }else{
                low = mid+1;
            }
        } 

        return low;      
    }

    public boolean findSpeed(int n, int[] arr, int h){

        int time = 0;

        for(int i:arr){
            time+=Math.ceil((double)i/n);
        }

        return time<=h ? true : false;
    }
}
