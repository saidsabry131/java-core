java util functions 
# lambda expressions = used to provide the implementation of functional interfaces
# functional interfaces => the interfaces with single abstract method
![img.png](img.png)

not effect on the performance but help to write the code in concise way
# Functional Interfaces 
1. Consumer<T> => accept(T t) => void 
2. BiConsumer<T,U> => accept(T t, U u) => void
![img_1.png](img_1.png)
3. Supplier<T> => get() => T => used to supply the value and does not take any input and return the value of type T
why not have biSupplier => ![img_2.png](img_2.png)
![img_3.png](img_3.png)
4. Function<T,R> => apply(T t) => R => takes input of type T and return the value of type R
   T - the type of the input to the function
   R - the type of the result of the function => returned
5. BiFunction<T,U,R> => apply(T t, U u) => R => takes input of type T and U and return the value of type R
   T - the type of the first argument to the function
   U - the type of the second argument to the function
   R - the type of the result of the function => returned
6. Predicate<T> => test(T t) => boolean => takes input of type T and return boolean value
7. BiPredicate<T,U> => test(T t, U u) => boolean => takes input of type T and U and return boolean value
8. UnaryOperator<T> => extends Function<T,T> => takes input of type T and return the value of type T
9. BinaryOperator<T> => extends BiFunction<T,T,T> => takes input of type T and T and return the value of type T
![img_4.png](img_4.png)

# Stream API=> used to process the collection of objects in functional style

Stream Parts 
1. Source => collection, array, I/O channel, generator function
2. Intermediate Operations => filter, map, sorted, distinct, limit, skip => return the stream itself so we can chain multiple intermediate operations
3. Terminal Operations => forEach, collect, reduce, count, min, max, toArray => after terminal operation stream is closed cant reused it 
if you dont have terminal operation then its called intermediate operation
![img_5.png](img_5.png)

# how to work the stream
![img_6.png](img_6.png)
![img_7.png](img_7.png)
![img_8.png](img_8.png)
![img_9.png](img_9.png)
![img_10.png](img_10.png)
![img_12.png](img_12.png)
# source of stream
1. Collection => collection.stream() or collection.parallelStream()
2. Stream.iterate(start , unaryOperator) => generate infinite stream 
3. Stream.iterate(seed, predicate  , unaryOperator) => generate finite stream , predicate to limit the stream like condition of loop

# intermediate operations
1. filter(predicate) => used to filter the elements based on the condition
2. map(function) => used to transform the elements
3. flatMap(function) => used to transform the elements and flatten the result
example => List<List<String>> => List<String>
`
List<List<Integer>> data = List.of(
   List.of(1, 2),
   List.of(3, 4)
   );

var result = data.stream()
.flatMap(List::stream)
.toList();

System.out.println(result);   // [1, 2, 3, 4] 
`
# lst.stream().sorted().distinct() == lst.stream().distinct().sorted() => both are same because both are intermediate operations
![img_13.png](img_13.png)