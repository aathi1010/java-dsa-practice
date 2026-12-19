class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        
        int n1 = nums1.length;
        int n2 = nums2.length;

        Stack<Integer> stack = new Stack<>();

        int[] nge = new int[n2];
        Arrays.fill(nge, -1);

        for (int i = n2 - 1; i >= 0; i--) {
            while (!stack.isEmpty() && nums2[i] >= stack.peek()) {
                stack.pop();
            }
            if (!stack.isEmpty()) {
                nge[i] = stack.peek();
            }
            stack.push(nums2[i]);
        }

        int[] arr = new int[n1];
        for (int i = 0; i < n1; i++) {
            for (int j = 0; j < n2; j++) {
                if (nums1[i] == nums2[j]) {
                    arr[i] = nge[j];
                    break;
                }
            }
        }

        return arr;
    }
}
