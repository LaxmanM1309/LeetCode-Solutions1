class Solution {
    public char nextGreatestLetter(char[] letter, char target) {
        int lo = 0 ;
        int hi = letter.length-1;
        while(lo <= hi){
            int mid = lo + (hi-lo)/2;
            if(target < letter[mid]){
                hi = mid - 1;
            }
            else{
                lo = mid + 1;
            }
        }
        return letter[lo % letter.length];
}
}