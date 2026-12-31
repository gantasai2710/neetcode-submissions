class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Set<List<Integer>> res = new HashSet<>();
        Arrays.sort(nums);
        for(int i = 0;i < nums.length;i++){
            if(nums[i] > 0) break;
            if (i > 0 && nums[i] == nums[i - 1]) continue;
            int j = i + 1,k = nums.length -1;
            while(j < k){
                int sum = nums[j] + nums[k] + nums[i];
                if(sum == 0){
                    res.add(Arrays.asList(nums[i], nums[j], nums[k]));
                    j++;
                    k--;
                    while (j < k && nums[j] == nums[j - 1]) {
                        j++;
                    }
                }
                if(sum > 0){
                    k--;
                }
                if(sum < 0){
                    j++;
                }
            }
        }
        return new ArrayList(res);
    }
}
