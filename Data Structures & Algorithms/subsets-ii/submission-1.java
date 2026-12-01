class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> lst = new ArrayList<>();
        subset(nums, 0, lst, ans);
        return ans;
    }

    public void subset(int[] nums, int idx, List<Integer> curr, List<List<Integer>> res){

        if(idx == nums.length){
            List<Integer> temp = new ArrayList<>(curr);
            res.add(temp);
            return;
        }

        curr.add(nums[idx]);
        subset(nums, idx+1, curr, res);
        curr.remove(curr.size()-1);
        while(idx < nums.length-1 && nums[idx] == nums[idx+1]){
            idx++;
        }    
        subset(nums, idx+1, curr, res);
    }
}
