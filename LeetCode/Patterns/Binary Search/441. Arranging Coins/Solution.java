class Solution {
    public int arrangeCoins(int n) {
        if(n == 1)  return 1;
        int counter =1;
        while (n>0)
        {
            n = n - (counter);
            if(n<0)
            {
                return counter-1;
            }
            counter++;
        }
        return counter;
    }
}