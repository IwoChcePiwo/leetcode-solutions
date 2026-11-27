class Solution {
    public int findNumbers(int[] nums)
    {
        int evenDigitsCount = 0;
        int divisionsCount = 0;
        int number = 0;

        for(int i = 0; i < nums.length; i++)
        {
            divisionsCount = 0;
            number = nums[i];
            while (number >= 1)
            {
                number /= 10;
                divisionsCount++;
            }
            if (divisionsCount % 2 == 0)
            {
                evenDigitsCount++;
            }
        } 
        return evenDigitsCount;   
    }
}
