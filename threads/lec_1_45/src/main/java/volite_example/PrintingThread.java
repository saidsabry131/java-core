package volite_example;

public class PrintingThread extends Thread{
    public void run()
    {
        try{
            while (true)
            {
                System.out.println("Count value: " + Example5.count);
                Thread.sleep(500);
            }
        }catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
