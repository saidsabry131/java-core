package org.example;

public class DLL {
    public static void main(String[] args) {
        DoublyLL<Integer> doublyLL = new DoublyLL<>();
        doublyLL.insertFirst(1);
        doublyLL.insertFirst(2);
        doublyLL.insertFirst(3);
        doublyLL.insertFirst(4);
        doublyLL.insertFirst(5);
        doublyLL.append(10);

        doublyLL.traverse(true);
        doublyLL.traverse(false);
//        System.out.println(doublyLL.deleteFirst());
        System.out.println(doublyLL.deleteItem(2));
        doublyLL.traverse(true);
    }
}
