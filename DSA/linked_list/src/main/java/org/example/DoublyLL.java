package org.example;



public class DoublyLL<T>{
    private Node<T> head;
    private Node<T> tail;

    public DoublyLL() {
        head=null;
        tail=null;
    }

    public DoublyLL(Node<T> head) {
        this.head = head;
    }

    public void insertFirst(T data)
    {
        //1- create new node
        // 2- newnode-> next =head
        // 3- newnode -> prev =null
        // 4- head->prev = newNode
        // 5- head =newnode
        Node<T> newNode = new Node<>(data); //

        newNode.Next=head;
        newNode.prev=null;
        if(head!=null)
        {
            head.prev=newNode;
        }
        head=newNode;

    }
    public void append(T data)
    {
        Node<T> newNode = new Node<>(data);
        Node<T> curr = head;
        while (curr.Next!=null)
        {
            curr=curr.Next;
        }
        newNode.prev=curr;
        newNode.Next=null;
        curr.Next=newNode;
        curr=newNode;
    }
    public T deleteFirst()
    {
        T x= head.data;
        head.prev=null;
        head=head.Next;

        return x;
    }

    public T deleteItem(int x)
    {
        Node<T> curr=head;
        for (int i = 1; i < x; i++) {
            curr=curr.Next;
        }
        T xx = curr.Next.data;
        Node<T> next=curr.Next.Next;
        curr.Next=next;
        next.prev=curr;
        return xx;


    }

    public void traverse(Boolean t)
    {
        if(t)
        {
            Node<T> curr =head;
            while(curr!=null)
            {
                System.out.print(curr.data+" -> ");
                curr=curr.Next;
            }
            System.out.println();
        }else{
            Node<T> curr =head;
            while(curr.Next!=null)
            {
                curr=curr.Next;
            }

            while(curr!=null){
                System.out.print(curr.data+" -> ");
                curr=curr.prev;
            }
            System.out.println();
        }
    }





    private class Node<T> {
        Node<T> prev;
        Node<T> Next;
        T data;

        public Node(Node<T> prev, Node<T> next, T data) {
            this.prev = prev;
            Next = next;
            this.data = data;
        }

        public Node(T data) {
            this.data = data;
        }

        public Node(Node<T> head) {
            this.prev=this.Next=head;
        }
    }
}
