class Solution {
    public boolean isPerfectSquare(int num) {
        int lo = 0;
        int hi = num;
        while(lo <= hi){
            int mid = lo + (hi-lo) / 2;
            int ans = mid * mid;
            if(ans == num){
                return true;
            }
            if(ans > num){
                hi = mid - 1;
            }
            else lo = mid + 1;
        }
        return false;
    }
}