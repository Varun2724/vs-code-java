package collections;
import java.util.*;

class NoSuchElementFoundException extends RuntimeException{
    NoSuchElementFoundException(String desc){
        super(desc);
    }
}
class  MyIndexOutOfBoundexception extends RuntimeException{
    MyIndexOutOfBoundexception(String desc){
        super(desc);
    }
}


public class MyLinkedList<E, Public> {
    Node<E> head;
    Node<E> tail;
    int indx;
    private class Node<E>{
        E ele;
        Node<E> next;
        public Node(E ele)
        {
            this.ele = ele;
        }

    }
    @Override
    Public String toString(){
        String op = "[";
        if(indx == 0){
            return"[]";

        }
        else{
            Node<E> currNode = head;
            while(currNode.next!=null)
            {
                op+=currNode.ele+" , ";
                currNode = currNode.next ;

            }
            op+=currNode.ele+"]";
        }
        return op;
    }
    public void add(E ele){
        Node<E> newNode = new Node<>(ele);
        if(head==null){
            head = newNode;
            tail = newNode;

        }else{
            Node<E> currNode = head;
            while(currNode.next!=null){
                currNode = currNode.next;
            }
            currNode.next = newNode;
            tail = newNode;

        }
        indx++;
    }

    public int size(){
        return indx;

    }
    public E getFirst(){
        if(indx ==0)
        throw new NoSuchElementFoundException("");
        return head.ele;

    }
    public E getlast()
    {
        if(indx == 0)
        throw new NoSuchElementFoundException(" ");
        return tail.ele;

    }
    public E removeFirst(){
        if(indx==0)
        throw new NoSuchElementFoundException(" ");
        E temp = head.ele;
        head = head.next;
        if(indx ==1) tail = null;
        indx--;
        return temp;
    }
    public E removeLast(){
        if(indx==0)
        throw new NoSuchElementFoundException(" ");
        E temp = tail.ele;
        Node<E> currNode = head;
        for(int i=0; i<size()-1;i++)
        {
            System.out.println(currNode.ele);
            currNode = currNode.next;

        }
        currNode.next = null;
        tail = currNode;
        if(indx==1) head = null;
        indx--;
        return ;

    }

    public void main()

    
}
///------------------------------------------------

