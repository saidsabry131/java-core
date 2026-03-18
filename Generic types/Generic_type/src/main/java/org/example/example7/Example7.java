package org.example.example7;

public class Example7 {
    public static void main(String[] args) {
        A<Integer,String> a =new B<String ,Integer>();

        ((B<String,Integer>)a) .g="100"; // casting

        a.x=100;
        a.g="xiha";

        A<Integer,String> a1=new B<>();


        C<?>  c = new C<>();



    }
}
