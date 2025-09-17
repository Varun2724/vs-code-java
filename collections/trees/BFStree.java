package collections.trees;
import java.util.LinkedList;
import java.util.Queue;

public class BFStree <E> {
   Node<E> root;
    static class Node<E>{
        E ele;
        Node<E> left, right;
        Node(E ele){
            this.ele = ele;
        }
    }
    public  void Order(Node<E> root){
        if (root == null ) return;
       Queue<Node<E>> queue = new LinkedList<>();
    queue.add(root);

    while (!queue.isEmpty()) {
        int levelSize = queue.size(); 

        for (int i = 0; i < levelSize; i++) {
            Node<E> tempNode = queue.poll();
            System.out.print(tempNode.ele + " ");

            if (tempNode.left != null) {
                queue.add(tempNode.left);
            }
            if (tempNode.right != null) {
                queue.add(tempNode.right);
            }
        }
    }
    }   
}
class treeDriver1{
    public static void main(String [] args){
        BFStree <Character> tree = new BFStree<Character>();
        tree.root = new BFStree.Node('A');
        tree.root.left = new BFStree.Node ('B');
        tree.root.right = new BFStree.Node('C');
        tree.root.left.left = new BFStree.Node('D');
        tree.root.left.right = new BFStree.Node('E');
        tree.root.right.left = new BFStree.Node('F');
        tree.root.right.right = new BFStree.Node('G');


        System.out.println(" BFS : _____");
        tree.Order(tree.root);
    }
}
