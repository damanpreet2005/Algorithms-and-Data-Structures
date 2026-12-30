class Solution {
    public int lengthOfLongestSubstring(String s) {
        Set<Character> set = new HashSet<>();
        int left = 0; 
        int right = 0;
        int n = s.length();
        int count = 0;
        int max = count;

        while (left <= right && right < n) {
            if (set.contains(s.charAt(right))) {
                set.remove(s.charAt(left));
                left++;
                count--;
            }else{
                set.add(s.charAt(right));
                right++;
                count++;
            }
            max = Math.max(max, count);
        }
        return max;
    }
}