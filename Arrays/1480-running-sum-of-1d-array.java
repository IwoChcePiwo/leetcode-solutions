class Solution {
    public int[] runningSum(int[] nums)
    {
        int sum = 0;
        int num = 0;
        int[] runSum = new int[nums.length];
        for(int i = 0; i < nums.length; i++)    
        {
            num = nums[i];
            sum += num;
            runSum[i] = sum;
        }
        return runSum;
    }
}
