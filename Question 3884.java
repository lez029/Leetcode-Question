/**
 * LeetCode 3884: First Matching Character From Both Ends
 * Source: https://leetcode.com/problems/first-matching-character-from-both-ends/
 *
 * Problem summary:
 * For a string s containing n lowercase English letters, compare each
 * zero-based position i with its mirror position n - i - 1. Find the earliest
 * position where the two characters match; return -1 if no match exists.
 * For an odd-length string, the middle character can match itself.
 *
 * Examples:
 * - "abcacbd" -> 1: positions 1 and 5 both contain 'b'.
 * - "abc" -> 1: the middle position is its own mirror.
 * - "abcdab" -> -1: none of the mirrored character pairs match.
 *
 * Limits: The string length ranges from 1 to 100, and every character is
 * a lowercase English letter.
 */

class Solution {
    public int firstMatchingIndex(String s) {
        int n = s.length();
        for (int i = 0; i <= (n - 1) / 2; ++i) {
            if (s.charAt(i) == s.charAt(n - i - 1)) {
                return i;
            }
        }
        return -1;
    }
}
