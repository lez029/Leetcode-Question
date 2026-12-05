/**
 * LeetCode 3561: Resulting String After Adjacent Removals
 * Source: https://leetcode.com/problems/resulting-string-after-adjacent-removals/
 *
 * Problem summary:
 * Starting with a lowercase string s, repeatedly delete the earliest adjacent
 * pair whose letters are neighbors in the alphabet, regardless of their order.
 * Join the remaining parts after each deletion and continue until no eligible
 * pair remains. Return the remaining string.
 * Alphabet neighbors wrap around, so 'a' and 'z' also form an eligible pair.
 *
 * Examples:
 * - "abc" -> "c": delete "ab".
 * - "adcb" -> "": delete "dc", then delete "ab".
 * - "zadb" -> "db": delete the wraparound pair "za".
 *
 * Limits: The input contains 1 to 100,000 characters, all lowercase English
 * letters.
 */

import java.util.ArrayDeque;
import java.util.Deque;

class Solution {
    public String resultingString(String s) {
        Deque<Character> stack = new ArrayDeque<>();

        for (int i = 0; i < s.length(); i++) {
            Character c = s.charAt(i);
            if (stack.peek() == null) {
                stack.push(c);
                continue;
            }
            if (Math.abs(stack.peek() - c) % 24 == 1) {
                stack.poll();
            } else {
                stack.push(c);
            }
        }

        StringBuilder result = new StringBuilder(stack.size());
        while (!stack.isEmpty()) {
            result.append(stack.pollLast());
        }
        return result.toString();
    }
}
