package org.example;

import java.util.Stack;

// Online Java Compiler
// Use this editor to write, compile and run your Java code online
class Node{
    int value;
    Node next;

    Node(int value){
        this.value = value;
        this.next=null;
    }
}



class Main {

    private static Node head;
    public static void main(String[] args) {
       Main ll = new Main();
       ll.insertIntoList(1);
        ll.insertIntoList(2);
        ll.insertIntoList(3);
        ll.insertIntoList(4);
        ll.insertIntoList(5);
        ll.display();
        ll.stack();


    }

    public static void insertIntoList(int value){
        Node newNode = new Node(value);

        if(head == null){
            head = newNode;
        }else{
            Node temp = head;
            while(temp.next!=null){
                temp = temp.next;
            }
            temp.next = newNode;
        }

    }



    public static void display(){

        Node temp = head;
        while(temp!=null){
            System.out.print(temp.value + "->");
            temp = temp.next;
        }
    }


    public static void stack(){
        Stack<Integer> stack = new Stack<>();

        Node temp = head;
        while(temp!=null){
            stack.push(temp.value);
            temp = temp.next;
        }

        while (stack.size()!=0){
            System.out.print(stack.pop() +"<-");
        }
    }

}