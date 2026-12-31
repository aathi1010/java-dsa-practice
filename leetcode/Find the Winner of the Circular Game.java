class Solution {
    public int findTheWinner(int n, int k) {
        Deque<Integer> queue = new ArrayDeque<>();
        for(int i=1;i<=n;i++){
            queue.offerLast(i);
        }

        while(queue.size()>1){
            int count = 0;
            while(count<k-1){
                queue.offer(queue.poll());
                count++;
            }
            queue.poll();
        }

        return queue.peek();

    }
}
