class Solution {
    public int aggressiveCows(int[] arr, int k) {
        // code here
        
        int n = arr.length;
        
        int low = 1;
        
        Arrays.sort(arr);
        
        int high = arr[n-1] - arr[0];
        
        int ans =0;
        
        while(low<=high){
            int mid = low+(high-low)/2;
            
            if(findCows(mid,arr,k)){
                ans = mid;
                low = mid+1;
            }else{
                high = mid-1;
            }
        }
        
        return ans;
    }
    
    public boolean findCows(int n, int[] arr, int k){
        
        int c=1;
        int prev = arr[0];
        
        for(int i=0;i<arr.length;i++){
            if(arr[i]-prev >= n){
                c++;
                prev = arr[i];
            }
        }
        
        return c>=k ? true:false;
    }
}
