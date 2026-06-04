class Solution {
    public boolean hasDuplicate(int[] nums) {
        if(nums == null || nums.length <= 1){
            return false;
        }
        java.util.Arrays.sort(nums);
        int count = nums[0];
        for( int i = 1; i < nums.length; i++){
            if(count == nums[i]){
                return true;
            }
            count = nums[i];
        }
        return false;
    }
}