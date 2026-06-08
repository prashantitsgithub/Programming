package org.example.TCS.infosys;

class TreeRobber{
    int val;
    TreeRobber left;
    TreeRobber right;

    TreeRobber(int val){
        this.val = val;
        this.left=null;
        this.right=null;
    }


}
public class TreeRobber3 {

    static TreeRobber root;
    public static void main(String[] args) {


        root = addVal(root,5);
        root = addVal(root,4);
        root =addVal(root,7);
        root =addVal(root,2);
        root =addVal(root,6);
        root =addVal(root,3);
        root =addVal(root,8);

        display(root);

    }



    static TreeRobber addVal(TreeRobber root,int val){

        if(root == null){
            return new TreeRobber(val);


        }
            if(val< root.val){
                root.left = addVal(root.left,val);

            }else{
                root.right = addVal(root.right,val);
            }

        return root;
    }


    static void display(TreeRobber root){

        if(root == null){
            return;
        }
        display(root.left);
        System.out.println(root.val);
        display(root.right);

    }
}
