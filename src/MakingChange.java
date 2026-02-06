/**
 * The class Making Change solves a classic problem:
 * given a set of coins, how many ways can you make change for a target amount?
 *
 * @author Zach Blick
 * @author Jack Edwards
 */

public class MakingChange {

    // This table stores the amount of ways to create a given amount with a specific
    // subset of the total coin types
    private static long[][] table;

    public static long countWays(int target, int[] coins) {

        table = new long[target+1][coins.length];

        // Iterative solution that uses tabulation
//        return tabulate(target, coins);

        // Fill table with -1, value which represents an un-memoized value (uncalculated
        // situation)
        for (int i = 0; i < target+1; i++) {
            for (int j = 0; j < coins.length; j++) {
                table[i][j] = -1;
            }
        }

        // Recursive solution that uses memoization
        return count(target, coins, coins.length-1);
    }

    // Bottom-up iterative function that fills out entire table to find solution
    public static long tabulate(int target, int coins[]) {
        // Loop through entire table
        for (int i = 0; i < target+1; i++) {
            for (int j = 0; j < coins.length; j++) {

                // There is only ever 1 way to make 0 cents with any amount of coins
                if (i == 0) {
                    table[i][j] = 1;
                    continue;
                }
                // The amount of ways to create a target amount with a set amount of coins
                // will be the ways in which you include the largest current coin, plus the
                // ways in which you exclude the largest current coin
                long exclude = 0;
                long include = 0;

                // Exclude coin case only exists if we are using 1 or more coins
                if (j > 0) {
                    exclude = table[i][j-1];
                }
                // Include coin case only exists if the current total is smaller than the
                // coin being considered
                if (i - coins[j] >= 0) {
                    include = table[i - coins[j]][j];
                }

                table[i][j] = include + exclude;
            }
        }

        return table[target][coins.length-1];
    }

    // Top-down recursive approach that saves (memoizes) calculated totals
    public static long count(int target, int coins[], int coinIndex) {
        // There is only ever 1 way to make 0 cents with any amount of coins
        if (target == 0)
            return 1;

        // You cannot make any amount of change with no coins (except 0, but that's the above base case)
        if (coinIndex == -1)
            return 0;

        // If the result has already been calculated, utilize memoization by looking it up in the table
        if (table[target][coinIndex] != -1)
            return table[target][coinIndex];

        // The amount of ways to create a target amount with a set amount of coins
        // will be the ways in which you include the largest current coin, plus the
        // ways in which you exclude the largest current coin
        long exclude = 0;
        long include = 0;

        exclude = count(target, coins, coinIndex - 1);

        // Include coin case only exists if the current total is smaller than the
        // coin being considered
        if(target - coins[coinIndex] >= 0) {
            include = count(target - coins[coinIndex], coins, coinIndex);
        }

        table[target][coinIndex] = include + exclude;

        return include + exclude;
    }
}








