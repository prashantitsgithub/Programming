package org.example.TCS.Trees;

class Pnode{
    int val;
    Pnode left;
    Pnode right;

    Pnode(int val){
        this.val=val;
        this.left=null;
        this.right=null;
    }
}
public class Infosys {
private static Pnode root;

    public static void main(String[] args) {
        add(5);
        add(3);
        add(8);
        add(12);
        add(2);
        add(4);
        add(18);
        add(1);
        display(root);
        findParent(root,12);

        // find parent
        Integer parent = findParent1(root, 17);
        if (parent == null) {
            System.out.println("Not found");
        } else {
            System.out.println(parent);
        }

    }


    static Pnode insert(Pnode root,int val){

        if(root == null){
            return new Pnode(val);
        }

        if(val<= root.val) {
            root.left = insert(root.left, val);
        }
        if(val> root.val)  {
            root.right = insert(root.right, val);
            }

    return root;
    }

    static void add(int val){
        root = insert(root,val);
    }


    static void display(Pnode root){
        if(root ==null) {
            return;
        }

        System.out.println(root.val);
        display(root.left);
        display(root.right);
    }
    static void findParent(Pnode root,int val){
        if(root == null ){
            return;
        }

        if(root.val == val) {
            System.out.println("-1");
            return;
        }

        if(root.left!=null) {
            if (root.left.val == val) {
                System.out.println(root.val);
                return;
            }
            findParent(root.left, val);
        }

        if(root.right!=null) {
            if (root.right.val == val) {
                System.out.println(root.val);
                return;
            }
            findParent(root.right, val);
        }
    }


    //another way to find the parent root

    static Integer findParent1(Pnode root, int val) {
        if (root == null) return null;

        if (root.val == val) return -1; // root has no parent

        if (root.left != null) {
            if (root.left.val == val) return root.val;
            Integer leftResult = findParent1(root.left, val);
            if (leftResult != null) return leftResult;
        }

        if (root.right != null) {
            if (root.right.val == val) return root.val;
            Integer rightResult = findParent1(root.right, val);
            if (rightResult != null) return rightResult;
        }

        return null; // not found
    }

}
