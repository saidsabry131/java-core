package org.example.example8;

public class B implements A<String> {
    @Override
    public String m1() {
        return "";
    }

    @Override
    public void m2(String a) {
        System.out.println("a : "+a);
    }
//    @Override
//    public Object m1() {
//        return null;
//    }
//
//    @Override
//    public void m2(Object a) {
//        System.out.println("a : "+a);
//    }


//    @Override
//    public String m1() {
//        return "welcome";
//    }
//
//    @Override
//    public void m2(String a) {
//        System.out.println(" a : " +a);
//    }
}
