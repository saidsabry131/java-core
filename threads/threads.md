# threads 
jvm has own threads like garbage collector is separate thread
the one threads that runs the main method is called main thread
![img.png](img.png)
dt => the time of start thread and the time of starting the thread
# why multithreading is difficult 
you dont know which thread will run first
sometime difficult to understand and debug
sometimes difficult to develop and test

# start vs run method
run() => the main method of the thread that overrides the run method , what the thread will do
start() => starts the thread, to want your thread execution

# thread life cycle
1- new => thread is created but not started
2- runnable => thread is ready to run, but not running yet =>start()
الـ thread بيدخل في قائمة الانتظار للـ CPU، لكن لسه ما بدأش تنفيذ فعلي
3- running => thread is running, executing the run method
4- blocked => thread is waiting for a resource, like waiting for IO operation to finish
5- terminated => thread has finished execution, the run method has completed
![img_1.png](img_1.png)
#  evenNumbersThread.run();// This will not start a new thread, it will run in the main thread

![img_2.png](img_2.png)

# runnable interface => has only one method run()   
# methods of thread class
1- join() => wait for the thread to finish, it blocks the current thread until the thread finishes , it is way of synchronization

# setPriority(0 to 10) => 0 to 10 , is only advice JVM  and it not way to control the thread execution
✅ هي فقط "اقتراح" أو "نصيحة" (Hint) تقدمها لـ JVM ونظام التشغيل (OS scheduler).

يعني:

JVM أو الـ OS قد يختار تجاهل هذه الأولوية.

تحديد أولوية عالية لا يعني بالضرورة أن الـ thread سينفذ فورًا.

السلوك يختلف حسب النظام الأساسي (Windows vs Linux vs macOS).

not use it in real scenarios, it is not reliable

# producer and consumer approach
we have resource that is use by multiple threads
one thread is producer and the other is consumer
# producer => produces data and put it in a queue
# consumer => consumes data from the queue
![img_3.png](img_3.png)


# Synchronization =synchronize the action of multiple threads and make sure that only one thread can access the resource at a given point in time
join() => one way of synchronization

synchronization uses  implicit locks to control access to the resource
![img_5.png](img_5.png)
![img_4.png](img_4.png)

synchronized block => one thread can access the block at a time
method synchronized => only one thread can access the method at a time

![img_6.png](img_6.png)

![img_7.png](img_7.png)

# monitor => which thread has the lock , take the lock and release the lock
![img_8.png](img_8.png)


# busy waiting => thread is waiting for a resource and keep checking for the resource
process synchronization technique where the process waits and continuously keeps on checking for the condition to be satisfied before going ahead with its execution.
Busy Waiting is also known as busy looping or spinning. The condition that is to be checked is the entry condition to be true such as availability of a resource or lock in the computer system.

# when bucket is full , producer will wait and keep checking if the bucket is not full
# when bucket is empty , consumer will wait and keep checking if the bucket is not empty

# مشاكل Busy Waiting

يستهلك CPU بلا داعي: الـ Thread يفضل يلف في while loop.

أداء ضعيف مع أن فيه طرق أفضل (زي wait() و notify()).

مش scalable: لو عندك أكتر من Producer/Consumer → الدنيا تبقى أسوأ.

# wait() => thread will wait until notify() or notifyAll() is called
# the monitor is responsible for managing the wait set and the notify set
![img_11.png](img_11.png)
wait() & notify() never use it outside synchronized block or method 
call it through monitor or lock
![img_9.png](img_9.png)

![img_10.png](img_10.png)

when we’ve executed synchronized instance method for the given object
when we’ve executed the body of a synchronized block on the given object
by executing synchronized static methods for objects of type Class
Note that only one active thread can own an object’s monitor at a time.

calling wait() forces the current thread to wait until some other thread invokes notify() or notifyAll() on the same object.

For this, the current thread must own the object’s monitor

# when call notify() the JVM that decides which thread to wake up
الـ wait set مش مرتب بالضرورة (مش شرط FIFO).

الـ JVM ممكن تختار أي Thread بشكل عشوائي أو بناءً على implementation-specific policy (زي بعض JVMs اللي بتمشي تقريبًا بـ FIFO، لكن مش مضمونة).

بعد ما يتصحى، الـ Thread بيروح من حالة WAITING → BLOCKED علشان يحاول ياخد الـ lock.

ممكن يفضل مستني شوية لو الـ lock مش متاح (لسه ماسكه Thread تاني).

# notifyAll() => wakes up all the threads that are waiting on the object's monitor

# volatile keyword => used to make sure that the value of the variable is always read from the main memory and not from the thread cache
# changes are transfer directly to main memory
# volatile not use to solve race condition
![img_12.png](img_12.png)

# synchronized  keyword
# when use it void synchronized method() => only one thread can access the method at a time
# the monitor is hidden is became the instance of class => synchronized/* this  */ void b()

![img_13.png](img_13.png)

![img_14.png](img_14.png)

# synchronized not use in interface methods
# because interface methods are abstract and not have body
# but in java 8 we can use it in default and static methods
![img_15.png](img_15.png)

# static synchronized method => the monitor is the class object
![img_16.png](img_16.png)

# deadlock => two or more threads are waiting for each other to release the resource

![img_18.png](img_18.png)

![img_17.png](img_17.png)

# executor services => high level multithreaded framework of jdk =>  manage the thread pool and the thread life cycle
# thread pool => collection of threads that are used to execute tasks
# you just create tasks and through it to the executor service

you did not create a new thread for each task
you use runnable or callable interface to define the task
![img_19.png](img_19.png)

![img_20.png](img_20.png)

# shutdown() => stop accepting new tasks and finish the existing tasks
# shutdownNow() => stop accepting new tasks and stop the existing tasks
![img_21.png](img_21.png)

![img_22.png](img_22.png)

# execute() vs submit()
![img_23.png](img_23.png)

# Execute Method: This function executes the given command at some time in the future. The command may execute in a new thread, in a pooled thread, or in the calling thread,
at the discretion of the Executor implementation. This method is a void method meaning it doesn't return any function. Once the task is assigned in the execute() method, we won't get any response and we can forget about the task.

# Submit Method: This function executes the given command at some time in the future. The command may execute in a new thread, in a pooled thread, or in the calling thread, at the discretion of the Executor implementation.
Unlike the execute method, this method returns a future. In Java, the future represents the result of an asynchronous computation.
The future object is used to handle the task after the execution has started. Therefore, when we need the result of the execution, then we can use the submit() method of the future object.
In order to get the result, we can use the get() methods on the Future.
The get() method returns an object if we call the get() method before the task has completed, it will block until the result is ready and may throw checked exception or if the task is completed, then the future object holds a result which is returned which can then be used later


![img_24.png](img_24.png)

# callable interface => similar to runnable interface but it can return a value and can throw checked exception
![img_25.png](img_25.png)

# cachedThreadPool => refers to a thread-pool implementation that dynamically creates threads as needed but also reuses idle threads — combining flexibility with resource reuse.
# doesnt store all the threads but keeps them for a period of time 60 seconds , increasing with increase tasks and decreasing with decrease tasks
![img_26.png](img_26.png)

# newWorkStealingPool() => creates a thread pool that uses all available processors as its target parallelism level
![img_27.png](img_27.png)

# sceduledExecutorService => allows you to schedule tasks to run after a delay or to execute periodically
# scheduleAtFixedRate(r, initialDelay, period, timeUnit) => executes the task at a fixed rate
# starting the task its count down the seconds and after the period it will execute the task again
![img_28.png](img_28.png)
![img_31.png](img_31.png)
# fixed delay => after the task is executed it will wait for the period and then execute the task again
it count down the seconds after the task is executed
![img_32.png](img_32.png)
![img_30.png](img_30.png)
# scheduleWithFixedDelay vs scheduleAtFixedRate
![img_29.png](img_29.png)

# FORK JOIN =>
forkJoinPool  => thread pool for fork/join tasks

       fork => split task into smaller tasks recursively until manageable size
       join => combine results of smaller tasks

       task => t1(t1.1,t1.2), t2(t2.1,t2.2)

         RecursiveAction => no return value => equal to Runnable
         RecursiveTask => return value => equal to Callable

# invoke() => start the task and wait for the result
# invokeAll() => start multiple tasks and wait for all of them to finish
![img_33.png](img_33.png)

# t1.fork() 
# t2.fork()
# t1.join() + t2.join()

![img_34.png](img_34.png)

# t1.fork()
# t2.compute()  + t1.join() => execute in the current thread


![img_35.png](img_35.png)
![img_36.png](img_36.png)

![img_37.png](img_37.png)

f1.fork() — schedules computation of Fib(n-1) in another thread (if available).

f2.compute() — computes Fib(n-2) in the current thread.

f1.join() — blocks until the forked task (f1) finishes and returns the result.

This pattern (fork one side, compute the other, then join) is the most efficient because it:

avoids forking both sides (which can explode thread creation),

allows work-stealing, and

keeps one thread busy while others handle forked tasks.

![img_38.png](img_38.png)
# Blocking Object => because block threads => Semaphore
![img_39.png](img_39.png)

t3 cannot enter to block because t1 take the  monitor also the t3 in different method
T3 cannot enter the synchronized block because T1 has already acquired the monitor, even though T3 is executing a different method.

الثريد T3 مش هيقدر يدخل البلوك الـ synchronized
لأن T1 واخد القفل (monitor) بتاع نفس الكائن،
حتى لو T3 بينفذ ميثود مختلفة (n() بدلاً من m())،
الاتنين بيستخدموا نفس this وبالتالي نفس الـ monitor.

![img_40.png](img_40.png)

# if i want to make two thread or more enter to the block 

# semaphores => allow threads to be active in specific block of code 
# semaphore(Nthread,fair) => fair boolean if true take next thread with same order FIFO

# no fair semaphores may make thread starvation 
# THREAD STARVATION
![img_41.png](img_41.png)

![img_42.png](img_42.png)

![img_43.png](img_43.png) 

# Read write locks 
# ReentrantReadWriteLock => allow multiple threads to read the resource but only one thread can write the resource
The read lock may be held simultaneously by multiple reader threads, so long as there are no writers. The write lock is exclusive.

A read-write lock allows for a greater level of concurrency in accessing shared data than that permitted by a mutual exclusion lock.
It exploits the fact that while only a single thread at a time (a writer thread) can modify the shared data, in many cases any number of threads can concurrently read the data (hence reader threads). In theory, the increase in concurrency permitted by the use of a read-write lock will lead to performance improvements over the use of a mutual exclusion lock.
In practice this increase in concurrency will only be fully realized on a multi-processor, and then only if the access patterns for the shared data are suitable.

![img_44.png](img_44.png)

![img_45.png](img_45.png)

![img_46.png](img_46.png)

# read locks => can execute multiple threads at the same time
# write locks => synchronized any write lock or read lock =>can execute only one thread at a time

![img_47.png](img_47.png)

# locks vs synchronized
![img_48.png](img_48.png)

Synchronized blocks must be contained within a single method.
lock.lock() and lock.unlock() can be called from different methods.

🔹 الشرح بالعربي:
البلوك المتزامن (synchronized) لازم يكون جوه نفس الميثود، يعني ماينفعش تبدأه في مكان وتفكه في مكان تاني.
أما في الـ Lock تقدر تعمل lock.lock() في ميثود وتعمل lock.unlock() في ميثود تانية — عندك تحكم كامل.

🧠 مثال:

// Not possible with synchronized
public synchronized void start() { }  // lock here
public synchronized void stop() { }   // can't unlock separately

// Possible with Lock
lock.lock();
methodA();
lock.unlock();

2- ock.lock() and lock.unlock() provides the same visibility and happens-before guarantees as entering and exiting a synchronized block

🔹 الشرح بالعربي:
الـ lock() و unlock() بيضمنوا نفس مستوى الأمان في الذاكرة (memory visibility) زي synchronized.
يعني التغييرات اللي بتحصل داخل القفل تكون مرئية لباقي الثريدات بعد ما القفل يتحرر، بالضبط زي synchronized.

🧠 بمعنى:
لو ثريد عدّل على متغير جوه lock.lock() ... unlock()، أي ثريد تاني هياخد القفل بعده هيشوف آخر القيم الصح، مش القديمة.

3- Synchronized blocks are always reentrant. Lock could decide not to be.

🔹 الشرح بالعربي:
القفل في synchronized دائمًا reentrant، يعني لو نفس الثريد حاول يدخل نفس القفل تاني (مثلاً استدعى ميثود تانية متزامنة جوه نفس الكائن)، هيُسمح له.
لكن في Lock، ده اختياري — مثلًا ReentrantLock يسمح، لكن ممكن تعمل نوع Lock غير reentrant.

🧠 مثال:

synchronized void a() { b(); }
synchronized void b() { } // نفس الثريد يقدر يدخل عادي

// ReentrantLock يسمح نفس السلوك
Lock lock = new ReentrantLock(true);

4- Synchronized blocks do not guarantee fairness. Locks can.

🔹 الشرح بالعربي:
Synchronized مافيهوش فكرة العدل (fairness) — أي ثريد ممكن يدخل لما القفل يفتح، حتى لو ثريد تاني كان مستني قبله.
أما في Lock (زي ReentrantLock)، تقدر تختار fair mode بحيث الثريدات تدخل بالدور (FIFO).

🧠 مثال:

Lock fairLock = new ReentrantLock(true); // fair = true → first come first served

    `
    | # | النقطة                         |            Synchronized| Lock                    |
    | - | -----------------   | --------------------   | -----------------------        |
    | 1 |              مكان القفل        |   داخل نفس الميثود فقط | ممكن عبر ميثودات مختلفة |
    | 2 |              الرؤية في الذاكرة |   مضمونة               | مضمونة                  |
    |     Reentrancy          | دائمًا reentrant        | ممكن يكون أو لا                 |   
    |     Fairness            | غير مضمون         |             ممكن ضبطه (true/false)  |

# A CyclicBarrier is a synchronization aid that allows a set of threads to all wait for each other to reach a common barrier point.

✅ Key Points:

It is used when you want multiple threads to wait until all threads reach a common point (called the barrier).

Once the specified number of threads (parties) reach the barrier, they are released together.

It is cyclic, meaning it can be reused after the barrier is broken and reset.

| Feature               | `CyclicBarrier`                                                                | `Semaphore`                                                                   |
| --------------------- | ------------------------------------------------------------------------------ | ----------------------------------------------------------------------------- |
| **Purpose**           | Waits until a **fixed number of threads** reach the barrier to proceed.        | Limits access to a **shared resource** using a fixed number of permits.       |
| **Threads Involved**  | All threads **wait for each other**.                                           | Threads **compete** for permits to proceed.                                   |
| **Used For**          | Coordination – **"Wait until all arrive"**.                                    | Controlling resource access – **"Only X threads allowed at a time"**.         |
| **Blocking Point**    | Blocks until **all threads** reach the barrier.                                | Blocks if **no permits** are available.                                       |
| **Reusability**       | **Reusable** after all threads cross the barrier (cyclic).                     | Can be reused, but must **release** permits manually.                         |
| **Real-life Analogy** | Like a group of friends waiting for everyone to arrive before starting a trip. | Like a parking lot with limited spots: cars can enter only if a spot is free. |

CyclicBarrier = All threads must arrive → Then all go together = wait for X threads to reach barrier to enter critical section

Semaphore = First-come, first-served → Only limited threads can go at once = allow X threads inside critical section and others wait

# await() methods of CyclicBarrier
await() → الثريد يستنى على طول لحد ما الكل يوصل.

await(timeout, unit) → الثريد يستنى مدة معينة فقط، بعدها:

لو الكل ما وصلش في الوقت المحدد → TimeoutException

وده بيكسر الحاجز (barrier) → باقي الثريدات بياخدوا BrokenBarrierException

# if number of thread pool less than number of thread cyclicBarrier

Here’s the step-by-step:

    First 3 threads start executing from the pool.
    
    Each of them reaches barrier.await() and waits for others.
    
    The thread pool only has 3 threads, so no more threads can start.
    
    The remaining 2 tasks are queued, waiting for a thread to become available.
    
    But the current 3 threads are blocked at the barrier, and won’t finish until all 5 threads reach it.
    
    So the other 2 threads never get a chance to run.

This leads to a deadlock — all threads are waiting, nothing moves.

# what will happen if i have a dual core cpu and i am tryin to use a threadpool with more than 2?
![img_49.png](img_49.png)

![img_50.png](img_50.png)

| Situation                                                | Is more threads good? | Why?                                                   |
| -------------------------------------------------------- | --------------------- | ------------------------------------------------------ |
| **Tasks are CPU-bound** (heavy computation)              | ❌ No                  | Too many threads cause **context switching overhead**. |
| **Tasks are I/O-bound** (waiting for files, network, DB) | ✅ Yes                 | Threads can be idle while waiting, so others can run.  |
| **Mixed tasks**                                          | ✅ Often               | Depends on load and thread strategy.                   |

Best Practice:

For CPU-bound tasks: use thread pool size ≈ number of cores
👉 Executors.newFixedThreadPool(Runtime.getRuntime().availableProcessors())

For I/O-bound tasks: can use larger pools, e.g. 2x or more than core count

# CountDownLatch => 
# in cyclicBarrier when thread wait it actual countdown when thread reach to await method
# in countDownLatch you actually wait but not necessarily countdown that meaning you countdown in different place
# example2
![img_52.png](img_52.png)
CyclicBarrier

Use case: Threads wait for each other to reach a certain point (barrier).

await() method:
Each thread calls await(), and waits until all others arrive.

Countdown?
It's automatic — every thread that calls await() reduces the count internally.

Once all threads reach the barrier, they all continue together.

Can be reused again and again (cyclic).

✅ CountDownLatch

Use case: One or more threads wait until some other threads finish specific tasks.

await() method:
One thread (أو أكتر) calls await() to wait.

countDown():
Other threads (in different places) call countDown() when they finish their part.

Once the count becomes zero → the await() is released.

Cannot be reused.
![img_51.png](img_51.png)

    CountDownLatch latch = new CountDownLatch(3);
    // 3 Tasks يعدّوا
    for (int i = 0; i < 3; i++) {
    new Thread(() -> {
    doWork();
    latch.countDown(); // 👈 يقل العدّاد
    }).start();
    }
    
    // Main thread مستنيهم
    latch.await(); // 👈 ينتظر لحد العدّاد يبقى صفر

كلمة "Reentrant" معناها:

نفس الـ thread اللي خد القفل ممكن ياخده تاني من غير ما يتعلّق.

يعني القفل يعرف مين ماسكه، ولو نفس الـ thread حاول ياخده تاني →
يسمح له عادي، بس يعدّ عليه counter داخلي.

# atomic classes => classes that provide atomic operations on single variables without using synchronization
In Java, atomic classes are classes in the package java.util.concurrent.atomic that allow you to perform thread-safe operations on variables without using synchronization (synchronized) or locks.

They rely on low-level CPU instructions (like CAS – Compare And Swap) to make operations atomic and efficient.

. All classes have get and set methods that work like reads and writes on volatile variables

معنى كلمة "Atomic" في البرمجة

Atomic معناها "ذرّي" أو "غير قابل للتجزئة" —
يعني العملية (operation) إما تتم كلها مرة واحدة، أو ما تتمش خالص،
من غير ما أي Thread تاني يشوف حالة "نص التنفيذ".

# ThreadLocal => automatically manages the values to be independently to be separate for individual threads
ThreadLocal is a Java class that provides thread-local variables. Each thread that accesses such a variable (via its get or set method) has its own, independently initialized copy of the variable.

ThreadLocal ensures that each thread gets its own separate copy of the variable.
This means no shared state between threads — preventing issues with concurrency.

ThreadLocal does not allow one thread to access another thread’s value.
So, if t1 tries to access the value stored by t2 or t3, it won’t see them at all.
t1 can only access its own copy of the variable.

# scenario of using ThreadLocal
# in web applications => each request is new thread
# when two request send credential to login threadLocal store each request data in separate thread

When a web server (like Tomcat, Jetty, etc.) handles multiple HTTP requests, it often uses a separate thread per request (or a thread from a pool).

If two users send login requests at the same time, each request will be handled by a different thread.

With ThreadLocal, you can store per-request data (like login credentials, session info, etc.) without sharing it between threads.

![img_53.png](img_53.png)

| Method       | What it does                                    |
| ------------ | ----------------------------------------------- |
| `set(value)` | Stores value in current thread’s ThreadLocalMap |
| `get()`      | Gets the value for the current thread           |
| `remove()`   | Clears the value for the current thread         |


# parallel stream => use fork join => is a method that allows you to process a stream of data using multiple threads, taking advantage of multiple cores for better performance (in some cases).

    Stream.of(1,2,3,4,5,6,4)
    .parallel()
    // any stream operation


# Concurrent Collections => thread safe collections
In multithreaded applications, multiple threads often read and modify shared collections simultaneously. Using normal collections (like ArrayList, HashMap or HashSet) can lead to data inconsistency, race conditions or ConcurrentModificationException. To handle this safely and efficiently, Java provides the java.util.concurrent package, which includes thread-safe collection classes known as Concurrent Collections.

# why use concurrent collections?
1. Thread Safety: When multiple threads try accessing a collection at the same time it can cause errors. Concurrent collections handles thread automatically.
2. avoiding deadlocks: using synchronized collections can lead to deadlocks if not managed properly. Concurrent collections are designed to minimize this risk.
3. handling the producer-consumer problem:  In the producer-consumer problem, one thread produces data while another consumes it. BlockingQueue manages this by pausing the producer if the queue is full and pausing the consumer if it’s empty.
4. Performance Improvement 