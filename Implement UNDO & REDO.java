class Solution {
    private StringBuilder sb = new StringBuilder();
    private Stack<Character> st = new Stack<Character>();
    public void append(char x) {
        sb.append(x);
    }

    public void undo() {
        st.push(sb.charAt(sb.length() - 1));
        sb.deleteCharAt(sb.length() - 1);
    }

    public void redo() {
        sb.append(st.pop());
    }

    public String read() {
        return sb.toString();
    }
}
