# each thread has one  / own stack 
# each thread has its own stack
# if the program is single thread you have one stack
# you have only heap in program multithreading or single thread
# place in heap 
    1- EDEN space ->where new objects are initially allocated. Most objects are created here.
    2- Survivor spaces (s0 and s1)
    3- Old Generation -> where long-lived objects are stored.
    4- Permanent Generation (or Metaspace in Java 8 and later) -> where class metadata is stored.
# lifecycle of an object in Java heap
    Object created → goes to Eden
    
    Survives GC → copied to Survivor space
    
    Survives several minor GCs → promoted to Old generation
# garbage collector --> clean the objects that are not used anymore ,free up memory
    
![the heap arch](img.png)
