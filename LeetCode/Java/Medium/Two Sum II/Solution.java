class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer,Integer> hm = new HashMap<>();
        int n = nums.length;
        int lo = 0 , hi = n - 1;
        while(lo < hi){
            int sum = nums[lo] + nums[hi];
            if(sum == target){
                return new int[] {lo+1 , hi+1};
            }
            else if(sum > target){
                hi--;
            }
            else lo++;
        }
        return new int[] {-1,-1};
    }
}