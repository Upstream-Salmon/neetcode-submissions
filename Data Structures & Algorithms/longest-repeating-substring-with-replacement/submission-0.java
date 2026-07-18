class Solution {
    public int characterReplacement(String s, int k) {
        if (s == null || s.isEmpty()){
            return 0;
        }
        int left = 0, maxLen = Integer.MIN_VALUE, maxFreq = 0;
        int[] winCount = new int[26];
        for(int right = 0; right < s.length(); right++){
            winCount[s.charAt(right) - 'A']++;
            maxFreq = Math.max(maxFreq, winCount[s.charAt(right) - 'A']);
            while(maxFreq + k < right - left + 1){
                winCount[s.charAt(left) - 'A']--;
                left++;
            }
            maxLen = Math.max(maxLen, right - left + 1);
        }
        return maxLen;
    }
}
