package org.example;


public class Main {
    public static void main(String[] args) {
        String s1= """
                bfueuf 
                efihiejro""";

        String s2 = new String("HELLO").intern();

        System.out.println(s2.intern()==s1.intern());
        System.out.println(s1.substring(2,5));
        s1 = s1.substring(2,5);
        s1=s1.concat("E"); // store in heap and referance
        System.out.println(s1);

        StringBuilder sb = new StringBuilder("HELLO");
        sb.append(" WORLD");
        sb.setCharAt(2, 'X');
        sb.delete(2,7);
        System.out.println(sb);


    }
}