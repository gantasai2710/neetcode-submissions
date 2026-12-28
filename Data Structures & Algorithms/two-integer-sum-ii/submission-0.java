class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int i = 0,j = numbers.length - 1;
        while(i < j){
            int sum = numbers[i] + numbers[j];
            if(target == sum) break;
            if(target > sum) i++;
            if(target < sum) j--;
        }
        return new int[]{i+1,j+1};
    }
}
