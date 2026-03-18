package org.example;

import java.util.*;

public class SinglyLinkedList<T> {
    private ListNode<T> head;

    public SinglyLinkedList(T data)
    {
        this.head = new ListNode<>(data, null);
    }
    public void addFirst(T data){
        ListNode<T> newNode = new ListNode<>(data);
        newNode.setNext(head);
        head = newNode;

    }

    // insert using recursion
    public void insert(T data,int index)
    {
        head =insert(data,index,head);

    }
    private ListNode<T> insert(T data,int index,ListNode<T> node)
    {
        if(index==0)
        {
            ListNode<T> newNode =new ListNode<>(data,node);
            return newNode;
        }
       node.setNext( insert(data,index-1,node.getNext()));
        return node;
    }
    public void append(T data)
    {
        ListNode<T> current = head;
        ListNode<T> newNode = new ListNode<>(data);
        if(current==null)
        {
            head=newNode;
            return;
        }
        while(current!=null)
        {
            if(current.getNext()==null)
            {
                current.setNext(newNode);
                return;
            }
            current = current.getNext();
        }
    }
    public void traverse()
    {
        ListNode<T> current = head;
        while(current!=null)
        {
            System.out.print(current.getData()+"  ");
            current = current.getNext();
        }
        System.out.println();
    }
    public void traverse(ListNode<T> h)
    {
        ListNode<T> current = h;
        while(current!=null)
        {
            System.out.print(current.getData()+"  ");
            current = current.getNext();
        }
        System.out.println();
    }

    public ListNode<T> getHead() {
        return head;
    }

    public void setHead(ListNode<T> head) {
        this.head = head;
    }

    public ListNode<T> reverse(ListNode<T> head)
    {
        ListNode<T> dummy = new ListNode<>(null);
        ListNode<T> current = head;
        while(head != null)
        {
            ListNode<T> x= head.getNext();
            head.setNext(dummy);
            dummy=head;
            head=x;
        }
        return dummy;
    }

    public ListNode<Integer> middleNode(ListNode<Integer> head)
    {
        if(head ==null || head.getNext()==null)
        {
            return head;
        }
        ListNode<Integer> first=head;
        ListNode<Integer> second=head.getNext();
        while (first !=null && second!=null)
        {
            first =first.getNext();
            second =second.getNext().getNext();
        }

        return first;

    }

    public void deleteNode(ListNode<Integer> node)
    {
        ListNode<Integer> curr= (ListNode<Integer>) head;
        while (curr.getNext()!=null && curr.getNext().getData()!= node.getData())
        {
            curr=curr.getNext();
        }
        System.out.println("curr : "+curr.getData());
        ListNode<Integer> next=curr.getNext().getNext();
        System.out.println("next : "+next.getData());
        curr.getNext().setNext(null);
        curr.setNext(next);



    }
    public T deleteLast()
    {
        ListNode<T> curr=head;
        while(curr.getNext().getNext() !=null)
        {
            curr=curr.getNext();
        }
        T x = curr.getNext().getData();
        curr.setNext(null);
        return x;
    }
    public boolean iPalindrome(ListNode<T> head)
    {
        Stack<T> stack =new Stack<>();
        ListNode<T> curr=head;
        while(curr!=null)
        {
            stack.push(curr.getData());
            curr=curr.getNext();
        }
        curr =head;
        while(curr!=null && curr.getData()== stack.pop())
        {
            curr=curr.getNext();
        }
        return curr == null;

    }

    public ListNode<Integer> removeDuplicate(ListNode<Integer> h)
    {
        ListNode<Integer> s=h;
        ListNode<Integer> f =h.getNext();

        while(f!=null )
        {
            if(f.getData()!=s.getData())
            {
                s.setNext(f);
                s=f;
            }

            f=f.getNext();
        }
        s.setNext(null);

        return h;
    }

    public ListNode<Integer> removeDuplicate2(ListNode<Integer> h)
    {
        ListNode<Integer> curr = h;
        while (curr!=null &&curr.getNext()!=null)
        {
            if(curr.getData().equals(curr.getNext().getData()))
            {
                curr.setNext(curr.getNext().getNext());
            }else {
                curr = curr.getNext();
            }
        }

        return h;
    }

    public List<Integer> find(int []arr){
        HashMap<Integer,Integer> map = new HashMap<>();
        List<Integer> result = new ArrayList<>();
        for (int i = 0; i < arr.length; i++) {
            map.put(arr[i], map.getOrDefault(arr[i], 0) + 1);
        }

        System.out.println(map);
        return null;
    }
}
