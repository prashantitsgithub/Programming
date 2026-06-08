package org.example.TCS.DP_A_Greedy_A_Knapsack;

public class DpGreedyGraphGPT {
    public static void main(String[] args) {


/*
Excellent decision. Since you already finished the core TCS Digital topics, now I’ll give you a complete structured mini-course for:

Greedy
Dynamic Programming (DP)
Graph (light version for TCS)

Each topic includes:

✔ concept
✔ pattern recognition
✔ exam shortcut logic
✔ Java solution
✔ when TCS asks it

This is exactly what you need for the final upgrade before revision restart.

🧠 PART 1 — GREEDY ALGORITHMS
What is Greedy?

Greedy means:

Choose the best option right now
without worrying about future steps

Example:

Choose earliest finishing activity first.

GREEDY PROBLEM 1 — Activity Selection ⭐⭐⭐ (Very Important)
Problem

Select maximum number of non-overlapping activities.

Example:

start = 1 3 0 5 8 5
end   = 2 4 6 7 9 9

Output:

4
Logic

Sort activities by end time

Then:

Pick first activity
Compare next activity start >= last end
Pick if valid
Java Solution
import java.util.*;

class Main {
    public static void main(String[] args) {

        int[] start = {1,3,0,5,8,5};
        int[] end = {2,4,6,7,9,9};

        System.out.println(activitySelection(start,end));
    }

    static int activitySelection(int[] start,int[] end){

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
GREEDY PROBLEM 2 — Minimum Coins Required ⭐⭐
Problem

Find minimum coins required to make amount.

Example:

coins = 1,2,5,10
amount = 28

Solution:

10 + 10 + 5 + 2 + 1

Answer:

5 coins
Logic

Always pick largest coin first

Java Solution
import java.util.*;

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
GREEDY PROBLEM 3 — Job Sequencing ⭐⭐⭐
Problem

Maximize profit before deadline.

Example:

Job deadline profit
A   2        100
B   1        50
C   2        10

Goal:

maximize total profit
Logic

Sort jobs by profit descending

Schedule earliest free slot before deadline.

Java Solution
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
🧠 PART 2 — DYNAMIC PROGRAMMING (DP)
What is DP?

DP means:

store result of smaller problems
reuse them later

Formula idea:

dp[i] depends on dp[i-1]
DP PROBLEM 1 — Fibonacci DP ⭐

Formula:

dp[i]=dp[i-1]+dp[i-2]
Java Solution
class Main{

    public static void main(String[] args){

        int n=7;

        int[] dp=new int[n+1];

        dp[0]=0;
        dp[1]=1;

        for(int i=2;i<=n;i++){

            dp[i]=dp[i-1]+dp[i-2];
        }

        System.out.println(dp[n]);
    }
}
DP PROBLEM 2 — Climbing Stairs ⭐⭐⭐

Example:

n=4

Ways:

1+1+1+1
2+1+1
1+2+1
1+1+2
2+2

Answer:

5
Formula
dp[i]=dp[i-1]+dp[i-2]
Java Solution
class Main{

    public static void main(String[] args){

        int n=4;

        int[] dp=new int[n+1];

        dp[1]=1;
        dp[2]=2;

        for(int i=3;i<=n;i++){

            dp[i]=dp[i-1]+dp[i-2];
        }

        System.out.println(dp[n]);
    }
}
DP PROBLEM 3 — House Robber ⭐⭐⭐⭐

Example:

2 7 9 3 1

Max:

12

Choose:

2 + 9 + 1
Formula
dp[i]=max(dp[i-1], arr[i]+dp[i-2])
Java Solution
class Main{

    public static void main(String[] args){

        int[] arr={2,7,9,3,1};

        int n=arr.length;

        int[] dp=new int[n];

        dp[0]=arr[0];

        dp[1]=Math.max(arr[0],arr[1]);

        for(int i=2;i<n;i++){

            dp[i]=Math.max(dp[i-1],arr[i]+dp[i-2]);
        }

        System.out.println(dp[n-1]);
    }
}
🧠 PART 3 — GRAPH (TCS LEVEL ONLY)

You only need:

BFS
DFS
MST concept

Not advanced graph theory.

GRAPH PROBLEM 1 — BFS Traversal ⭐⭐

Level-order traversal.

Uses:

Queue
Java Solution
import java.util.*;

class Main{

    static void bfs(int[][] graph,int start){

        boolean[] visited=new boolean[graph.length];

        Queue<Integer> q=new LinkedList<>();

        visited[start]=true;

        q.add(start);

        while(!q.isEmpty()){

            int node=q.poll();

            System.out.print(node+" ");

            for(int i=0;i<graph.length;i++){

                if(graph[node][i]==1 && !visited[i]){

                    visited[i]=true;

                    q.add(i);
                }
            }
        }
    }

    public static void main(String[] args){

        int[][] graph={

            {0,1,1,0},
            {1,0,1,1},
            {1,1,0,0},
            {0,1,0,0}
        };

        bfs(graph,0);
    }
}
GRAPH PROBLEM 2 — DFS Traversal ⭐⭐

Uses recursion.

Java Solution
class Main{

    static void dfs(int[][] graph,boolean[] visited,int node){

        visited[node]=true;

        System.out.print(node+" ");

        for(int i=0;i<graph.length;i++){

            if(graph[node][i]==1 && !visited[i]){

                dfs(graph,visited,i);
            }
        }
    }

    public static void main(String[] args){

        int[][] graph={

            {0,1,1,0},
            {1,0,1,1},
            {1,1,0,0},
            {0,1,0,0}
        };

        boolean[] visited=new boolean[graph.length];

        dfs(graph,visited,0);
    }
}
GRAPH PROBLEM 3 — MST Concept (Important Only Concept)

Rule:

pick smallest edge
avoid cycle
connect all nodes

Used in:

Prim's algorithm
Kruskal algorithm

Only concept required for TCS.

🎯 After Completing This Section

You now cover:

Arrays
Strings
HashMap
Prefix sum
Sliding window
Greedy
DP
Graph basics

This equals full Digital + strong Prime readiness.

Next step (recommended):

I prepare final 2-day rapid revision plan before your slot arrives so everything stays fresh.

u havent explained concepts of bsf, dfs and all i told u first give me complete info understastang of each topic

You’re right 👍 — earlier I gave implementations, but not the deep intuition behind BFS, DFS, Graph basics, MST, etc.
Now I’ll explain them from zero level, the way they’re expected for TCS Digital / Prime preparation.

This will be your complete conceptual foundation of Graphs (TCS level).

🧠 1️⃣ What is a Graph? (Start From Zero)

A graph is simply:

Nodes (points) + Edges (connections)

Example:

0 —— 1
|    |
2 —— 3

Here:

Nodes = 0,1,2,3
Edges = connections between nodes

Real-life examples:

Cities connected by roads
People connected in social networks
Computers connected in networks
🧠 2️⃣ Types of Graphs (Only What TCS Needs)
1. Undirected Graph
0 —— 1

Means:

0 ↔ 1 both directions allowed
2. Directed Graph
0 → 1

Means:

only 0 → 1 allowed
not 1 → 0
3. Weighted Graph
0 ——10—— 1

Edge has cost / distance / time

Used in:

Minimum spanning tree
Shortest path
🧠 3️⃣ Graph Representation Methods

Two ways:

Method 1: Adjacency Matrix

Example:

0 — 1
|   |
2 — 3

Matrix form:

0 1 1 0
1 0 1 1
1 1 0 0
0 1 0 0

Meaning:

graph[i][j] = 1 → edge exists
graph[i][j] = 0 → no edge

This is what most TCS questions use.

Method 2: Adjacency List (Advanced level)

Example:

0 → 1,2
1 → 0,2,3

Used in advanced problems.

Not required for NQT mostly.

🧠 4️⃣ BFS — Breadth First Search
Definition

BFS means:

Visit nodes level by level

Example graph:

0
| \
1  2
|
3

BFS order:

0 → 1 → 2 → 3

Level-wise visiting.

📦 BFS Uses

Used when question asks:

shortest path
minimum steps
minimum moves
nearest node
level traversal

Example problems:

shortest path in grid
minimum operations
friend circles
level traversal
🧠 BFS Logic (Very Important)

BFS uses:

QUEUE

Pattern:

1 add start node
2 mark visited
3 remove node from queue
4 visit neighbors
5 repeat
BFS Step-by-Step Example

Graph:

0 → 1,2
1 → 3

Start:

queue = [0]

Remove 0:

visit 1,2
queue = [1,2]

Remove 1:

visit 3
queue = [2,3]

Remove 2:

nothing new

Remove 3:

done

Traversal:

0 1 2 3
🧠 BFS Code Understanding (Simple Version)

Core logic:

Queue<Integer> q = new LinkedList<>();

visited[start] = true;
q.add(start);

while(!q.isEmpty())
{
 node = q.poll()

 visit neighbours
}

That’s the entire BFS idea.

🧠 5️⃣ DFS — Depth First Search
Definition

DFS means:

Go deep first
then backtrack

Example graph:

0
| \
1  2
|
3

DFS order:

0 → 1 → 3 → 2

Deep first, then return.

📦 DFS Uses

Used when question asks:

connected components
cycle detection
path existence
maze solving
tree traversal
🧠 DFS Logic

DFS uses:

RECURSION
(or stack)

Pattern:

visit node
go to neighbor
repeat
DFS Step-by-Step Example

Start:

0

Go deep:

0 → 1

Go deeper:

1 → 3

Backtrack:

3 done
return to 1

Then:

1 done
return to 0

Then:

0 → 2

Traversal:

0 1 3 2
🧠 DFS Code Logic

Core structure:

void dfs(node)
{
 visit node

 for neighbours
   dfs(neighbour)
}

That’s it.

🧠 BFS vs DFS Difference (Important Interview Table)
Feature	BFS	DFS
Structure	Queue	Stack / Recursion
Traversal	Level-wise	Depth-wise
Shortest path	✅ Yes	❌ No
Memory	Higher	Lower
Use case	Minimum distance	Connectivity
🧠 6️⃣ What is Minimum Spanning Tree (MST)?

Definition:

Connect all nodes
with minimum total edge cost
without forming cycles

Example:

0—1 (10)
0—2 (6)
0—3 (5)
2—3 (4)
1—3 (15)

Pick smallest edges:

2—3 = 4
0—3 = 5
0—1 = 10

Total:

19

That is MST.

📦 Where MST Appears in Questions

Typical TCS version:

connect cities with minimum road cost
connect computers with minimum cable cost
minimum wiring cost
minimum network cost

They rarely expect full algorithm implementation.

Mostly concept-based.

🧠 7️⃣ What is a Cycle?

Cycle means:

return back to starting node

Example:

0 → 1 → 2 → 0

Cycle exists.

MST must:

avoid cycles
🧠 8️⃣ When To Use BFS vs DFS in Exam

If question says:

minimum steps
minimum distance
shortest path

Use:

BFS

If question says:

check connectivity
explore all paths
detect cycle
count islands

Use:

DFS
🧠 9️⃣ Graph Problems Actually Asked in TCS NQT

Realistic list:

BFS traversal
DFS traversal
number of connected components
minimum spanning tree (rare)
grid shortest path (sometimes)

NOT asked:

Dijkstra
Bellman Ford
Floyd Warshall
Topological sort
🎯 What You Should Remember For Exam

Only memorize this:

Graph = nodes + edges
BFS = queue
DFS = recursion
MST = minimum cost connection without cycle

That’s already enough for Digital + Prim
 */
    }
}
