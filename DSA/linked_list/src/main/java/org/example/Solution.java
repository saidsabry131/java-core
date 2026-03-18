package org.example;

public class Solution {
    public static ListNode<Integer> mergeTwoLists(ListNode<Integer> l1 ,ListNode<Integer> l2) {

        ListNode<Integer> tmp =new ListNode<>(1000 );
        ListNode<Integer> curr =tmp;
        while (l1 != null && l2 != null) {
               if(l1.getData()<= l2.getData())
               {
                   curr.setNext(l1);
                   l1=l1.getNext();

               }else {
                   curr.setNext(l2);
                   l2=l2.getNext();
               }
               curr=curr.getNext();
        }
        if(l1!=null)
        {
            curr.setNext(l1);
        }
        else {
            curr.setNext(l2);
        }
        return tmp;
    }

    public static void main(String[] args) {
        SinglyLinkedList<Integer> l1=new SinglyLinkedList<>(1);
        l1.append(2);
        l1.append(4);

        SinglyLinkedList<Integer> l2=new SinglyLinkedList<>(1);
        l2.append(3);
        l2.append(4);

       ListNode<Integer> x= mergeTwoLists(l1.getHead(),l2.getHead());
       l2.setHead(x);
       l2.traverse();

    }
}
