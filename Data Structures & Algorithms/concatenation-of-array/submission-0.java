class Solution {
    public int[] getConcatenation(int[] nums) {
        // first create double length arr: 
        int[] ans = new int[2*nums.length]; 
        for (int i = 0; i < nums.length; i++) {
            // copy over into two positions: 
            ans[i] = nums[i]; 
            ans[i + nums.length] = nums[i]; 
        }
        return ans; 
    }
}