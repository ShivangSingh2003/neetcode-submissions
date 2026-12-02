class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> ans = new ArrayList<>();
        String str = new String();
        helper(n, 0, 0, str, ans);
        return ans;
    }

    public void helper(int n, int o, int c, String curr, List<String> res){
        if(o == c && o == n){
            res.add(curr);
            return;
        }

        if(c > o)
            return;
        if(o > n)
            return;
        helper(n, o+1, c, curr + "(", res);
        helper(n, o, c+1, curr + ")", res);
    }
}
