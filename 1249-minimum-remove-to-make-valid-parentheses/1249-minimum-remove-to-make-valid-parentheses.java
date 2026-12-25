class Solution {
    public String minRemoveToMakeValid(String s) {
        int n = s.length();
        boolean[] invalid = new boolean[n];
        Stack<Integer> st = new Stack<>();
        for(int i=0;i<n;i++){
            char c = s.charAt(i);
            if(c=='('){
                st.push(i);
            }
            else if(c==')'){
                if(st.isEmpty()){
                    invalid[i]=true;
                }
                else{
                    st.pop();
                }
            }
        }

        while(!st.isEmpty()){
            invalid[st.pop()]=true;
        }

        StringBuilder sb = new StringBuilder();
        for(int i=0;i<n;i++){
            if(!invalid[i]){
                sb.append(s.charAt(i));
            }
        }
        return sb.toString();
    }
}