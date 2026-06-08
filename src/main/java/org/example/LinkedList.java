package org.example;

import java.sql.SQLOutput;
import java.util.Stack;

public class LinkedList {

    public static class Node {
        int data;     //value
         Node next;       //address of next node




        Node(int data){
            this.data = data;
            this.next = null;
        }

    }


    private static Node Head;


    //insert data into linked list

    public  static void insertData(int data){

        Node newNode = new Node(data);

        if(Head == null){
            Head = newNode;
        }else {
            Node temp = Head;
            while (temp.next!=null){
                temp = temp.next;
            }
            temp.next = newNode;
        }


    }


    //print linked list
     // printing number start to end
    public static void printList(){

        Node temp = Head;
        while(temp != null){
            System.out.print(temp.data + "->");
            temp = temp.next;
        }
        System.out.println("null");

    }

    //print linked list
    // printing end to start


    public static void printFromLast(){
        Stack<Integer> st = new Stack<>();
        Node temp = Head;

        while(temp !=null){
            st.push(temp.data);
            temp = temp.next;

        }
         while(!st.isEmpty()) {
             System.out.print(st.pop() + " <-");
         }
        System.out.println("start");
    }


    //LENGTH
    public static void length(){

        Node temp = Head;
        int length = 0;
        while(temp!=null){
            length+=1;
            temp = temp.next;
        }
        System.out.println(length);
    }


    //Add to begning
    public static void addAtHead(int data){
        Node newNode = new Node(data);
        Node prev;
        if(Head == null){
            Head =newNode;
        }
        prev=newNode;
        prev.next = Head;
        Head=prev;
    }

    public static void addToLast(int data){

        Node newNode = new Node(data);
        Node temp = Head;
        if(Head == null){
            Head = newNode;
        }
        while(temp.next != null){
            temp = temp.next;
        }
        temp.next=newNode;
    }

    //find middle number of list
    public static Node middleNo(){
            Node slow = Head;
            Node fast = Head;

            while (fast != null && fast.next != null) {
                slow = slow.next;       // move 1 step
                fast = fast.next.next;  // move 2 steps
            }
            return slow; // middle node
        }


        public static void main(String[] args) {
        LinkedList ll = new LinkedList();
        ll.insertData(5);
        ll.insertData(4);
        ll.insertData(6);
        ll.insertData(8);
        ll.insertData(3);

        ll.printList();
//        ll.printFromLast();
//        ll.length();
//        ll.addToLast(7);
//        ll.printList();
        ll.addAtHead(2);
        ll.printList();
//        ll.addToLast(7);
        ll.printList();
        ll.length();
            System.out.println("Middle element: " + ll.middleNo().data);
    }
}
