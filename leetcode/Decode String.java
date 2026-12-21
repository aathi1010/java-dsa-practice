class Solution {
    public String decodeString(String s) {
        
        Stack<Integer> stack = new Stack<>();

        Stack<StringBuilder> sbstack = new Stack<>();

        StringBuilder curr = new StringBuilder();

        int n = s.length();

        int k = 0;

        for(int i=0;i<n;i++){

            char c = s.charAt(i);

            if(Character.isDigit(c)){
                k = k*10+(c-'0');
            }else if(c=='['){
                stack.push(k);
                sbstack.push(curr);

                k = 0;
                curr = new StringBuilder();
            }else if(c == ']'){
                int d = stack.pop();
                StringBuilder v = sbstack.pop();

                for(int j=0;j<d;j++){
                    v.append(curr);
                }

                curr = v;
            }else{
                curr.append(c);
            }
        }

        return curr.toString();
    }
}
