package org.example;

public class CircularLinkedList<T> {
    private Node<T> head;
    private Node<T> tail;

    private class Node<T>{
        T data;
        Node<T> next;

        public Node(T data, Node<T> next) {
            this.data = data;
            this.next = next;
        }

        public Node() {
        }

        public Node(T data) {
            this.data = data;
        }
    }

    public void insertFirst(T data)
    {
        Node<T> node = new Node<>(data);
        if(head==null)
        {
            head=tail=node;
        }


        node.next=head;
        tail.next=node;
        tail=node;
    }

    public void insert(T data)
    {
        Node<T> node = new Node<>(data);
        if(head==null)
        {
            node.next=node;
            head=node;
        }else {
            Node<T> curr=head;
            while(curr.next!=head)
            {
                curr=curr.next;
            }
            node.next=head;
            curr.next=node;
            head=node;
        }



    }
    public void append(T data)
    {
        Node<T> node = new Node<>(data);
        Node<T> curr= head;
        if(head!=null) {
            do {
                curr = curr.next;
            }while (curr.next!=head);
            node.next=head;
            curr.next=node;
            head=node;
        }

    }

    public void display()
    {
        Node<T> curr=head;
        if(head!=null)
        {
            do{
                System.out.print(curr.data+" -> ");
                curr=curr.next;
            }while (curr!=head);
        }
        System.out.println();
    }
}
