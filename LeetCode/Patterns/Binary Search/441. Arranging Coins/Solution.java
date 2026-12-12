class Solution {
    public int arrangeCoins(int n) {
        if(n == 1)  return 1;
        int counter =1;
        int count =0;

        while (n>0)
        {
            n = n - (counter);
            if(n<0)
            {
                return count;
            }
            count++;
            counter++;
        }
        return count;
    }
}