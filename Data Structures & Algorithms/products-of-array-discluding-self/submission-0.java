class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] pre_pro = new int[nums.length];
        int pro = 1;
        for(int i = 0;i < nums.length;i++){
            int temp = nums[i];
            pre_pro[i] = pro;
            pro *= temp;
        }
        pro = 1;
        for(int i = nums.length - 1;i >= 0;i--){
            int temp = nums[i];
            pre_pro[i] *= pro;
            pro *= temp;
        }
        return pre_pro;
    }
}  
