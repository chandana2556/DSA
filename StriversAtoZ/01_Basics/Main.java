class Solution {
    public int LinearSearch(int[] nums, int target) {
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == target) {
                return i;
            }
        }
        return -1;
    }
}

public class Main {
    public static void main(String[] args) {
        int[] nums = {3, 6, 1, 2, 5};
        int target = 2;

        Solution solution = new Solution();
        int answer = solution.LinearSearch(nums, target);

        if (answer != -1) {
            System.out.println("Index of " + nums[answer] + " : " + answer);
        } else {
            System.out.println("Element not found");
        }
    }
}