/**
 * House Robber
 *
 * Each house has some money. Two adjacent houses cannot both be robbed.
 * Find the maximum money that can be collected.
 *
 * Idea: at each house there are two choices:
 *   skip it -> keep the best total up to the previous house
 *   rob it  -> this money + best total up to two houses before
 * so best(i) = max(best(i-1), best(i-2) + nums[i]).
 *
 * Time: O(n), Space: O(1)
 */
public class HouseRobber {

    public static int rob(int[] nums) {
        int prev2 = 0; // best total up to two houses before
        int prev1 = 0; // best total up to the previous house

        for (int money : nums) {
            int best = Math.max(prev1, prev2 + money);
            prev2 = prev1;
            prev1 = best;
        }
        return prev1;
    }

    public static void main(String[] args) {
        System.out.println(rob(new int[] {1, 2, 3, 1}));    // 4
        System.out.println(rob(new int[] {2, 7, 9, 3, 1})); // 12
        System.out.println(rob(new int[] {2, 1, 1, 2}));    // 4
    }
}
