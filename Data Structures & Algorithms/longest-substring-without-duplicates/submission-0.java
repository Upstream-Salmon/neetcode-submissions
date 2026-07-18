class Solution {
    public int lengthOfLongestSubstring(String s) {
        int[] winCount = new int[128];
        int left = 0, maxWin = 0;
        for(int right = 0; right < s.length(); right++){
            char rightChar = s.charAt(right);
            while(winCount[rightChar] > 0){
                char leftChar = s.charAt(left);
                winCount[leftChar]--;
                left++;
            }
            winCount[rightChar]++;
            maxWin = Math.max(maxWin, right - left + 1);
        }
        return maxWin;
    }
}
