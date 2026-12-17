/*
 * @lc app=leetcode id=50 lang=java
 *
 * [50] Pow(x, n)
 */

// @lc code=start
class Solution {
    public double myPow(double x, int n) {
        long N=n;
        double ans=1;
        if (N < 0) {
            x = 1 / x;
            N = -N;
        }
        for(int i=1;i<=N;i++){
                ans*=x;
        }
        return ans;
    }
}
// @lc code=end

