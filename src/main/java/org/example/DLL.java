package org.example;

public class DLL {

    public static class Node{
        Node prev;
        int data;
        Node next;

        Node(int data){
            this.data = data;
        }
    }

    private static Node Head;

    public static void insertToDll(int data){
        Node newNode = new Node(data);
        if(Head == null){
            Head = newNode;
        }

        Node temp = Head;
        while(temp.next!=null){
            temp = temp.next;
        }
        temp.next = newNode;
        newNode.prev = temp;


    }

    public static void print(){
        if(Head == null){
            return;
        }

        Node temp =Head;
        while(temp!=null){
            System.out.print(temp.data + "->");
            temp =temp.next;
        }
    }


    public static void main(String[] args) {
        DLL list = new DLL();
        list.insertToDll(1);
        list.insertToDll(2);
        list.insertToDll(6);
        list.insertToDll(5);

        list.print();
    }
}
