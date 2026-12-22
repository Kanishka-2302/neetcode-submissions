class Solution {
    public int lengthOfLongestSubstring(String s) {
        int left = 0, maxlen = 0;
        Set<Character> seen = new HashSet<>();
        for(int right = 0; right < s.length(); right++){
                while(seen.contains(s.charAt(right))){
                    seen.remove(s.charAt(left));
                    left++;
                }
            seen.add(s.charAt(right));
            maxlen = Math.max(maxlen, right-left+1);
        }
        return maxlen;
    }
}
