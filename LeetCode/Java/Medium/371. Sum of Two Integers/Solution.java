class Solution {
    public int getSum(int a, int b) {
    while (b != 0) {
        int carry = (a & b) << 1; // Find carry bits and shift left
        a = a ^ b;                // Sum bits without carry
        b = carry;                // Repeat with the carry
    }
    return a;
}
}