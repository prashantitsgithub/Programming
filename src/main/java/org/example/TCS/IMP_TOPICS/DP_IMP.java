package org.example.TCS.IMP_TOPICS;

public class DP_IMP {
    public static void main(String[] args) {

/*
DP Pattern Summary (Most Important Part)

Memorize this table:

Problem	Formula
Fibonacci	dp[i]=dp[i-1]+dp[i-2]
Climbing stairs	dp[i]=dp[i-1]+dp[i-2]
House robber	max(dp[i-1], arr[i]+dp[i-2])
Max sum subarray	current=max(a,a+current)
Coin change	dp[i]+=dp[i-coin]

These alone solve 80% DP asked in service company exams.








Perfect. Now I’ll teach you Dynamic Programming (DP) from zero → TCS Prime level, with:

intuition (how to recognize DP instantly)
patterns
step-by-step logic
exam-ready Java programs
most asked TCS-style DP questions

This is exactly the level needed for Digital + Prime shortlist preparation.

🧠 1️⃣ What is Dynamic Programming?

Dynamic Programming means:

Solve a problem by breaking it into smaller subproblems
Store results
Reuse them later

Instead of solving again and again.

Example idea:

dp[i] depends on dp[i-1]
🧠 2️⃣ How To Recognize DP Problems in Exam

If question says:

maximum ways
minimum ways
maximum profit
minimum cost
number of combinations
best possible result

👉 Think DP

🧠 3️⃣ DP Recognition Shortcut Table
Question asks	Use DP
number of ways	✅
max profit	✅
min cost	✅
best selection	✅
include/exclude choice	✅
⭐ DP PROBLEM 1 — Fibonacci (Foundation DP)
Question

Find nth Fibonacci number.

Example:

n = 6

Output:

8

Sequence:

0 1 1 2 3 5 8
Logic
dp[i] = dp[i-1] + dp[i-2]
Java Code
class Main {

    public static void main(String[] args) {

        int n = 6;

        int[] dp = new int[n + 1];

        dp[0] = 0;
        dp[1] = 1;

        for(int i = 2; i <= n; i++) {

            dp[i] = dp[i - 1] + dp[i - 2];
        }

        System.out.println(dp[n]);
    }
}
⭐ DP PROBLEM 2 — Climbing Stairs (VERY COMMON)
Question

You can climb:

1 step
or
2 steps

Find total number of ways.

Example:

n = 4

Output:

5

Ways:

1+1+1+1
2+1+1
1+2+1
1+1+2
2+2
Logic

Same as Fibonacci

dp[i] = dp[i-1] + dp[i-2]
Java Code
class Main {

    public static int climbStairs(int n) {

        if(n <= 2)
            return n;

        int[] dp = new int[n + 1];

        dp[1] = 1;
        dp[2] = 2;

        for(int i = 3; i <= n; i++) {

            dp[i] = dp[i-1] + dp[i-2];
        }

        return dp[n];
    }

    public static void main(String[] args) {

        System.out.println(climbStairs(4));
    }
}
⭐ DP PROBLEM 3 — House Robber (MOST IMPORTANT)

Very common in:

TCS
Infosys
Accenture
Capgemini
Question

Rob houses without robbing adjacent houses.

Example:

2 7 9 3 1

Output:

12

Pick:

2 + 9 + 1
Logic

Choice at every step:

include house
or
exclude house

Formula:

dp[i] = max(dp[i-1], arr[i] + dp[i-2])
Java Code
class Main {

    public static void main(String[] args) {

        int[] arr = {2,7,9,3,1};

        int n = arr.length;

        int[] dp = new int[n];

        dp[0] = arr[0];

        dp[1] = Math.max(arr[0], arr[1]);

        for(int i = 2; i < n; i++) {

            dp[i] = Math.max(dp[i-1], arr[i] + dp[i-2]);
        }

        System.out.println(dp[n-1]);
    }
}
⭐ DP PROBLEM 4 — Maximum Sum Non-Adjacent Elements

Same pattern as House Robber.

Example:

3 2 7 10

Output:

13

Pick:

3 + 10
Java Code
class Main {

    public static void main(String[] args) {

        int[] arr = {3,2,7,10};

        int n = arr.length;

        int[] dp = new int[n];

        dp[0] = arr[0];

        dp[1] = Math.max(arr[0], arr[1]);

        for(int i = 2; i < n; i++) {

            dp[i] = Math.max(dp[i-1], arr[i] + dp[i-2]);
        }

        System.out.println(dp[n-1]);
    }
}
⭐ DP PROBLEM 5 — Kadane’s Algorithm (Max Sum Subarray)

Already asked in TCS multiple times.

Example:

-2 1 -3 4 -1 2 1 -5 4

Output:

6

Subarray:

4 -1 2 1
Logic
currentSum = max(arr[i], currentSum + arr[i])
Java Code
class Main {

    public static void main(String[] args) {

        int[] arr = {-2,1,-3,4,-1,2,1,-5,4};

        int max = arr[0];

        int current = arr[0];

        for(int i = 1; i < arr.length; i++) {

            current = Math.max(arr[i], current + arr[i]);

            max = Math.max(max, current);
        }

        System.out.println(max);
    }
}
⭐ DP PROBLEM 6 — Maximum Product Subarray

Already covered earlier.

Important rule:

if negative → swap(max,min)
⭐ DP PROBLEM 7 — Coin Change (Basic Version)

Find number of ways to make amount.

Example:

coins = 1 2
amount = 4

Ways:

1+1+1+1
1+1+2
2+2

Output:

3
Java Code
class Main {

    public static void main(String[] args) {

        int[] coins = {1,2};

        int amount = 4;

        int[] dp = new int[amount + 1];

        dp[0] = 1;

        for(int coin : coins) {

            for(int i = coin; i <= amount; i++) {

                dp[i] += dp[i - coin];
            }
        }

        System.out.println(dp[amount]);
    }
}
🧠 DP Pattern Summary (Most Important Part)

Memorize this table:

Problem	Formula
Fibonacci	dp[i]=dp[i-1]+dp[i-2]
Climbing stairs	dp[i]=dp[i-1]+dp[i-2]
House robber	max(dp[i-1], arr[i]+dp[i-2])
Max sum subarray	current=max(a,a+current)
Coin change	dp[i]+=dp[i-coin]

These alone solve 80% DP asked in service company exams.

🎯 Final DP Recognition Trick (Exam Shortcut)

If question says:

choose or skip
include or exclude
max profit
min cost
count ways

👉 immediately try DP formula
 */
    }
}
