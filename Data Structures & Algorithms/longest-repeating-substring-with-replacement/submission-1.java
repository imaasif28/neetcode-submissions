class Solution {
    public int characterReplacement(String s, int k) {
        
        int[] occ = new int[26];
        int l =0; 
        int ans=0;
        int max=0;
        
        for(int r=0; r<s.length(); r++){ 
           max = Math.max(max,  ++occ[s.charAt(r) - 'A']); 
           if(r-l+1 - max > k){
            occ[s.charAt(l)-'A']--;
            l++;
           }

           ans = Math.max(ans, r-l +1);

        }
        return ans;

    }
}
