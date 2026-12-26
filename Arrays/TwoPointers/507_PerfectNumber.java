
/*
Problem: Perfect Number

Description:
A Perfect Number is a positive integer that is equal to
the sum of all its proper positive divisors,
excluding the number itself.

Example:
Input: 28
Output: true

Explanation:
Proper divisors of 28 = 1, 2, 4, 7, 14
Sum = 1 + 2 + 4 + 7 + 14 = 28


==================================================
Approach 1: Brute Force
==================================================

Algorithm:
1. If num <= 1, return false.
2. Initialize sum = 0.
3. Traverse from 1 to num-1.
4. Check whether num is divisible by i.
5. If divisible, add i to sum.
6. Finally, compare sum with num.
7. If both are equal, return true.

Code:

class Solution {
    public boolean checkPerfectNumber(int num) {
        if (num <= 1) {
            return false;
        }

        int sum = 0;

        for (int i = 1; i < num; i++) {
            if (num % i == 0) {
                sum += i;
            }
        }

        return num == sum;
    }
}

Time Complexity: O(n)
Space Complexity: O(1)


==================================================
Approach 2: Optimized Using Divisor Pairs
==================================================

Algorithm:
1. If n <= 1, return false.
2. Initialize sum = 1 because 1 is a proper divisor.
3. Traverse from 2 to sqrt(n).
4. If n is divisible by i:
   - Add i to sum.
   - Add n/i as its paired divisor.
5. If i*i == n, add the divisor only once.
6. Compare sum with n and return the result.

Code:

class Solution {
    public boolean isPerfectNumber(int n) {
        if (n <= 1) {
            return false;
        }

        int sum = 1;

        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0) {
                if (i * i == n) {
                    sum += i;
                } else {
                    sum += i + (n / i);
                }
            }
        }

        return sum == n;
    }
}

Time Complexity: O(sqrt(n))
Space Complexity: O(1)


==================================================
Complexity Comparison
==================================================

Approach 1: Brute Force
TC: O(n)
SC: O(1)

Approach 2: Divisor Pairs
TC: O(sqrt(n))
SC: O(1)

Best Approach:
Approach 2 – Optimized Divisor Pairs.

It checks divisors only up to sqrt(n) and adds
their paired divisors, reducing the time complexity.
*/
