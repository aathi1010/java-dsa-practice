class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        int n = asteroids.length;

        Stack<Integer> stack = new Stack<>();

        ArrayList<Integer> list = new ArrayList<>();

        for(int i=0;i<n;i++){

            if(asteroids[i]>0){
                stack.push(asteroids[i]);
                continue;
            }else{
                if(stack.isEmpty() || stack.peek()<0){
                    stack.push(asteroids[i]);
                    continue;
                }else{
                    while(!stack.isEmpty() && stack.peek()>0 && stack.peek()<-asteroids[i]){
                        stack.pop();
                    }

                    if(!stack.isEmpty() && stack.peek() == -asteroids[i]){
                        stack.pop();
                        continue;
                    }

                    if(stack.isEmpty() || stack.peek()<0){
                        stack.push(asteroids[i]);
                    }
                }
            }
        }
        if(stack.isEmpty()){
            return new int[]{};
        }else{
            while(!stack.isEmpty()){
                list.add(stack.pop());
            }
            
        }

        int k = list.size();
        Collections.reverse(list);
        int[] arr = new int[k];

        for(int i=0;i<k;i++){
            arr[i] = list.get(i);
        }

        return arr;
    }
}
