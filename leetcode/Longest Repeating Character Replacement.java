class Solution {
    public int characterReplacement(String s, int k) {
        
        int n = s.length();
        int left = 0;
        int maxleft = 0;
        int maxlen = 0;
        int[] freq = new int[26];

        for(int i=0;i<n;i++){

            char ch = s.charAt(i);

            freq[ch-'A']++;

            maxleft = Math.max(maxleft, freq[ch-'A']);

            while((i-left+1)-maxleft > k){
                char lch = s.charAt(left);
                freq[lch-'A']--;
                left++;
            }

            maxlen = Math.max(maxlen, i-left+1);

        }

        return maxlen;
    }
}
