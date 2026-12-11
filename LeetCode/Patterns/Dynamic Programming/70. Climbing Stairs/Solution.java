class Solution {
    public int climbStairs(int n) {
        if(n == 1 || n == 2)  return n;
        int prev = 1;
        int curr = 2;
        int next = 0;
        for(int i = 3 ; i <= n ; i++)
        {
            next = curr + prev;
            prev = curr;
            curr = next;
        }
        return next;
    }
}