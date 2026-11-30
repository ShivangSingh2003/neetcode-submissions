class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);
        List<Integer> curr = new ArrayList<>();
        List<List<Integer>> res = new ArrayList<>();
        combos(candidates, 0, target, curr, res);
        return res;
    }

    public void combos(int[] nums, int idx, int target, List<Integer> curr, List<List<Integer>> res){

        if(target == 0){
            List<Integer> temp = new ArrayList<>(curr);
            res.add(temp);
            return;
        }

        for(int i = idx; i < nums.length; i++){
            if(i > idx && nums[i] == nums[i-1])
                continue;
            if(nums[i] > target)
                break;
            curr.add(nums[i]);
            combos(nums, i+1, target-nums[i], curr, res);
            curr.remove(curr.size()-1);
        }
    }
}
