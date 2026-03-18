package org.example.strem_part2;

public class Test {
    int x;

    public Test() {
    }

    public Test(int x) {
        this.x = x;
    }

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    @Override
    public String toString() {
        return "Test{" +
                "x=" + x +
                '}';
    }
}
