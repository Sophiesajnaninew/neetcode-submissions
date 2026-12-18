class Solution {
    public int[] replaceElements(int[] arr) {
        int max = -1; 
        for (int i = arr.length - 1; i >= 0; i--) {
            if (arr[i] > max) {
                int temp = arr[i]; // 2
                arr[i] = max; 
                max = temp; // max = 2
            }
            else {
                arr[i] = max; 
            }
        }
        return arr; 
    }
}