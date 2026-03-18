what difference between static block and constructor and block ?
static block :
    are executed at the time of class loading.
    are executed before running the main () method.
    If we want any logic that needs to be executed at the time of class loading that 	logic needs to placed inside the static block so that it will be executed at the 	time of class loading.
    The static block is executed once per class loading
constructor :
    will be executed while creating an object in Java.
    is called while creating an object of a class.
    must be always the same name as a class.
    is called only once for an object and it is called as many times as we can create 	an object.
    i.e The constructor gets executed automatically when the object is created.
Instance Block :
    Executed for each object:
    An instance block is executed every time a new object of 	the class is 	created.
    Executed before constructor

![img_1.png](D:\distributed_system\socket_programming\java notes\img_1.png)
![img_1.png](img_1.png)

# **Why You Can’t Create a static Constructor in Java** ?
![img.png](img.png)

# **Why You Can’t Create a final Constructor in Java** ?
![img_2.png](img_2.png)

**# How to Prevent Inheritance?**

Use the final Keyword
`
final class MyClass{
}
`



A stream --> like pipes --> can represent many different kinds of sources and destinations,
including disk files, devices, other programs, and memory arrays

if data goes out of application --> outputStream --> write data
if data goes in the application --> inputStream --> read data

first classification
1- low level stream
send data byte by byte


low level classes
InputStream
OutputStream
FileInputStream
FileOutputStream

2- high level stream
streams enhance low-level streams by adding extra functionality,
such as buffering, data conversion, or object serialization.
They wrap around low-level streams to improve performance and usability.

High level classes

            BufferedReader
            BufferedWriter
            ObjectInputStream
            ObjectOutputStream
            PrintStream
            PrintWriter
            DataOutputStream --> Serializable
            DataInputStream  --> Serializable



secondary classification

# Serialization => mechanism of JVM to allow you to transform an instance of object into a byte stream
object to series of bytes to send bytes through stream 

class cat implements Serializable{
    int age;
    String name;
}

# serializable interface is a marker interface --> no methods

# transient field  --> to avoid serialization of a particular field => the field will not stream
![img_3.png](img_3.png)
# must all the objects in the object graph must be serializable otherwise NotSerializableException will be thrown

# each run of the compiler generates a different serialVersionUID for the class 
#     private final static long serialVersionUID=1; // to avoid InvalidClassException and maintain version control
![img_4.png](img_4.png)

# when read object --> the constructor is not called but the class of classes not serializable --> the constructor is called

![img_5.png](img_5.png)
![img_6.png](img_6.png)
Java serialization saves the state of the object fields into a byte stream.

When deserializing, it reconstructs the object directly from the bytes instead of running the constructor.

Why? Because the constructor might overwrite the state that was serialized, or perform unwanted initialization.

Non-serializable superclass: constructor is called

The parent class is not Serializable, so Java cannot restore its state from bytes (there are no bytes saved for it).

Java must call the parent’s constructor to properly initialize the parent part of the object.