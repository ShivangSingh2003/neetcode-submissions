class Solution {
    public List<List<String>> partition(String s) {
        List<List<String>> ans = new ArrayList<>();
        List<String> curr = new ArrayList<>();
        helper(s, 0, 0, curr, ans);
        return ans;
    }

    public void helper(String s, int start, int i, List<String> curr, List<List<String>> ans) {

        if(i == s.length()){
            ans.add(new ArrayList(curr));
            return;
        }
        if(isPalindrome(s, start, i)){
            curr.add(s.substring(start, i+1));
            helper(s, i+1, i+1, curr, ans);
            curr.remove(curr.size()-1);
        }
        if(i < s.length()-1)
            helper(s, start, i+1, curr, ans);
    }

    public boolean isPalindrome(String str, int s, int e){
        while(s<=e){
            if(str.charAt(s) == str.charAt(e)){
                s++;
                e--;
            }
            else
                return false;
        }

        return true;
    }
}
