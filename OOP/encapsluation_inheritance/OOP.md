# Encapsulation ==> way of writing the class such that cannot work with variable or
fields that represent the data directly , work with it indirectly through methods using behavior of the instance

Definition:
Encapsulation is the practice of hiding the internal state (fields/variables) of a class and restricting direct access to it.
Instead, access and modifications are done through public methods (getters and setters). This allows you to control how data is accessed or modified and maintain the integrity of the object.

✅ Refined Version of Your Sentence:
Encapsulation is a way of writing a class such that we do not access its fields (data) directly,
but instead interact with them indirectly through methods that define the behavior of the instance.

#  methods **accessor** method (getter) and  **mutator** method (setter)
# advantages of encapsulation:
![img.png](img.png)

# disadvantages of encapsulation:
![img_1.png](img_1.png)

# Inheritance 
# extends keyword to represent inheritance between two structures of same type like class or interface
 default  access modifier = package ==> inheritance is allowed within the same package
 protected ==> inheritance is allowed within the same package and subclasses in other packages
 private ==> inheritance is not allowed
 public ==> inheritance is allowed everywhere

| Modifier                | Accessible Within Same Class | Same Package | Subclass (Other Package) | Anywhere |
| ----------------------- | ---------------------------- | ------------ |:------------------------:| -------- |
| `private`               | ✅ Yes                        | ❌ No         |           ❌ No           | ❌ No     |
| *default* (no modifier) | ✅ Yes                        | ✅ Yes        |           ❌ No           | ❌ No     |
| `protected`             | ✅ Yes                        | ✅ Yes        | ✅ Yes (only subclasses)  | ❌ No     |
| `public`                | ✅ Yes                        | ✅ Yes        |          ✅ Yes           | ✅ Yes    |


we have two relationships between object 
1- **is-a** relationship ==> inheritance
2- **has-a** relationship ==> composition or aggregation

# Overriding
if function in parent class Number m(){return 10;}
can use in child class int m(){return 10;} because integer is number 
![img_2.png](img_2.png)

![img_3.png](img_3.png)

# you cant override the final method  or static but in static method  you make redefine it
# final method cannot override 
# final class cannot inherit it
// You cannot override a final method or a static method.
// But a static method can be redefined (this is called method hiding, not true overriding).
// A final method cannot be overridden in any subclass.
// A final class cannot be inherited (i.e., no subclass can extend it).

# this =>is a reference variable that refers to the current object.
# It is used within an instance method or a constructor to access members of the current object such as instance variables, methods, and constructors.

# super => The super keyword is similar to this keyword. Following are the scenarios where the super keyword is used.

It is used to differentiate the members of superclass from the members of subclass, if they have same names.

It is used to invoke the superclass constructor from subclass

# you cant use super() and this() both in same constructor ,because this and super must be be first statement in constructor
like 
public B(String x)  ❌❌❌❌❌
{
this(100);
super(100);
System.out.println(x);
}

# polymorphism  == many forms => 
the object can take many forms, it is the ability of a single function or method to operate in different ways based on the context or the type of object it is called on.
Subclasses of a class can define their own unique behaviors and yet share some of the same functionality of the parent class

`A a2 = new B();  you can access what is declared in the type that used to store the reference(A) ,
// but you can use the methods of (B) if they are overridden in A`
# you will access fields based on the type of reference variable, not the actual object type (not instance)
# hiding fields is not polymorphism, it is just hiding the field in the child class
![img_9.png](img_9.png)
![img_10.png](img_10.png)


![img_11.png](img_11.png)
![img_4.png](img_4.png)

# casting
![img_5.png](img_5.png)
![img_6.png](img_6.png)

# Abstract Class


# Interface  an interface is a group of related methods with empty bodies
1- by default all methods in interface are public and abstract
2- methods cannot be protected
3- if make method private or static ,you should create body for it like the default method
2- public static final variables
4- multiple inheritance is allowed with interfaces extends keyword





# abstract vs interface 
![img_7.png](img_7.png)

![img_8.png](img_8.png)
