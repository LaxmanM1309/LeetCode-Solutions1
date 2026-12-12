class Solution {
    public int arrangeCoins(int n) {
        int need = 1;
        int count = 0;
        while(n >= need){
            count++; // 1 row completed
            n -= need; //delete that row 
            //update the count of row since num are continuous
            need++;
        }
        return count;
    }
}