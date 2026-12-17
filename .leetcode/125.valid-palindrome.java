/*
 * @lc app=leetcode id=125 lang=java
 *
 * [125] Valid Palindrome
 */

// @lc code=start
class Solution {
    public boolean isPalindrome(String s) {
        int i =0;
        int j=s.length()-1;
        while(i<j){
            if(s.charAt(i)<(char)65)
            if(s.charAt(i)!=s.charAt(j)) return false; 
            i++;
            j--;
        }
        return true;
    }
}
// @lc code=end

