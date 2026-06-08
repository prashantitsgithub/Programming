package org.example.TCS.Trees;

class Node2{
    int val;
    Node2 next;
    Node2 prev;

    Node2(int val){
        this.val = val;

    }
}

public class DoubleLinkedList {

    private static Node2 head;


    static void createNode(int val){
        Node2 newNode =new Node2(val);

        if(head == null){
            head = newNode;

            head.prev=null;
            head.next =null;

        }else{
            Node2 temp =head;
            while(temp.next !=null){
                temp = temp.next;
            }

            temp.next = newNode;
          
            newNode.prev = temp;   // <-- this is the missing line// <-- this is the missing line

        }

    }

    static void display(){
        if(head ==null){
            System.out.println("list is empty");
        }

        Node2 temp=head;
        while (temp!=null){
            System.out.print(temp.val +" ");
            temp= temp.next;
        }
        System.out.println();
    }


    static void displayReverse(){


        if(head==null){
            System.out.println("list empty");
            return;
        }


        Node2 temp =head;

        while(temp.next !=null){
            temp =temp.next;
        }


        while(temp.prev != null){
            System.out.print(temp.val + " ");
            temp = temp.prev;
        }
        System.out.print(temp.val); // print head
        System.out.println();
    }


    static void insertFirst(int val) {
        Node2 newNode = new Node2(val);

        if (head == null) {
            head = newNode;
        } else {
            newNode.next = head;   // new node points to old head
            head.prev = newNode;   // old head points back to new node
            head = newNode;        // update head to new node
        }
    }

    static void addAtMid(int val,int pos){
        Node2 newNode=new Node2(val);

        if(head==null){
            head=newNode;
        }else{
            Node2 temp =head;
            while(temp.val!=pos){
                temp=temp.next;
            }
            Node2 temp2=temp.next;
            temp.next=newNode;
            newNode.prev=temp;
            newNode.next=temp2;

        }

    }

    public static void main(String[] args) {
        createNode(1);
        createNode(2);
        createNode(3);
        createNode(4);
        createNode(5);

//        display();
//        displayReverse();
//        insertFirst(10);
//        display();
//        displayReverse();
        addAtMid(11,3);
        addAtMid(6,2);
        display();
    }
}
