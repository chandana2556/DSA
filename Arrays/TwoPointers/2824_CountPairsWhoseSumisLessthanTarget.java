
/*
Problem:2824 Count Pairs Whose Sum Is Less Than Target

Description:
Given a 0-indexed integer array nums and an integer target,
return the number of pairs (i, j) where i < j and
nums[i] + nums[j] < target.

Example:
Input: nums = [-1, 1, 2, 3, 1], target = 2
Output: 3

==================================================
Approach 1: Brute Force (Nested Loops)
==================================================

Explanation:
1. Use two nested loops to check all possible pairs.
2. The outer loop selects the first element.
3. The inner loop selects the second element after it.
4. If their sum is less than target, increment count.
5. Return the total count.

Code:

class Solution {
    public int countPairs(List<Integer> nums, int target) {
        int count = 0;

        for (int i = 0; i < nums.size(); i++) {
            for (int j = i + 1; j < nums.size(); j++) {
                if (nums.get(i) + nums.get(j) < target) {
                    count++;
                }
            }
        }

        return count;
    }
}

Time Complexity: O(n^2)
Space Complexity: O(1)


==================================================
Approach 2: Sorting + Two Pointers
==================================================

Explanation:
1. Sort the array in ascending order.
2. Initialize left = 0 and right = n-1.
3. If nums[left] + nums[right] < target,
   all pairs between left and right are valid.
   So, add (right - left) to count and move left.
4. Otherwise, move right towards left.
5. Continue until left >= right.
6. Return count.

Code:

class Solution {
    public int countPairs(List<Integer> nums, int target) {
        Collections.sort(nums);

        int left = 0;
        int right = nums.size() - 1;
        int count = 0;

        while (left < right) {
            if (nums.get(left) + nums.get(right) < target) {
                count += right - left;
                left++;
            } else {
                right--;
            }
        }

        return count;
    }
}

Time Complexity: O(n log n)
Space Complexity: O(1) auxiliary space
(ignoring sorting implementation details)


==================================================
Complexity Comparison
==================================================

Approach 1: Brute Force
TC: O(n^2)
SC: O(1)

Approach 2: Sorting + Two Pointers
TC: O(n log n)
SC: O(1) auxiliary space

Best Approach:
Sorting + Two Pointers because it reduces the
time complexity from O(n^2) to O(n log n).
*/
