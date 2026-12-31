class Solution {
    public int timeRequiredToBuy(int[] tickets, int k) {

        Deque<Integer> queue = new ArrayDeque<>();
        for(int i=0;i<tickets.length;i++){
            queue.offerLast(i);
        }

        int t = 0;

        while(!queue.isEmpty()){
            int p = queue.pollFirst();
            tickets[p]--;
            t++;

            if(p==k && tickets[p] == 0){
                return t;
            } 

            if(tickets[p]>0){
                queue.offerLast(p);
            }
        }
        return t;
        
    }
}
