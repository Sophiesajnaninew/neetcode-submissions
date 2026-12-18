class Solution {
    public int removeElement(int[] nums, int val) {
        int right = nums.length - 1; // points to this index
        int left = 0; 
        while (left <= right) {
            if (nums[left] == val) {
                // replace: 
                nums[left] = nums[right]; 
                right--; 
            }
            else {
                left++; 
            }
        }
        return left; 
        
    }
}