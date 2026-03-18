package org.example.CountDownExamples;

import java.applet.Applet;
import java.awt.*;

public class MyTest extends Applet {
    public void paint(Graphics g) {
        g.drawString("Hello World", 25, 25);
    }

    public static void main(String[] args) {
        MyTest applet = new MyTest();
        Frame frame = new Frame("My Applet in Frame");
        frame.add(applet);
        frame.setSize(300, 300);
        applet.init();
        applet.start();
        frame.setVisible(true);
    }
}
