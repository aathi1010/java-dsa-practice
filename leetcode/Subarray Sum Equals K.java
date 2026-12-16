class Solution {
    public int subarraySum(int[] nums, int k) {
        int n = nums.length;

        int count = 0;

        // int r = 0;
        // int l = 0;

        int sum = 0;

        // if(k==0) return count;

        // while(r<n){
            
        //     sum+=nums[r];
        //     while(sum > k){
        //         sum-=nums[l];
        //         l++;
        //     }
        //     if(sum == k){
        //         count++;
        //     }
        //     r++;
        // }

        

        // for(int i=0;i<n;i++){
        //     int sum = 0;

        //     for(int j=i;j<n;j++){
        //         sum+=nums[j];
        //         if(sum == k){
        //             count++;
        //         }
        //     }
        // }

        HashMap<Integer,Integer> map = new HashMap<>();

        map.put(0,1);

        for(int val:nums){
            sum+=val;
            int needed = sum - k;

            if(map.containsKey(needed)){
                count+=map.get(needed);
            }

            map.put(sum, map.getOrDefault(sum,0)+1);
        }


        return count;
    }
}
