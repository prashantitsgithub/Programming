package org.example.TCS.infosys_practice;


import java.util.*;

class Node{
    int value;
    Node left;
    Node right;

    Node(int value){
        this.value=value;
    }
}
public class practice1 {
    private static Node root;

    public static void main(String[] args) {
        Node n1 = new Node(10);
        n1.left = new Node(5);
        n1.right = new Node(15);
        n1.left.left = new Node(4);
        n1.left.right = new Node(8);
        n1.right.left=new Node(7);
        n1.right.left = new Node(9);
        root=n1;
        display(root);


        int [][]arr = {{1,1,0},{1,1,0},{0,0,1}};
        System.out.println("Count no of provinance");
        System.out.println(countIsland(arr));


        //print with start using bfs
        //4 1 0 3  2 5
        int mat[][] = {
                {0,1,1,0,0,0},
                {1,0,0,1,1,0},
                {1,0,0,0,0,1},
                {0,1,0,0,0,0},
                {0,1,0,0,0,0},
                {0,0,2,0,0,0}
        };
        path(mat,4);



        //find keys in locker
        System.out.println();
        ArrayList<List<Integer>> ll = new ArrayList<>(
                Arrays.asList(
                        Arrays.asList(1, 2),
                        Arrays.asList(3, 0, 1),
                        Arrays.asList(2),
                        Arrays.asList(0)
                )
        );

        System.out.println(findKey(ll,0));

        System.out.println("check path present or not");
        int graph[][] = {
                {0,1,0,0,0,0,0,0},
                {1,0,1,0,1,0,0,0},
                {0,1,0,1,0,0,0,0},
                {0,0,1,0,0,0,0,0},
                {0,1,0,0,0,0,0,0},
                {0,0,0,0,0,0,0,1},
                {0,0,0,0,0,0,0,1},
                {0,0,0,0,0,1,1,0}
        };

        System.out.println(canReach(graph,2,4));
    }


    static void display(Node root){
        if(root == null)
            return;


        Queue<Node> queue = new LinkedList<>();
        queue.add(root);
        while (!queue.isEmpty()){
            Node temp=queue.poll();
            System.out.println(temp.value);
            if(temp.left!=null) {
                queue.add(temp.left);
            }
            if(temp.right!=null) {
                queue.add(temp.right);
            }
        }
    }


    //BFS TO FIND NO. OF ILANDS
    static  int countIsland(int [][]arr){

        boolean []vis = new boolean[arr.length];
        int count =0;
        for(int i=0;i<arr.length;i++){
            if(!vis[i]){
               bfs(arr,i,vis);

                count++;
            }
        }
    return count;
    }

    private static void bfs(int[][] arr, int i, boolean[] vis) {
        vis[i] = true;
        Queue<Integer> queue= new LinkedList<>();
        queue.add(i);
        while(queue.size()>0){
            int front = queue.poll();
            for(int j=0;j< arr.length;j++){
                if(arr[front][j] == 1 && !vis[j]){
                    queue.add(j);
                    vis[j] = true;
                }
            }
        }
    }


    //find the path using bfs through 1 number
    static void path(int [][]mat,int start){

        boolean []vis = new boolean[mat.length];
        Queue<Integer> queue =new LinkedList<>();
        queue.add(start);
        vis[start] = true;
        while (queue.size()>0){
            int front = queue.poll();
            System.out.print(front +" ");
            for(int j=0;j<mat.length;j++){
                if(mat[front][j] == 1 && !vis[j]){
                    queue.add(j);
                    vis[j] = true;
                }
            }
        }
    }



    //Locker and Key
    static boolean findKey(List<List<Integer>> keys, int start){
        Queue<Integer> queue =new LinkedList<>();
        boolean []vis = new boolean[keys.size()];

        queue.add(start);
        vis[start] = true;

        while (queue.size()>0) {
            int front=queue.poll();
            for (int ele:keys.get(front)) {
                if(!vis[ele]){
                    queue.add(ele);
                    vis[ele]=true;
                }
            }
        }
        for(int i=0;i<vis.length;i++){
            if(!vis[i]){
                return false;
            }
        }
    return true;
    }



    //CHECK IF I CAN REACH FROM A->B OR NOT
    static boolean canReach(int [][]graph,int start, int end){

        boolean []vis = new boolean[graph.length];
        Queue<Integer> queue = new LinkedList<>();
        queue.add(start);
        vis[start] = true;

        while (!queue.isEmpty()) {
            int front = queue.poll();

            for (int i = 0; i < graph.length; i++) {
                if (graph[front][i] == 1 && !vis[i]) {
                    queue.add(i);
                    vis[i] = true;
                }
            }
        }
        if(vis[end] != true){
            return false;
        }
    return true;
    }
}
