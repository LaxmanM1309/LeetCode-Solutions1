class Solution {
    public boolean isPerfectSquare(int num) {
        int lo = 0;
        int hi = num;
        while(lo <= hi){
            long mid = lo + (hi-lo) / 2;
            long ans = mid * mid;
            if(ans == num){
                return true;
            }
            else if(ans > num){
                hi =(int) mid - 1;
            }
            else lo =(int) mid + 1;
        }
        return false;
    }
}