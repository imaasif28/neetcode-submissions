class Solution {
    public Map<Character, Character> mp = new HashMap<>();
    public boolean isMatching(Character openBracket, Character closeBracket){
        return mp.get(openBracket) == closeBracket;
    }
    public boolean isOpenBracket(Character c){
        return (c == '[' || c == '{' || c == '(');
    }
    public boolean isValid(String s) {
        mp.put('[', ']');
        mp.put('(', ')');
        mp.put('{', '}');
        Stack<Character> st = new Stack<>();
        for(Character c: s.toCharArray()){
            if(isOpenBracket(c)){
                st.push(c);
            } else {
                if(!st.isEmpty() && isMatching(st.peek(), c)){
                    st.pop();
                } else {
                    return false;
                }
            }
        }
        return st.isEmpty();
        
    }
}
