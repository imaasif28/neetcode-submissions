class Solution {
    public int evalRPN(String[] token) {
    
    ArrayDeque<Integer> stack = new ArrayDeque<Integer>();
       
    for(int i = 0 ; i<token.length; i++){
        switch(token[i]){
            case "+" :{
                int a = stack.pop(); int b =stack.pop();
                stack.push(a + b);
                break;
                }
            case "-" :  {int a = stack.pop(); int b =stack.pop();
                stack.push(b - a);
                break;}
            case "*" : { int a = stack.pop(); int b =stack.pop();
                stack.push(a * b);
                break;}
            case "/" : { int a = stack.pop(); int b =stack.pop();
                stack.push(b / a);
                break;}
            default : stack.push(Integer.parseInt(token[i]));
            }
        }
        return stack.peek();
    }
}
