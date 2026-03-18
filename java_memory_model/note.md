# each thread has own stack
# An object may contain methods and these methods may contain local variables. These local variables are also stored on the thread stack
even if the object the method belongs to is stored on the heap.

# When a method is called, a new stack frame is created on the thread stack. This stack frame contains the local variables of the method and the parameters passed to the method.
When the method returns, the stack frame is popped off the stack and the local variables are discarded.

# stack => store local variables and method calls
# stack frame => each method call creates a new stack frame , and store local variables and parameters

![img.png](img.png)

![img_1.png](img_1.png)

# member fields of class are stored in heap
![img_2.png](img_2.png)

# volatile keyword => prevent caching of variable value by thread => visibility
![img_5.png](img_5.png)
![img_4.png](img_4.png)



![img_3.png](img_3.png)


The volatile keyword is used to ensure visibility of changes to variables across threads. When a variable is declared volatile, it means:

Read and write operations go directly to main memory — not to CPU caches.
Changes made by one thread are immediately visible to others.
When to use volatile ?
Use volatile when:

You’re working with a single variable that is read and written by multiple threads.
The variable is not dependent on its previous value.
The operations on the variable are atomic (like boolean, int assignments).

# synchronized keyword => for visibility and atomicity and mutual exclusion
The synchronized keyword is a tool for mutual exclusion and visibility. It ensures that:

Only one thread can execute a synchronized block/method at a time.
Changes made by a thread inside a synchronized block are flushed to main memory before it exits, and loaded from memory before another thread enters.

When to use synchronized ?
Use synchronized when:

You need to lock access to critical sections to avoid race conditions.
You’re working with multiple operations or compound actions (e.g. x++).
You want both atomicity and visibility.

# memory 
![img_6.png](img_6.png)

![img_7.png](img_7.png)