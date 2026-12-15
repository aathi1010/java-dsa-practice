class Solution {
    public int removeDuplicates(int[] nums) {
        int n = nums.length; 

        if(n<=2) return n;

        int i = 2;
        int j = 2;

        while(i!=n){
            if(nums[i] == nums[j-2]){
                i++;
            }else{
                int temp = nums[i];
                nums[i] = nums[j];
                nums[j] = temp;
                i++;
                j++;
            }
        }

        return j;
    }
}
