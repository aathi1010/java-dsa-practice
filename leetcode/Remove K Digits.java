class Solution {
    public String removeKdigits(String num, int k) {
        Stack<Character> stack = new Stack<>();

        StringBuilder sb = new StringBuilder();
        int n = num.length();

        for(int i=0;i<n;i++){
            char curr = num.charAt(i);
            while(!stack.isEmpty() && stack.peek()>curr && k>0){
                k--;
                stack.pop();
            }

            stack.push(curr);
        }

        while(k>0 && !stack.isEmpty()){
            stack.pop();
            k--;
        }

        while(!stack.isEmpty()){
            sb.append(stack.pop());
        }

        sb.reverse();

        while(sb.length()>1 && sb.charAt(0) == '0'){
            sb.deleteCharAt(0);
        }

        if(sb.length() == 0) return "0";

        return sb.toString();
    }
}
