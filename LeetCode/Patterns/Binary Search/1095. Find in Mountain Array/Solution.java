/**
 * // This is MountainArray's API interface.
 * // You should not implement it, or speculate about its implementation
 * interface MountainArray {
 *     public int get(int index) {}
 *     public int length() {}
 * }
 */

class Solution {
    public int findInMountainArray(int target, MountainArray mountainArr) {
        int n = mountainArr.length() - 1;
        int peak = peakIndexInMountainArray(mountainArr);
        
        // 1. Search the ascending left side
        int firstTry = orderAgnosticBS(mountainArr, target, 0, peak);
        if (firstTry != -1) {
            return firstTry;
        }
        
        // 2. Search the descending right side (start at peak + 1, end at n)
        return orderAgnosticBS(mountainArr, target, peak + 1, n);
    }

    int orderAgnosticBS(MountainArray arr, int target, int start, int end) {
        // Guard against out-of-bounds if peak + 1 > n
        if (start > end) return -1;

        boolean isAsc = arr.get(start) < arr.get(end);

        while (start <= end) {
            int mid = start + (end - start) / 2;
            int midVal = arr.get(mid); // Cache value to save API calls

            if (midVal == target) {
                return mid;
            }

            if (isAsc) {
                if (target < midVal) {
                    end = mid - 1;
                } else {
                    start = mid + 1;
                }
            } else {
                if (target > midVal) {
                    end = mid - 1;
                } else {
                    start = mid + 1;
                }
            }
        }
        return -1;
    }

    public int peakIndexInMountainArray(MountainArray arr) {
        int lo = 0;
        int hi = arr.length() - 1;
        
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            if (arr.get(mid) > arr.get(mid + 1)) {
                hi = mid;
            } else {
                lo = mid + 1;
            }
        }
        return lo;
    }
}
