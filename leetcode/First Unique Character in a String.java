class Solution {
    public int firstUniqChar(String s) {
        int[] fre = new int[26];
        Queue<int[]> queue = new ArrayDeque<>();

        for(int i=0;i<s.length();i++){
            char c = s.charAt(i);
            fre[c-'a']++;
            queue.offer(new int[]{c,i});

            while(!queue.isEmpty() && fre[queue.peek()[0]-'a']>1){
                queue.poll();
            }
        }

        return queue.isEmpty() ? -1 : queue.peek()[1];
    }
}
