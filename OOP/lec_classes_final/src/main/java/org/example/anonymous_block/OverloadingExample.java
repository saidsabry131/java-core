package org.example.anonymous_block;

public class OverloadingExample {
    public static void main(String[] args) {
        int a = 10;
        String s = "Hello";
        double d = 20.5;

        test();
    }
    public static void test(int a, String s)
    {
        System.out.println("Integer and String parameters: " + a + ", " + s);
    }
    public static void test(String s, int a)
    {
        System.out.println("String and Integer parameters: " + s + ", " + a);
    }
    public static void test()
    {
        System.out.println("No parameters");
    }
    public static void test(int a)
    {
        System.out.println("Integer parameter: " + a);
    }
    public static void test(String s)
    {
        System.out.println("String parameter: " + s);
    }
    public static void test(double a)
    {
        System.out.println("double parameters: " + a );
    }
}
