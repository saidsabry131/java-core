# String 
`String s1= "hello"; // immutable you cannot change the value of s1
s1="world"; // reassigning meaning you are creating a new string object`

# String pool  (String Intern concept) designed to have unique string objects
storage area in Java heap where string literals stores
the special memory region where Strings are stored by the JVM.
storage area in Java heap where string literals stores.
It is also known as String Intern Pool or String Constant Pool. 
It is just like object allocation. By default, it is empty and privately maintained by the Java String class

String s1= "hello"; 
String s2= "hello";
// s1 and s2 are pointing to the same object in the string pool

# when replace e in s1 with m why s2 not change ?
because when you do s1.replace("e", "m") it creates a new string object in the heap memory and returns it.



![img.png](img.png) concatenation s1.concat(s2) creates a new string object in the heap memory .

# CompareTo method compares two strings lexicographically.
# compareTo returns negative if s1.compareTo(s2) s1 is greater than s2 // (s2-s1)
# compareTo returns positive if s1.compareTo(s2) s1 is less than s2



# StringBuilder and StringBuffer is mutable and they are similar
# StringBuilder is not synchronized and not thread safe not use locking
# StringBuffer is synchronized and thread safe

