class Solution {
    public double trimMean(int[] arr) {
        int n = arr.length;
        int sum = 0;
        int trim = n / 20;
        Arrays.sort(arr);
        for(int i = trim ; i < n - trim ; i++){
            sum += arr[i];
        }
        double numerator = sum ;
        double denominator = n - (2 * trim);
        return numerator / denominator;
    }
}