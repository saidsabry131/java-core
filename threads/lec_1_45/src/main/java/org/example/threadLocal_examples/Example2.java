package org.example.threadLocal_examples;

public class Example2 {
    private final static ThreadLocal <Transaction> local =
            new ThreadLocal<>();
    public static void main(String[] args) {

    }
    void m1()
    {
        Transaction t = new Transaction();
        m2(t);
    }
    void m2(Transaction t)
    {
        // t
    }

    // to avoid passing transaction object in all methods
    void m3()
    {
        Transaction t = new Transaction();
        local.set(t); // bind transaction object with current thread
        m4();
    }
    void m4()
    {
        Transaction t = local.get(); // get transaction object binded with current thread
    }
}
class Transaction{ // database transaction

}
