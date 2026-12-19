int n = prices.length;
Stack<Integer> stack = new Stack<>(); // Stores indices of days
int[] arr = new int[n];

for (int i = 0; i < n; i++) {
    int num = prices[i];

    // Pop all previous days with price <= today's price
    while (!stack.isEmpty() && prices[stack.peek()] <= num) {
        stack.pop();
    }

    // Distance from the previous greater day (or i + 1 if none exists)
    if (!stack.isEmpty()) {
        arr[i] = i - stack.peek();
    } else {
        arr[i] = i + 1;
    }

    stack.push(i);
}

return arr;




------------------------------------------------------------------------------

class StockSpanner {

    private Stack<Integer> stack;
    private List<Integer> prices;
    
    public StockSpanner() {
        
        stack = new Stack<>();
        prices = new ArrayList<>();
    }
    
    public int next(int price) {
        int n = prices.size();

        prices.add(price);

        while(!stack.isEmpty() && prices.get(stack.peek())<=price){
            stack.pop();
        }

        int span = stack.isEmpty() ? n+1 : n-stack.peek();
        stack.push(n);
        return span;
    }
}

/**
 * Your StockSpanner object will be instantiated and called as such:
 * StockSpanner obj = new StockSpanner();
 * int param_1 = obj.next(price);
 */
