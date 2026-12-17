class Solution {
    public String minWindow(String s, String t) {
        
        int n = s.length();

        int m = t.length();

        HashMap<Character, Integer> tmap = new HashMap<>();

        for(char ch:t.toCharArray()){
            tmap.put(ch,tmap.getOrDefault(ch,0)+1);
        }

        HashMap<Character, Integer> smap = new HashMap<>();

        int matched = 0;
        int minlen = Integer.MAX_VALUE;
        int left = 0;
        int start = 0;
        int tlen = tmap.size();

        for(int i=0;i<n;i++){
            char ch = s.charAt(i);

            smap.put(ch, smap.getOrDefault(ch,0)+1);

            if(tmap.containsKey(ch) && smap.get(ch).equals(tmap.get(ch))){
                matched++;
            }

            while(matched == tlen){
                if(i-left+1 < minlen){
                    minlen = i-left+1;
                    start = left;
                }

                char c = s.charAt(left);
                smap.put(c, smap.getOrDefault(c,0)-1);

                if(tmap.containsKey(c) && smap.get(c)<tmap.get(c)){
                    matched--;
                }
                left++;
            }
        }

        return minlen == Integer.MAX_VALUE ? "" : s.substring(start, start+minlen);
    }
}
