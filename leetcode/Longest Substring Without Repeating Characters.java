class Solution {
    public int lengthOfLongestSubstring(String s) {
        
        int n = s.length();

        HashSet<Character> set = new HashSet<>();
        int count = 0;
        int l = 0;
        int maxlen = 0;

        for(int i=0;i<n;i++){
            char ch = s.charAt(i);

            while(set.contains(ch)){
                set.remove(s.charAt(l));
                l++;
            }

            set.add(ch);
            maxlen = Math.max(maxlen,i-l+1);
            
        }
         return maxlen;
    }
}
