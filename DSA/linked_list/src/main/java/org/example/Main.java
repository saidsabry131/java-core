package org.example;

import java.util.LinkedList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
//        SinglyLinkedList<String > list = new SinglyLinkedList<>("First");
//        list.addFirst("Second");
//        list.addFirst("Third");
//        list.append("Fourth");
//        list.append("Fifth");
//        list.traverse();
//        System.out.println("Reversing the list:");
//        ListNode<String> reversedHead = list.reverse(list.getHead());
//        list.setHead(reversedHead);
//        list.traverse();
//
//        SinglyLinkedList<Integer> node = new SinglyLinkedList<>(1);
//        node.append(0);
//        node.append(1);
//        int a = 5; // 0000 0101
//        int b = 0 << 1; //
//
//        System.out.println(getDecimal(node.getHead()));
//        System.out.println(b);

        //
        SinglyLinkedList<Integer> test= new SinglyLinkedList<>(1);
        test.append(1);
        test.append(2);
        test.append(2);
        test.append(3);
        test.append(3);
        test.append(4);
        test.append(5);
        test.append(6);
        test.append(6);
        test.append(7);
//        test.insert(5,3);

        ;
        test.traverse(test.removeDuplicate2(test.getHead()));


        int num[]={4,3,2,7,8,2,3,1};
        System.out.println(test.find(num));

    }

    public static int getDecimal(ListNode<Integer> head)
    {
       ListNode<Integer> current= head;
        int result = 0;
        while(current!=null)
        {

           result = current.getData() | result << 1;
            current = current.getNext();
        }
        return result;
    }
}