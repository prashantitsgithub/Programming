package org.example.TCS.Trees;

class Node{
    int val;
    Node next;


    Node(int val){
        this.val = val;
    }
}



public class BinaryTree {
    private static Node root;
    static void createNode(int val){
        Node newNode = new Node(val);
        if(root ==null) {
            root = newNode;
        }else {
            Node temp = root;

            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = newNode;
        }
        System.out.println(root.val+" inserted");
    }

    static  void display(){

        Node temp =root;
        if(temp ==null){
            System.out.println("list is empty");
            return;
        }

        while(temp !=null){
            System.out.println(temp.val);
            temp =temp.next;
        }
    }


    public static void main(String[] args) {

        createNode(1);
        createNode(2);
        createNode(3);
        display();
    }
}
