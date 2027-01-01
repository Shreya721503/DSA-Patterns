
/*
Problem: Second Largest Element in an Array

Pattern: Arrays
Difficulty: Easy

Approach:
1. Initialize largest and secondLargest.
2. Traverse the array.
3. If the current element is greater than largest,
   update both variables.
4. Otherwise, if it is smaller than largest but
   greater than secondLargest, update secondLargest.

Time Complexity: O(n)
Space Complexity: O(1)
*/

class Solution {
    public int secondLargestElement(int[] nums) {

        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;

        for (int i = 0; i < nums.length; i++) {

            if (nums[i] > largest) {
                secondLargest = largest;
                largest = nums[i];
            }
            else if (nums[i] > secondLargest && nums[i] < largest) {
                secondLargest = nums[i];
            }
        }

        if (secondLargest == Integer.MIN_VALUE) {
            return -1;
        }

        return secondLargest;
    }
}
