package org.example.TCS.Trees;


class Node4{
    Node4 left;
    Node4 right;
    int val;

    Node4(int val){
        this.val=val;
    }
}
public class Trees1 {

    private static Node4 root;

    static void addTotree(int val){
        Node4 newNode =new Node4(val);

        Node4 temp = root;
        if(root ==null){
            root=newNode;
        }else if (val < temp.val){

            while(val < temp.val ){
                temp = temp.left;
            }
            temp.left = newNode;
        }
        else{

            while(val > temp.val ){
                temp = temp.right;
            }
            temp.right = newNode;
        }
    }



}
