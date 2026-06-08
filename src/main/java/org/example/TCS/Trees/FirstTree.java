package org.example.TCS.Trees;


import java.util.*;
import java.util.LinkedList;

class TreeNode{
    TreeNode left;
    TreeNode right;
    int val;

    TreeNode(int val){
        this.val =val;
        this.left=null;
        this.right=null;
    }
}
public class FirstTree {

    private static TreeNode root;

    static TreeNode insert(TreeNode root, int val){

        if(root == null){
            root =new TreeNode(val);
        }

        if (val < root.val) {
            root.left = insert(root.left, val);

        } else if (val> root.val) {
            root.right = insert(root.right,val);

        }

        return root;
    }

    //while adding into three give only one value no need to give root every time thats why we used add(val);
    static  void add(int val){

        root = insert(root,val);
    }

//T0 DISPLAY THE TREE WITH PARENT AND CHILD
    static void display(TreeNode root){

        if(root ==null){
            return;
        }

        System.out.print(root.val +"->");
        if(root.left !=null) System.out.print(root.left.val +" ");
        if(root.right !=null) System.out.println(root.right.val +" ");
        System.out.println();

        display(root.left);
        display(root.right);
    }



    static int count=0;
    //COUNT NO. OF NODE ARE PRESENT IN THAT
        static int countNode(TreeNode root){

//        if(root ==null){
//            return;
//        }
//
//        if(root != null){
//            count++;
//        }
//            if(root.left !=null) countNode(root.left);
//            if(root.right !=null) countNode(root.right);

            if(root ==null){
                return 0;
            }

            return 1+countNode(root.left)+countNode(root.right);
        }


//SUM OF ALL THE ELEMENTS PRESENT IN THE TREE

        static int sumOfAllNodes(TreeNode root) {
            if (root == null) {
                return 0;
            }

            return root.val + sumOfAllNodes(root.left) + sumOfAllNodes(root.right);
        }


 // TO FIND THE MAXIMUM ELEMENT PRESENT IN THE TREE

       static int maxElement(TreeNode root){
            if(root == null){
                return Integer.MIN_VALUE;
            }

            int a = root.val;
            int b= maxElement(root.left);
            int c =maxElement(root.right);
            return Math.max(a,Math.max(b,c));
            /*
            return Math.max(root.val, Math.max(maxElement(root.left), maxElement(root.right));
             */

       }


       //   TO FIND HEIGHT OF THE TREE
    static int heightOfTree(TreeNode root){
            // we will ignore the last nodes because height start from 0
            if(root ==null){

                return 0;
            }
        //because height start from 0 so
            if(root.right ==null && root.left ==null)
                return 0;

            return 1+ Math.max(heightOfTree(root.left),heightOfTree(root.right));
    }



    //IN-ORDER

    //IN-ORDER

    static void inOrderPrint(TreeNode root){

        if (root ==null){
            return;
        }


        inOrderPrint(root.left);
        System.out.print(root.val +" ");
        inOrderPrint(root.right);

    }
    //PRE ORDER TRAVERSAL
    static void preOrderPrint(TreeNode root){

         if (root ==null){
             return;
         }

        System.out.print(root.val +" ");
        preOrderPrint(root.left);
        preOrderPrint(root.right);
    }

    //POST-OREDER
    static void postOrderPrint(TreeNode root){

        if (root ==null){
            return;
        }


        postOrderPrint(root.left);
        postOrderPrint(root.right);
        System.out.print(root.val +" ");
    }


    //PRINT ELEMENT PRESENT AT Nth LEVEL

    static void nthLevels(TreeNode root, int n){
            if(root == null){
                return;
            }

            if(n == 1) {
                System.out.print(root.val + " ");
                return;
            }

        nthLevels(root.left,n-1);
        nthLevels(root.right, n-1);
    }


    //BFS ON TREE
    static void bfs(TreeNode root){
        Queue<TreeNode> queue = new LinkedList<>();

        if(root != null)
            queue.add(root);

        while(queue.size() >0){
            TreeNode temp = queue.peek();

            if(temp.left !=null)
                queue.add(temp.left);
            if(temp.right !=null)
                queue.add(temp.right);

            System.out.print(queue.peek().val +" ");
            queue.poll();

        }
        
    }


    // print from last to root from left and then from right side
    private static void printPathsHelper(TreeNode node, List<Integer> path) {
        if (node == null) return;

        // Add current node to path
        path.add(node.val);

        // If leaf node → print path
        if (node.left == null && node.right == null) {
            // Print path from leaf back to root
            for (int i = path.size() - 1; i >= 0; i--) {
                System.out.print(path.get(i) + (i == 0 ? "" : ","));
            }
            System.out.println();
        }

        // Recurse left and right
        printPathsHelper(node.left, new ArrayList<>(path));
        printPathsHelper(node.right, new ArrayList<>(path));
    }



    //PRINT MAX FIRST FROM LEFT USING HEAP
    public static void maxWithHeap(TreeNode root){
            if(root ==null){
                return;
            }
            //MIN HEAP
        //PriorityQueue<Integer> minHeap = new PriorityQueue<>();
            //MAX HEAP
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());


            int n=root.val;
            maxHeap.add(n);
        maxWithHeap(root.left);

        while(!maxHeap.isEmpty()){
            System.out.print(maxHeap.poll() +" ");
        }

    }


    //INVERT  THE TREE LIKE MIRROR

    public static TreeNode invertTree(TreeNode root) {
        if (root == null) {
            return null;
        }

        // Swap left and right
        TreeNode temp = root.left;
        root.left = root.right;
        root.right = temp;

        // Recursively invert subtrees
        invertTree(root.left);
        invertTree(root.right);

        return root;
    }



    //PRINTING NUMBER IN LEVEL WISE LEFT->RIGHT
    public static void levelOrder1(TreeNode root, int n){
            if(root == null)
                return;

        if(n ==1){
            System.out.print(root.val +" ");
            return;
        }

        levelOrder1(root.left,n-1);
        levelOrder1(root.right , n-1);
    }


    //PRINTING NUMBER IN LEVEL WISE RIGHT ->LEFT
    public static void levelOrder2(TreeNode root, int n){
        if(root == null)
            return;

        if(n ==1){
            System.out.print(root.val +" ");
            return;
        }

        levelOrder2(root.right , n-1);
        levelOrder2(root.left,n-1);

    }


    public static void main(String[] args) {

        List<Integer> path = new ArrayList<>();
        add(10);
        add(5);
        add(13);
        add(4);
        add(7);
        add(12);

        display(root);
//        System.out.println(countNode(root));
//        System.out.println(sumOfAllNodes(root));
//        System.out.println(maxElement(root));
//        System.out.println(heightOfTree(root));

//        System.out.println("IN-ORDER");
//        inOrderPrint(root);
//        System.out.println();
//
//        System.out.println("PRE-ORDER");
//        preOrderPrint(root);
//        System.out.println();
//
//        System.out.println("POST-ORDER");
//        postOrderPrint(root);
//        System.out.println();
//
//        //I want to print element present @ 2nd level
//        nthLevels(root,2);
//        System.out.println();
//
//        bfs(root);


// print from last to root from left and then from right side
 //       printPathsHelper(root, path);


//        maxWithHeap(root);

        //  iNVERT VALUE (MIRROR VALUES)
        /*
        root = invertTree(root);
        System.out.println("After invert");
        preOrderPrint(root);


         */

        //PRINTING ALL NUMBERS PRESENT IN THE TREE LEVELWISE  LEFT->RIGHT
        int height = heightOfTree(root) + 1;
        for(int i=1;i<=height;i++){
            levelOrder1(root,i);
            System.out.println();
        }

        System.out.println();

        //PRINTING ALL NUMBERS PRESENT IN THE TREE LEVELWISE  RIGHT->LEFT
        for(int i=1;i<=height;i++){
            levelOrder2(root,i);
            System.out.println();
        }


        System.out.println();
        //ZIG-ZAG LEVEL ORDER TRAVERSAL(SAME AS ABOVE LEVEL ORDER TRAVERSAL ONLY CHANGE IN
        // IF LEVEL IS ODDth THEN PRINT LEFT->RIGHT ELSE  RIGHT->LEFT

        for(int i=1;i<=height;i++){
            if(i%2 == 0) {
                //right->left
                levelOrder2(root, i);
                System.out.println();
            }else{
                //left->right
                levelOrder1(root,i);
                System.out.println();
            }
        }

    }

}
