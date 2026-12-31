class MyCircularQueue {

    private int[] arr;
    private int front;
    private int rear;
    private int size;
    private int cap;

    public MyCircularQueue(int k) {
        
        arr = new int[k];
        front = 0;
        rear = -1;
        size = 0;
        cap = k;

    }
    
    public boolean enQueue(int value) {
        
        if(size == cap)
            return false;
        rear = (rear+1) % cap;
        arr[rear] = value;
        size++; 
        return true;   
    }
    
    public boolean deQueue() {
        
        if(size == 0)
            return false;
        front = (front+1) % cap;
        size--; 
        return true;   
    }
    
    public int Front() {
        if(size == 0){
            return -1;
        }
        return arr[front];
    }
    
    public int Rear() {
        if(size == 0){
            return -1;
        }
        return arr[rear];
    }
    
    public boolean isEmpty() {
        if(size == 0)
            return true;
        return false;    
    }
    
    public boolean isFull() {
        if(size == cap)
            return true;
        return false; 
    }
}

/**
 * Your MyCircularQueue object will be instantiated and called as such:
 * MyCircularQueue obj = new MyCircularQueue(k);
 * boolean param_1 = obj.enQueue(value);
 * boolean param_2 = obj.deQueue();
 * int param_3 = obj.Front();
 * int param_4 = obj.Rear();
 * boolean param_5 = obj.isEmpty();
 * boolean param_6 = obj.isFull();
 */
