class Solution {
    public int[] nextGreaterElements(int[] nums) {
        
        int n = nums.length;

        Stack<Integer> stack = new Stack<>();

        int[] arr = new int[n];

        Arrays.fill(arr,-1);

        for(int i=2*n-1;i>=0;i--){

            int curr = nums[i%n];
            while(!stack.isEmpty() && stack.peek() <= curr){
                stack.pop();
            }

            if(i<n && !stack.isEmpty()){
                arr[i] = stack.peek();
            }

            stack.push(curr);
        }
        return arr;
    }
}
