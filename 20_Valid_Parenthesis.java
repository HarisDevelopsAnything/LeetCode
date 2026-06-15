class Node {
    char val;
    Node left;
    Node(char val) {
        this.val = val;
        left = null;
    }
}
class StackADT {
    Node end;
    StackADT() {
        this.end = null;
    }
    void push(char nodeval){
        Node node = new Node(nodeval);
        node.left = this.end;
        this.end = node;
    }
    char top(){
        return end==null?'-':end.val;
    }
    void pop(){
        if(end == null) return;
        end = end.left;
    }

}
class Solution {
    char closing(char c){
        if (c=='(') return ')';
        if(c=='[') return ']';
        if(c=='{') return '}';
        return '+';
    }
    public boolean isValid(String s) {
        StackADT stack = new StackADT();
        for(int i=0;i<s.length();i++){
            if(s.charAt(i) == '(' || s.charAt(i) == '{' || s.charAt(i) == '['){
                stack.push(s.charAt(i));
            }
            if(s.charAt(i) == ')' || s.charAt(i) == '}' || s.charAt(i) == ']'){
                if(s.charAt(i) == closing(stack.top()))
                stack.pop();
                else return false;
            }
        }
        if(stack.top()=='-') return true;
        return false;
    }
}