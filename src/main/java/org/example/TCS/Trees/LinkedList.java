package org.example.TCS.Trees;

import java.util.Stack;

class Node1{
    int val;
    Node1 next;

    Node1(int val){
        this.val =val;
    }
}
public class LinkedList {

    private static Node1 head;

    static void createNew(int val){
        Node1 newNode=new Node1(val);

        if(head ==null){
            head =newNode;
        }else{
            Node1 temp=head;
            while(temp.next !=null){
                temp =temp.next;
            }
            temp.next = newNode;
        }
    }

    static void display(){

        Node1 temp =head;
        if(temp == null){
            System.out.println("list is empty");
            return;
        }


        while(temp !=null){
            System.out.print(temp.val +" ");
            temp =temp.next;
        }
        System.out.println();
    }

    static void addNum(int val, int posNext){
        Node1 newNode = new Node1(val);

        if(head ==null){
            head = newNode;
        }

        Node1 temp=head;

        while(temp.val != posNext){
            temp =temp.next;
        }
        if(temp.next != null) {
            Node1 temp1 = temp.next;
            temp.next = newNode;
            newNode.val = val;
            newNode.next = temp1;
        }else{
            temp.next =newNode;
            newNode.val = val;
        }
    }

    static void addFirst(int val){
        Node1 newNode =new Node1(val);

        if(head ==null){
            head = newNode;
        }else{

            Node1 temp2 = newNode;
            temp2.next = head;
            temp2.val =val;
            head = temp2;
        }
    }

    static void addLast(int val){
        Node1 newNode =new Node1(val);

        if(head ==null){
            head = newNode;
        }else{

            Node1 temp =head;
            while(temp.next !=null){
                temp = temp.next;
            }
            temp.next =newNode;
        }
    }

    static void displayReverse(){
        Stack<Integer> st =new Stack<>();

        Node1 temp = head;
        while(temp !=null){
            st.push(temp.val);
            temp =temp.next;
        }

        System.out.println(st.peek());
        while(!st.isEmpty()){
            System.out.print(st.pop() +" ");
        }
    }

    public static void main(String[] args) {
        display();
        createNew(1);
        createNew(2);
        createNew(3);
        createNew(4);
        display();
        addNum(5,3);
        addNum(6,2);
        display();
        addFirst(0);
        display();
        addFirst(10);
        display();
        addLast(12);
        display();
        displayReverse();
    }
}
