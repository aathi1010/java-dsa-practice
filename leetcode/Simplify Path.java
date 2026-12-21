class Solution {
    public String simplifyPath(String path) {
        String[] paths = path.split("/+");

        int n = paths.length;

        Stack<String> stack = new Stack<>();


        for(int i=0;i<n;i++){
            String ch = paths[i];

            if(ch.equals("") || ch.equals(".")){
                continue;
            }else if(ch.equals("..")){
                if(!stack.isEmpty()){
                    stack.pop();
                }
            }else{
                stack.push("/"+ch);
            }
        }

        if(stack.isEmpty()){
            return "/";
        }

        int k = stack.size();

        String[] arr = new String[k];

        for(int i=k-1;i>=0;i--){
            arr[i] = stack.pop();
        }

        return String.join("",arr);
    }
}
