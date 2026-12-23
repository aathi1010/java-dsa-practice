class Solution {
    public int findFloor(int[] arr, int x) {
        // code here
        int n = arr.length;
        
        int r = n-1, l=0, ans = -1;
        
        while(l<=r){
            int mid = l+(r-l)/2;
            
            if(arr[mid]<=x){
                ans = mid;
                l=mid+1;
            }else{
                r = mid-1;
            }
        }
        
        return ans;
    }
}
