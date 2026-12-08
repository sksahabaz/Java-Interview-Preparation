class Solution {
    public long maxSum(int[] arr, int x) {
        int left =0;
        long sum = 0;
        long maxSum =0;
        
        for(int right =0;right<arr.length;right++){
            sum+=arr[right];
            
            while(sum>x){
                sum-=arr[left];
                left++;
            }
            maxSum = Math.max(maxSum,sum);
        }
        return maxSum;
    }
};