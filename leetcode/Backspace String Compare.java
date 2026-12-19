class Solution {
    public boolean backspaceCompare(String s, String t) {
        int n1 = s.length();
        int n2 = t.length();

        Stack<Character> stack1 = new Stack<>();
        Stack<Character> stack2 = new Stack<>();

        StringBuilder sb1 = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();

        for(int i=0;i<n1;i++){
            char ch1 = s.charAt(i);
            if (ch1 == '#') {
                if (!stack1.isEmpty()) {
                    stack1.pop();
                }
            } else {
                stack1.push(ch1);
            }
        }

        for(int i=0;i<n2;i++){
            char ch2 = t.charAt(i);
            if (ch2 == '#') {
                if (!stack2.isEmpty()) {
                    stack2.pop();
                }
            } else {
                stack2.push(ch2);
            }
        }   
        while(!stack1.isEmpty()){
            sb1.append(stack1.pop());
        }

        while(!stack2.isEmpty()){
            sb2.append(stack2.pop());
        }

        sb1.reverse();
        sb2.reverse();

        if(sb1.toString().equals(sb2.toString())){
            return true;
        }
        return false;
    }
}
