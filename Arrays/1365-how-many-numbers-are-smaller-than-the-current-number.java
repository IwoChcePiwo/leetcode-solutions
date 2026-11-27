class Solution {
    public int[] smallerNumbersThanCurrent(int[] nums)
    {
        int[] smallerNumberList = new int[nums.length];
        int smallerNumberCount = 0;
        for (int i=0; i < nums.length; i++)
        {
            smallerNumberCount = 0;
            for (int ii=0; ii<nums.length; ii++)
            {
                if (nums[ii] < nums[i])
                {
                    smallerNumberCount++;
                }
            }
            smallerNumberList[i] = smallerNumberCount;
        }
        return smallerNumberList;
    } 
}
