/**
 * Climbing Stairs
 *
 * You can climb 1 or 2 steps at a time.
 * Find the number of distinct ways to reach step n.
 *
 * Idea: the last move to step i comes from step i-1 or step i-2,
 * so ways(i) = ways(i-1) + ways(i-2).
 * Only the last two values are needed, so no array is used.
 *
 * Time: O(n), Space: O(1)
 */
public class ClimbingStairs {

    public static int climbStairs(int n) {
        int prev = 1; // ways to reach step 0
        int curr = 1; // ways to reach step 1

        for (int i = 2; i <= n; i++) {
            int next = prev + curr;
            prev = curr;
            curr = next;
        }
        return curr;
    }

    public static void main(String[] args) {
        System.out.println(climbStairs(2)); // 2
        System.out.println(climbStairs(3)); // 3
        System.out.println(climbStairs(5)); // 8
    }
}
