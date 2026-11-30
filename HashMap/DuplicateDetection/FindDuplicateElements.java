
/*
Problem: Find Duplicate Elements in an Array

Description:
Given an integer array, find all the elements that
appear more than once.

Example:
Input: [1, 1, 2, 3, 3, 4]
Output: [1, 3]


==================================================
Approach 1: Brute Force Using Nested Loops
==================================================

Explanation:
1. Use two nested loops to compare array elements.
2. The outer loop selects one element.
3. The inner loop compares it with the remaining elements.
4. If both elements are equal, add the element to a HashSet.
5. HashSet stores only unique duplicate elements.

Time Complexity: O(n^2)
Space Complexity: O(k)

Code:

import java.util.*;

class Solution {
    public static void main(String[] args) {
        int[] nums = {1, 1, 2, 3, 3, 4};

        HashSet<Integer> duplicates = new HashSet<>();

        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] == nums[j]) {
                    duplicates.add(nums[i]);
                }
            }
        }

        System.out.println(duplicates);
    }
}


==================================================
Approach 2: Using HashSet
==================================================

Explanation:
1. Create two HashSets: set and duplicates.
2. Traverse the array using an enhanced for loop.
3. Use set.add(num) to insert each element.
4. If add() returns false, the element already exists.
5. Add that element to the duplicates HashSet.

Time Complexity: O(n) average
Space Complexity: O(n)

Code:

import java.util.*;

class Solution {
    public static void main(String[] args) {
        int[] nums = {1, 1, 2, 3, 3, 4};

        HashSet<Integer> set = new HashSet<>();
        HashSet<Integer> duplicates = new HashSet<>();

        for (int num : nums) {
            if (!set.add(num)) {
                duplicates.add(num);
            }
        }

        System.out.println(duplicates);
    }
}


==================================================
Approach 3: Using HashMap
==================================================

Explanation:
1. Create a HashMap to store elements and their frequencies.
2. Traverse the array.
3. Use getOrDefault() to increase the frequency of each element.
4. Traverse the HashMap.
5. If an element's frequency is greater than 1,
   print that element.

Time Complexity: O(n) average
Space Complexity: O(n)

Code:

import java.util.*;

class Solution {
    public static void main(String[] args) {
        int[] nums = {1, 1, 2, 3, 3, 4};

        HashMap<Integer, Integer> map = new HashMap<>();

        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        for (int key : map.keySet()) {
            if (map.get(key) > 1) {
                System.out.println(key);
            }
        }
    }
}


==================================================
Approach 4: Using Sorting
==================================================

Explanation:
1. Sort the array using Arrays.sort().
2. Traverse the sorted array from index 1.
3. Compare the current element with the previous element.
4. If both are equal, the element is a duplicate.
5. Print each duplicate only once.

Time Complexity: O(n log n)
Space Complexity: O(n) for Java's primitive array sorting
(implementation-dependent auxiliary space)

Code:

import java.util.*;

class Solution {
    public static void main(String[] args) {
        int[] nums = {1, 1, 2, 3, 3, 4};

        Arrays.sort(nums);

        for (int i = 1; i < nums.length; i++) {
            if (nums[i] == nums[i - 1]) {
                if (i == 1 || nums[i] != nums[i - 2]) {
                    System.out.println(nums[i]);
                }
            }
        }
    }
}


==================================================
Complexity Comparison
==================================================

Approach 1: Brute Force
TC: O(n^2)
SC: O(k)

Approach 2: HashSet
TC: O(n) average
SC: O(n)

Approach 3: HashMap
TC: O(n) average
SC: O(n)

Approach 4: Sorting
TC: O(n log n)
SC: O(n) auxiliary space (implementation-dependent)

Best Approach:
HashSet approach is efficient because it takes
O(n) average time and O(n) extra space.
*/
