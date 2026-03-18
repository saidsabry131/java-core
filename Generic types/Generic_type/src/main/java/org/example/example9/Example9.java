package org.example.example9;

public class Example9 {
    public static void main(String[] args) {
        A a=new A();
        System.out.println(a.m1(100));


        A.show(10.6);

        a.doSmth("100", String.class);

        Integer x= a.m3(100);

        String y= a.m3(100);

        String yy= a.m3("100");

//        double b1= (double) getBean("b1" );
//        double b2 = getBean("b2",Double.class);


        B<String> b=new B<>();

        b.a="kji";

        Integer vv= b.m(100);
        String vvv= b.m("100");

    }

    static Object getBean(String name)
    {
        return null;
    }

    static <E> E getBean(String name ,Class<E> c) // avoiding casting
    {
        return null;
    }


}
