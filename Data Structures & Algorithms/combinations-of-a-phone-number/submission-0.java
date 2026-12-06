class Solution {
    public List<String> letterCombinations(String digits) {
        if(digits.isEmpty())
            return new ArrayList<>();
        List<String> chars = new ArrayList<>();
        chars.add("");
        chars.add("");
        chars.add("abc");
        chars.add("def");
        chars.add("ghi");
        chars.add("jkl");
        chars.add("mno");
        chars.add("pqrs");
        chars.add("tuv");
        chars.add("wxyz");
        List<String> ans = new ArrayList<>();
        List<String> usable = new ArrayList<>();
        for(int i = 0; i < digits.length(); i++){
            usable.add(chars.get(Integer.valueOf(digits.charAt(i)-'0')));
        }
        helper(usable, 0, "", ans);
        return ans;
    }

    public void helper(List<String> chars, int idx, String curr, List<String> res){
        if(curr.length() == chars.size()){
            res.add(curr);
            return;
        }
        String str = chars.get(idx);
        for(int i = 0; i < str.length(); i++){
            curr += str.charAt(i);
            helper(chars, idx+1, curr, res);
            curr = curr.substring(0,curr.length()-1);
        }
    }
}
