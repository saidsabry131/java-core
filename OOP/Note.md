# interface 
each attribute in interface is final and static and public  and cannot make it private 
why is it final and static?
because interface is not a class, it is a contract, so it cannot be instantiated, and all attributes are public by default

# method in interface is abstract and public
# but you can have default methods in interface and if make it private or static ,should create body for method
# dont allow to use default with static or private method

![img.png](img.png)
![img_1.png](img_1.png)
![img_2.png](img_2.png)

# how to call method that is default in interface or static 
![img_3.png](img_3.png)

# static method in interface
![img_4.png](img_4.png)

# **Static keyword**
the value of static variable is shared by all instances of the class, and it is not tied to any specific instance.
and not need to create instance of class to access static variable or method

# **Static blocks** 
static block execute when class is loaded into memory ,it is executed only once
you can have multiple static blocks in a class, and they are executed in the order they appear in the code.

![img_5.png](img_5.png)
![img_6.png](img_6.png)
order of execution 
1- static variable initialization => on class loaded
2- static block execution => on class loaded
3- static method execution => can be called any time after class loaded
4- constructor execution

non static blocks are executed when an instance of the class is created, and they are executed in the order they appear in the code.before the constructor is executed.

# if create final static variable in class, it must be initialized at the time of declaration or in a any static block.
![img_7.png](img_7.png)