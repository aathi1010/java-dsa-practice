class Solution {
    public int maxDistance(int[] position, int m) {
        
        int n = position.length;

        Arrays.sort(position);

        int max = position[n-1];
        int min = position[0];

        int low = 1;
        int high = max - min;
        int ans = 0;

        while(low<=high){
            int mid = low+(high-low)/2;

            if(findForce(mid,position,m)){
                ans = mid;
                low = mid + 1;
            }else{
                high = mid - 1;
            }
        }

        return ans;
    }

    public boolean findForce(int gap, int[] arr, int m){
        int ball = 1;
        int prev = arr[0];

        for(int i=0;i<arr.length;i++){
            if(arr[i]-prev >= gap){
                ball++;
                prev = arr[i];
            }
        }
        return ball>=m ? true : false;
    }
}
