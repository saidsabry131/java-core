package org.example.interfaces.example2;

public class Example2 {
    public static void main(String[] args) {
        Playable piano = new Piano();

        piano.play();
        System.out.println(piano.x);
    }
}
