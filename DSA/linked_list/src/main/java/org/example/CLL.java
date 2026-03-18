package org.example;

public class CLL {
    public static void main(String[] args) {
        CircularLinkedList<Integer> ccl=new CircularLinkedList<>();
//        ccl.insertFirst(1);
//        ccl.insertFirst(2);
//        ccl.insertFirst(3);
//        ccl.insertFirst(4);
//        ccl.insertFirst(5);
        ccl.insert(100);
        ccl.insert(200);
        ccl.insert(300);
        ccl.append(1000);


        ccl.display();
    }
}
