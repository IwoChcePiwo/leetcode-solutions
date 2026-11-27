class Solution
{
    

    public int maximumWealth(int[][] accounts)
    {
        int currentWealth = 0;
        int maxWealth = 0;

        for (int[] customer : accounts)
        {
            for (int account : customer)
            {
                currentWealth += account;
            }

            if (currentWealth > maxWealth)
            {
                maxWealth = currentWealth; 
            }
            currentWealth = 0;
        }
        return maxWealth;
    }
}
