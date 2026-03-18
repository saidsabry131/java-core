package volite_example;

public class IncreamentThread extends Thread{
    public void run()
    {
        try{
            while (true)
            {
                Example5.count++;
                Thread.sleep(500);
            }
        }catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
