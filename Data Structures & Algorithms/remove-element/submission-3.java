class Solution {
    // SLOW FAST APPROACH
    public int removeElement(int[] nums, int val) {
        int slow = 0; 
        for (int fast = 0; fast < nums.length; fast++) {
            if (nums[fast] != val) { //valid 
                //put that valid element at slow: 
                nums[slow] = nums[fast]; 
                slow++; 
            }
        }
        return slow; 
    }
}