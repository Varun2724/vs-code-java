package collections.trees;
import java.util.*;

public class DFS2 <E> {
    Node<E> root;
    static class Node<E>{
        E ele;
        Node<E> left, right;
        Node(E ele){
            this.ele = ele;
        }
     }
    public void preOrder(Node<E> root){
        if (root == null) return;
        System.out.print(root.ele+" ");
        preOrder(root.left);
        preOrder(root.right);
    }
    public void postOrder(Node<E> root){
        if (root == null) return;
        postOrder(root.left);
        postOrder(root.right);
        System.out.print(root.ele+" ");
       
    }
    public void inOrder(Node<E> root){
        if (root == null) return;
        inOrder(root.left);
        System.out.print(root.ele+" ");
        inOrder(root.right);      
    } 
}
class treeDriver2{
    public static void main(String [] args){
        DFS2 <Character> tree = new DFS2 <Character>();
        tree.root = new DFS2.Node<Character>('A');
        tree.root.left = new DFS2.Node<Character>('B');
        tree.root.left.left = new DFS2.Node<Character>('D');
        tree.root.left.left.left = new DFS2.Node<Character>('H');
        tree.root.left.right = new DFS2.Node<Character>('E');
        tree.root.left.right.left = new DFS2.Node<Character>('I');
        tree.root.right = new DFS2.Node<Character>('C');
        tree.root.right.left = new DFS2.Node<Character>('F');
        tree.root.right.right = new DFS2.Node<Character>('G');

        System.out.println("preorder");
        tree.preOrder(tree.root);
        System.out.println();
        System.out.println( "postorder");
        tree.postOrder(tree.root);
        System.out.println();
        System.out.println("inorder");
        tree.inOrder(tree.root);
    }
}
