package collections;
class CircularLL<E>{
    Node<E> head;
    Node<E> tail;
    int indx;
    private class Node<E>{
        Node<E> next;
        Node<E> prev;
        E ele;
        Node(Node<E> prev,E ele)
        {
            this.prev = prev;
            this.ele=ele;
        }
    }

    public void add(E ele)
    {
        Node<E> newNode=new Node<>(tail,ele);
        if(indx==0)
        {
            head=newNode;
            tail=newNode;
             head.next = head;   // first node points to itself
             head.prev = head;
        }
        else{
            tail.next=newNode;
            newNode.prev=tail;
            tail=newNode;
            tail.next=head;
            head.prev=tail;
        }
        indx++;
    }
    public String toString()
    {
        String data="[";
        if(indx==0)
        return "[]";
        else{
            Node<E> currNode=head;
            for(int i=0;i<size()-1;i++)
            {
                data+=currNode.ele+", ";
                currNode=currNode.next;
            }
            data+=currNode.ele;
        }
        return data+"]";
    }

    public int size()
    {
        return indx;
    }
}
public class CircularLinkedList {
    public static void main(String[] args) {
        CircularLL<Integer> cll=new CircularLL<>();
        cll.add(10);
        cll.add(20);
        cll.add(30);


        System.err.println(cll);
        
    }
}
