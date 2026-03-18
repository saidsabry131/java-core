package org.example.overridingExample;

import java.io.IOException;

public class B extends A{

    static   void m()
    {
        System.out.println("child ");
    }

    @Override
    Double n () throws IOException {
        return 5.5;
    }
}
