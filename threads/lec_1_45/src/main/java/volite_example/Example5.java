package volite_example;

public class Example5 {
    public static volatile int count = 0;
    public static void main(String[] args) throws InterruptedException {

        IncreamentThread t1 = new IncreamentThread();
        PrintingThread t2 = new PrintingThread();
        t1.start();
        t2.start();

    }
}
