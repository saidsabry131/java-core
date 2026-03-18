package org.example.overridingExample;

import java.io.IOException;

public  class A {
    static void  m()
    {
        System.out.println("parent");
    }

    Number n() throws Exception
    {
        return 10;
    }

}
