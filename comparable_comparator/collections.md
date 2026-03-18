
# collections framework 
collection<E>
    1- List<E>
    2- Set<E>
    3- Queue<E>
    4- deque<E>
# List<E>
    1- ArrayList<E>
    2- LinkedList<E>
    3- Vector<E>
# Set<E>
    1- HashSet<E>
    2- LinkedHashSet<E>
    3- TreeSet<E>
# Queue<E>
    1- PriorityQueue<E>
    2- Deque<E>
# deque<E>
    1- ArrayDeque<E>
    2- LinkedList<E>

Map<K, V> --> tuple
# Map<K, V>
    1- HashMap<K, V>
    2- LinkedHashMap<K, V>
    3- TreeMap<K, V>
    4- Hashtable<K, V>

# List<E>
  # ways to create a list
    ` 
    fixed size not allowed to add  element or remove can edit the element
    List<String> list = Arrays.asList("apple", "banana", "cherry","apple");
        
        cant add or remove elements or edit the elements
        List<String> list1 =List.of("apple", "banana", "cherry");

        List<String> list2 = new ArrayList<>();
        list2.add("apple");
        list2.add("banana");
        list2.add("cherry");

        Collection<String> list3 = Arrays.asList("apple", "banana", "cherry");
    `

    duplicates allowed
    ordered
    indexed => index based access
# ArrayList vs LinkedList
  # ArrayList 
    1- backed by array
    2- better for random access
    3- better for small data sets
    4- fast for insertions 

  # LinkedList
    1- backed by doubly linked list ==> node has prev and next 
    2- better for insertions and deletions
    3- better for large data sets
    4- slower for random access
# Sets 
    1- not ordered
    2- not indexed
    3- no duplicates
   # creation of set
        can not have duplicates ,can not add or remove , modify ,fixed size
        Order is not guaranteed
        Set<Integer> set1 = Set.of(1, 2, 3, 4, 5); //
    Set<Integer> set2 = new HashSet<>(); // not ordered and not sorted 
    Set<Integer> set3 = new LinkedHashSet<>(); // ordered
    Set<Integer> set4 = new TreeSet<>(); // sorted
    Set<Integer> set5 = Arrays.asList(1, 2, 3, 4, 5).stream().collect(Collectors.toSet()); // can add and remove elements
# tree set
    1- sorted
    3- no duplicates
    4- not directly implemented set interface
    tree set  --> Navigable set interface --> SortedSet interface --> Set interface

# Comparable  is an interface defining a strategy of comparing an object with other objects of the same type. This is called the class’s “natural ordering.”
 # why use Comparable 
  ![the reason](img.png) 
   when want to add objects not primitive types to a collection like TreeSet , like example the tree not able to add objects to it because it does not know how to compare them
    
 # solutions
  this solution if you have full access to class you want to add to the collection
  1- make the class implement Comparable interface and override the compareTo method
  `@Override
  public int compareTo(Cat o) {
  // this is the current instance of Cat

        // <0 if the this < o
        // 0 if the this == o
        // >0 if the this > o
        if(o.age>this.age)
        {
            return -1;
        }else if (o.age<this.age) {
            return 1;
        }
        // return this.age - o.age; // if you want to sort by age in ascending order
        return 0;
    }`

 # Comparator  is an interface defining a strategy of comparing two objects of different types. This is called the class’s “external ordering.”
  # Comparator vs Comparable
Comparable <x> --> interface --> int compareTo(x o) method => internal ordering
Comparator <x> --> interface --> int compare(x o1, x o2) method => external ordering
# example of Comparator
  ![example of Comparator.png](img_1.png)
example 2
![img_2.png](img_2.png)
