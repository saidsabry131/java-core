# Generic programming 
`generic programming is a programming paradigm that allows
 for the creation of reusable code that can work with different data types.`

what the problem that Generic programming solved it ?

if we have algorithm to find element in array
can process arrays of strings, integers or custom classes

we cannot write this algorithm as a single method,
because it requires different arguments (int[], String[], etc).


A concrete type is determined only when a developer creates an object of the class or invokes the method.
This approach enables us to write more abstract code and develop reusable software libraries

# using Object class
 is not the best solution best you must do Casting
 you must check the type of the object before casting it to a specific type
`
    Object x;
    x = 1;
    x = "hello";

     int y = (int) x; // ClassCastException

'

# Way one
`public class Test<T>` not allow to use it with any static method or variable because static is initialized before any instance of the class is created
`
public class Test<T>{
    private T x;
    public Test(T x){
        this.x = x;
    }
    public T getX(){
        return x;
    }

   public static T getX(T x){  // not allowed because static initialized before any instance of the class is created
        return x;
    }
}
    Test<String> test =new test<>();
`

# what different between Test<String> obj1=new Test<String>() and Test<String> obj2=new Test()?
 `
     Test<String> obj ; --> this is constraint and we have four kinds of constraints types
        that we apply to variables
       new test<String>() --> this is the exactly the type of the object
 `
# the constraint types
 # Test<String> obj; // only String object
 # Test<?> obj; // any object wildcard
 # Test<? extends Number> obj; // any object that is a subclass of Number like Integer extends Number
 # Test<? super Integer> obj; // any object that is a superclass of Integer like Number
 
# Test<?> obj; and Test<? extends Number> obj; vs (test<? super Integer> obj; ,test<integer> obj;)

    `
    when we use ? extends Number,?,
    we can only read from the object, not write to it.
    you cant change anymore this value

         when we use ? super Integer,INTEGER,
         we can change the value of the object


        why we use ? super integer  can change the value of the object?
        because the super keyword is used to refer to the parent class or superclass of the current class.

        super also know the type of parent class

        "extends" = للقراءة فقط / "super" = للكتابة
   '
<> Diamond operator  --> It allows the compiler to infer the type parameters of a generic class or method, reducing verbosity and improving code readability.

# generics with methods

    public class A{
        <T>  T m1(T a)
        {
                return a;
        }
    
        public static <T> void show (T a)
        {
            System.out.println(" a : "+a);
        }
    
        static <T> void doSmth(T a, Class<T> c) // this allow me avoiding the casting 
        {
            System.out.println(" a : "+a +" \n c : "+c.getName());
        }
        
        <T,G> T m3(G g){
            return null;
        }
    }

    A.doSmth("100", String.class);


    public class B<T> {
T a;

static <T> void m(T x)
{

        
}

    
