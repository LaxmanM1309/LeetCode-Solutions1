class Solution {
    public int arrangeCoins(int n) {
        if(n == 1)  return 1;
        int need = 1;
        int count = 0;

        while (n >= need)
        {   
            count++;
            n = n - (need);
            need++;
        }
        return count;
    }
}