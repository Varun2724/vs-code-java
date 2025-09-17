package collections.trees;

public class DFStree<E> {
    Node<E> root;
    static class Node<E>{
        E ele;
        Node<E> left, right;
        Node(E ele){
            this.ele = ele;
        }
   
    }
   

    public  void preOrder(Node<E> root){//Root, left, right
        if(root==null) return;
        System.out.println(root.ele + " ");
        preOrder(root.left);
        preOrder(root.right);
    }
    
    public  void postOrder(Node<E> root){// left, right, Root
        if(root==null) return;
       
        postOrder(root.left);
        postOrder(root.right);
        System.out.println(root.ele);
       
    }
    public  void inOrder(Node<E> root){//left, Root, right
        if(root==null) return;
       
        inOrder(root.left);
         System.out.println(root.ele + " ");

        inOrder(root.right);
       
    }
}
class treeDriver{
    public static void main(String[] args){

        DFStree <Character> tree = new DFStree<Character>();
        tree.root = new DFStree.Node<Character>('A');
        tree.root.left = new DFStree.Node<Character>('B');
        tree.root.right = new DFStree.Node<Character>('C');
        tree.root.left.left = new DFStree.Node<Character>('D');
        tree.root.left.right = new DFStree.Node<Character>('E');
        tree.root.right.left = new DFStree.Node<Character>('F');
        tree.root.right.right = new DFStree.Node<Character>('G');

        System.out.println("PreOrder : ");
        tree.preOrder(tree.root);

        System.out.println("postOrder : ");
        tree.postOrder(tree.root);

        System.out.println("Inorder : ");
        tree.inOrder(tree.root);

        


    }
}
