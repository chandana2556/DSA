
/*
Problem: 9. Palindrome Number

Description:
Given an integer x, return true if x is a palindrome.
Otherwise, return false.

A palindrome number reads the same forward and backward.

Example:
Input: x = 121
Output: true

Input: x = -121
Output: false


==================================================
Approach 1: String + Two Pointers
==================================================

Algorithm:
1. If the number is negative, return false.
2. Convert the number into a string.
3. Initialize left = 0 and right = last index.
4. Compare characters at both pointers.
5. If they differ, return false.
6. Move left forward and right backward.
7. If all pairs match, return true.

Code:

class Solution {
    public boolean isPalindrome(int x) {
        if (x < 0) {
            return false;
        }

        String s = Integer.toString(x);
        int left = 0;
        int right = s.length() - 1;

        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) {
                return false;
            }

            left++;
            right--;
        }

        return true;
    }
}

Time Complexity: O(d)
Space Complexity: O(d)

d = Number of digits


==================================================
Approach 2: Reverse the Entire Number
==================================================

Algorithm:
1. If the number is negative, return false.
2. Store the original number.
3. Initialize reverse = 0.
4. Extract the last digit using n % 10.
5. Add the digit to reverse and remove it from n.
6. Repeat until n becomes 0.
7. Compare reverse with original.
8. If both are equal, return true.

Code:

class Solution {
    public boolean isPalindrome(int x) {
        if (x < 0) {
            return false;
        }

        int original = x;
        long reverse = 0;

        while (x > 0) {
            int digit = x % 10;
            reverse = reverse * 10 + digit;
            x /= 10;
        }

        return reverse == original;
    }
}

Time Complexity: O(d)
Space Complexity: O(1)


==================================================
Approach 3: Reverse Half of the Number
==================================================

Algorithm:
1. If the number is negative or ends with 0
   (except 0 itself), return false.
2. Initialize reversedHalf = 0.
3. Extract the last digit and add it to reversedHalf.
4. Remove the last digit from n.
5. Repeat until n <= reversedHalf.
6. Compare both halves.
7. For odd digits, ignore the middle digit
   using reversedHalf / 10.

Code:

class Solution {
    public boolean isPalindrome(int n) {
        if (n < 0 || (n % 10 == 0 && n != 0)) {
            return false;
        }

        int reversedHalf = 0;

        while (n > reversedHalf) {
            reversedHalf = reversedHalf * 10 + n % 10;
            n /= 10;
        }

        return n == reversedHalf || n == reversedHalf / 10;
    }
}

Time Complexity: O(d)
Space Complexity: O(1)


==================================================
Complexity Comparison
==================================================

Approach 1: String + Two Pointers
TC: O(d)
SC: O(d)

Approach 2: Reverse Entire Number
TC: O(d)
SC: O(1)

Approach 3: Reverse Half of the Number
TC: O(d)
SC: O(1)

Best Approach:
Approach 3 – Reverse Half of the Number.
It avoids string conversion and reverses only half
of the digits.
*/
