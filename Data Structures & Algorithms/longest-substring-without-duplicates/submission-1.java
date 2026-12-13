class Solution {
    public int lengthOfLongestSubstring(String s) {
        Set <Character> st = new HashSet<>();
        int l =0;
        int ans = 0;

        for (int i =0; i< s.length(); i++){
            char c = s.charAt(i);
            while (st.contains(c)){
                st.remove(s.charAt(l++));
            }
            st.add(c);
            ans = Math.max(ans, st.size());
        }
       return ans;
    }
}