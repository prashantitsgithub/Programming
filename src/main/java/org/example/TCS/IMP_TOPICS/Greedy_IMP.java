package org.example.TCS.IMP_TOPICS;

public class Greedy_IMP {
    public static void main(String[] args) {

/*
Perfect. Now I’ll give you a **complete Greedy Algorithms understanding pack** just like I did for DP:

Includes:

✔ intuition
✔ how to recognize greedy instantly in exam
✔ most asked TCS-level greedy problems
✔ step-by-step logic
✔ exam-ready Java code

This section is **very important for Digital → Prime upgrade**.

---

# 🧠 1️⃣ What is Greedy Algorithm?

Greedy means:

```text
Take the best option right now
without checking future consequences
```

Example:

Choose activity that finishes earliest.

Why?

Because it leaves maximum space for future activities.

---

# 🧠 2️⃣ How to Recognize Greedy Problems in Exam

If question says:

```
minimum number
maximum number
minimum cost
maximum profit
schedule tasks
select activities
interval merging
platform allocation
```

👉 Think **Greedy**

---

# 🧠 3️⃣ Greedy vs DP Difference (Exam Shortcut)

| Situation               | Use    |
| ----------------------- | ------ |
| local best choice works | Greedy |
| future decision matters | DP     |

Example:

Activity selection → Greedy
House robber → DP

---

# ⭐ GREEDY PROBLEM 1 — Activity Selection (VERY IMPORTANT)

Most asked greedy problem in service companies.

---

## Problem

Select maximum number of non-overlapping activities.

Example:

```
start = 1 3 0 5 8 5
end   = 2 4 6 7 9 9
```

Output:

```
4
```

Activities selected:

```
(1,2)
(3,4)
(5,7)
(8,9)
```

---

## Logic

Step 1:

Sort activities by **end time**

Step 2:

Pick first activity

Step 3:

Pick next activity whose:

```
start >= previous_end
```

---

## Java Code

```java
import java.util.*;

class Main {

    public static void main(String[] args) {

        int[] start = {1,3,0,5,8,5};
        int[] end = {2,4,6,7,9,9};

        System.out.println(maxActivities(start,end));
    }

    static int maxActivities(int[] start,int[] end){

        int n = start.length;

        int[][] arr = new int[n][2];

        for(int i=0;i<n;i++){

            arr[i][0]=start[i];
            arr[i][1]=end[i];
        }

        Arrays.sort(arr,(a,b)->a[1]-b[1]);

        int count=1;

        int lastEnd=arr[0][1];

        for(int i=1;i<n;i++){

            if(arr[i][0]>=lastEnd){

                count++;

                lastEnd=arr[i][1];
            }
        }

        return count;
    }
}
```

---

# ⭐ GREEDY PROBLEM 2 — Minimum Platforms (Already asked in your shift)

---

## Problem

Minimum platforms required so no train waits.

Example:

```
arrival = 900 940 950 1100 1500 1800
departure = 910 1200 1120 1130 1900 2000
```

Output:

```
3
```

---

## Logic

Sort arrival array
Sort departure array

Compare using two pointers

---

## Java Code

```java
import java.util.*;

class Main {

    public static void main(String[] args) {

        int[] arr={900,940,950,1100,1500,1800};
        int[] dep={910,1200,1120,1130,1900,2000};

        System.out.println(platform(arr,dep));
    }

    static int platform(int[] arr,int[] dep){

        Arrays.sort(arr);
        Arrays.sort(dep);

        int i=1;
        int j=0;

        int platform=1;
        int max=1;

        while(i<arr.length && j<dep.length){

            if(arr[i]<=dep[j]){

                platform++;
                i++;
            }

            else{

                platform--;
                j++;
            }

            max=Math.max(max,platform);
        }

        return max;
    }
}
```

---

# ⭐ GREEDY PROBLEM 3 — Merge Intervals (Very Frequently Asked)

---

## Problem

Merge overlapping intervals.

Example:

```
1 3
2 6
8 10
15 18
```

Output:

```
1 6
8 10
15 18
```

---

## Logic

Sort intervals by start time

Merge overlapping intervals

---

## Java Code

```java
import java.util.*;

class Main {

    public static void main(String[] args) {

        int[][] arr={{1,3},{2,6},{8,10},{15,18}};

        merge(arr);
    }

    static void merge(int[][] arr){

        Arrays.sort(arr,(a,b)->a[0]-b[0]);

        int start=arr[0][0];
        int end=arr[0][1];

        for(int i=1;i<arr.length;i++){

            if(arr[i][0]<=end){

                end=Math.max(end,arr[i][1]);
            }

            else{

                System.out.println(start+" "+end);

                start=arr[i][0];
                end=arr[i][1];
            }
        }

        System.out.println(start+" "+end);
    }
}
```

---

# ⭐ GREEDY PROBLEM 4 — Minimum Coins Required

---

## Problem

Find minimum coins required.

Example:

```
coins = 1 2 5 10
amount = 28
```

Solution:

```
10 + 10 + 5 + 2 + 1
```

Output:

```
5 coins
```

---

## Logic

Always pick **largest coin first**

---

## Java Code

```java
class Main {

    public static void main(String[] args){

        int amount=28;

        int[] coins={10,5,2,1};

        int count=0;

        for(int coin:coins){

            count+=amount/coin;

            amount%=coin;
        }

        System.out.println(count);
    }
}
```

---

# ⭐ GREEDY PROBLEM 5 — Job Sequencing (Prime-level greedy)

Sometimes appears in Digital/Prime.

---

## Problem

Schedule jobs before deadline to maximize profit.

Example:

```
Job deadline profit
A   2        100
B   1        50
C   2        10
```

Output:

```
150
```

---

## Logic

Sort jobs by profit descending

Fill available slots

---

## Java Code

```java
import java.util.*;

class Job{

    char id;
    int deadline;
    int profit;

    Job(char id,int deadline,int profit){

        this.id=id;
        this.deadline=deadline;
        this.profit=profit;
    }
}

class Main{

    public static void main(String[] args){

        Job[] jobs={

            new Job('A',2,100),
            new Job('B',1,50),
            new Job('C',2,10)
        };

        Arrays.sort(jobs,(a,b)->b.profit-a.profit);

        boolean[] slot=new boolean[3];

        int profit=0;

        for(Job job:jobs){

            for(int j=job.deadline;j>0;j--){

                if(!slot[j]){

                    slot[j]=true;

                    profit+=job.profit;

                    break;
                }
            }
        }

        System.out.println(profit);
    }
}
```

---

# ⭐ GREEDY PROBLEM 6 — Fractional Knapsack (Sometimes Asked)

---

## Problem

Maximize profit with fractional items allowed.

Example:

```
weight = 10 20 30
profit = 60 100 120
capacity = 50
```

Output:

```
240
```

---

## Logic

Sort by:

```
profit / weight ratio
```

Pick highest ratio first.

---

## Java Code

```java
import java.util.*;

class Item{

    int weight;
    int value;

    Item(int weight,int value){

        this.weight=weight;
        this.value=value;
    }
}

class Main{

    public static void main(String[] args){

        Item[] items={

            new Item(10,60),
            new Item(20,100),
            new Item(30,120)
        };

        int capacity=50;

        Arrays.sort(items,(a,b)->

            Double.compare(

                (double)b.value/b.weight,
                (double)a.value/a.weight
            )
        );

        double total=0;

        for(Item item:items){

            if(capacity>=item.weight){

                total+=item.value;

                capacity-=item.weight;
            }

            else{

                total+=

                ((double)item.value/item.weight)

                *capacity;

                break;
            }
        }

        System.out.println(total);
    }
}
```

---

# 🎯 Most Important Greedy Problems for TCS (Memorize These)

| Problem             | Priority |
| ------------------- | -------- |
| Activity selection  | ⭐⭐⭐⭐⭐    |
| Minimum platforms   | ⭐⭐⭐⭐⭐    |
| Merge intervals     | ⭐⭐⭐⭐⭐    |
| Minimum coins       | ⭐⭐⭐⭐     |
| Job sequencing      | ⭐⭐⭐⭐     |
| Fractional knapsack | ⭐⭐⭐      |

---

# 🎯 Now Your Preparation Status

You now fully cover:

```
Arrays
Strings
HashMap
Sliding window
Prefix sum
Greedy
DP
Graph basics
```

This equals:

```
TCS Digital ready
TCS Prime competitive
```

Next best step (very powerful):

I prepare a **final shortlist of 15 coding questions that cover 90% probability of appearing in your upcoming slot**.

 */


        //QUESTION EXPLAINATION

/*
Excellent question. These two problems (**Fractional Knapsack** and **Job Sequencing**) are the **most confusing Greedy problems** at first — but once you understand the **sorting logic + selection logic**, they become easy.

Let’s go step-by-step like interview preparation, not just code reading.

---

# PART 1️⃣ Fractional Knapsack (Step-by-Step Understanding)

## 📌 Problem Meaning (Simple Language)

You have:

* items with **weight**
* items with **profit**
* bag capacity limited

Goal:

```text
maximize total profit
```

But here:

```text
You CAN take fractions of items
```

Example:

Take **half item**, **quarter item**, etc.

---

# 📌 Example

Items:

| weight | profit |
| ------ | ------ |
| 10     | 60     |
| 20     | 100    |
| 30     | 120    |

Capacity:

```
50
```

---

# 🧠 Step 1: Calculate Profit per Weight Ratio

Formula:

```
profit / weight
```

Table:

| weight | profit | ratio |
| ------ | ------ | ----- |
| 10     | 60     | 6     |
| 20     | 100    | 5     |
| 30     | 120    | 4     |

---

# 🧠 Step 2: Sort by Highest Ratio First

Sorted order:

```
(10,60)
(20,100)
(30,120)
```

Because:

```
6 > 5 > 4
```

---

# 🧠 Step 3: Pick Items Greedily

Capacity = 50

Take first item:

```
weight = 10
profit = 60
remaining capacity = 40
```

Take second item:

```
weight = 20
profit = 100
remaining capacity = 20
```

Third item:

```
weight = 30
but capacity = 20
```

So take fraction:

```
20/30 part
```

Profit added:

```
(20/30)*120 = 80
```

---

# 🧠 Final Profit

```
60 + 100 + 80 = 240
```

---

# 📌 Why Sorting by Ratio Works?

Because:

```
highest profit per kg first
```

Example:

Would you carry:

```
₹6 per kg gold
or
₹4 per kg gold?
```

Obviously:

```
₹6 per kg
```

Same logic here.

---

# 📌 Sorting Logic Used in Code

This line:

```java
Arrays.sort(items,(a,b)->

Double.compare(
(double)b.value/b.weight,
(double)a.value/a.weight
));
```

means:

```
sort descending order by profit/weight ratio
```

Because:

```
b/a reversed order → descending sort
```

---

# PART 2️⃣ Job Sequencing Problem (Step-by-Step Understanding)

This one confuses many students — but logic is simple.

---

# 📌 Problem Meaning

Each job has:

```
deadline
profit
```

Each job takes:

```
1 unit time
```

Goal:

```
maximize total profit
```

But:

```
must finish before deadline
```

---

# 📌 Example

| Job | Deadline | Profit |
| --- | -------- | ------ |
| A   | 2        | 100    |
| B   | 1        | 50     |
| C   | 2        | 10     |

---

# 🧠 Step 1: Sort Jobs by Profit Descending

Sorted:

```
A(100)
B(50)
C(10)
```

Because:

```
highest profit first
```

---

# 🧠 Step 2: Assign Latest Available Slot Before Deadline

Time slots:

```
slot1
slot2
```

---

## Place Job A

Deadline = 2

Put at:

```
slot2
```

Profit:

```
100
```

---

## Place Job B

Deadline = 1

Put at:

```
slot1
```

Profit:

```
+50
```

---

## Place Job C

Deadline = 2

Check slot2:

```
already occupied
```

Check slot1:

```
already occupied
```

So skip.

---

# 📌 Final Profit

```
150
```

---

# 📌 Why Sort by Profit?

Because:

```
always pick highest profit job first
```

Greedy logic:

```
maximize immediate gain
```

---

# 📌 Why Assign Latest Slot?

Very important idea.

Example:

Job deadline = 2

Possible slots:

```
slot1
slot2
```

If we place job in slot1 early:

```
slot2 unused later
```

But maybe another job needs slot1 urgently.

So:

```
always place job as late as possible
```

This keeps earlier slots free.

---

# 📌 Code Logic Explained Line-by-Line

Sorting:

```java
Arrays.sort(jobs,(a,b)->b.profit-a.profit);
```

Means:

```
sort descending order by profit
```

---

Slot tracking array:

```java
boolean[] slot=new boolean[3];
```

Means:

```
slot occupied or not
```

Example:

```
slot[1]
slot[2]
```

---

Assignment logic:

```java
for(int j=job.deadline;j>0;j--)
```

Means:

```
check latest slot first
```

Example:

deadline = 2

Check:

```
slot2
then
slot1
```

---

Slot check:

```java
if(!slot[j])
```

Means:

```
if slot empty
assign job
```

---

Assign job:

```java
slot[j]=true;
profit+=job.profit;
```

Means:

```
mark slot used
add profit
```

---

# 🧠 Memory Trick (Exam Shortcut)

Fractional Knapsack:

```
sort by profit/weight
```

Job Sequencing:

```
sort by profit
assign latest slot
```

Activity Selection:

```
sort by finish time
```

Merge Intervals:

```
sort by start time
```

Platforms Problem:

```
sort arrival & departure separately
```

These 5 sorting rules cover **almost all greedy questions in TCS**.

---

Now you’re ready for the **Top 15 high-probability coding questions list (based on recent March shifts + TCS pattern)**.

 */
    }
}
