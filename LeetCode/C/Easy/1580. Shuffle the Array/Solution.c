

/**
 * Note: The returned array must be malloced, assume caller calls free().
 */
int* shuffle(int* nums, int numsSize, int n, int* returnSize){
    int *ans=(int *) malloc(numsSize*sizeof(int));
    int a=0;
    for(int i=0;i<n;i++)
    {
        ans[a++]=nums[i];
        ans[a++]=nums[i+n];
    }

    *returnSize=numsSize;
    return ans;
}