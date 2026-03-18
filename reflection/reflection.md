# JAVA REFLECTION => way to programmatically control bite code while application in running 
# bit code => compiled version of java code ( .class file)
![img.png](img.png)

if know only the name of class and want to use methods and fields of that class => use reflection

# can get instance of class that only know the blueprint of class (name of class)
# frameworks use reflection to create instance of class dynamically
# frameworks can use classes without even having them in first place(compile time)

# how frameworks know the name of class to be used?
# => configuration file (xml, json, properties file)
# => annotations
يلف على الـ classpath

يشوف كل الكلاسات

أي كلاس عليه @Component / @Service / @Controller

يسجل اسم الكلاس كامل (FQN)

يعني framework:

مش محتاج يعرف الكلاس قبل ما المشروع يتبني
هو بيلاقيه وهو شغال

# class path scanning
![img_1.png](img_1.png)

Frameworks don’t guess classes — they discover them.
`
┌──────────────────────────┐
│      Application Start   │
└─────────────┬────────────┘
              │
              ▼
┌──────────────────────────┐
│  Read Configuration      │
│  - application.yml       │
│  - annotations           │
│  - XML (قديم)            │
└─────────────┬────────────┘
              │
              ▼
┌──────────────────────────┐
│   Classpath Scanning     │
│  يبحث في كل .class files │
└─────────────┬────────────┘
              │
              ▼
┌──────────────────────────┐
│  Find Candidate Classes  │
│  (@Component, @Service…) │
└─────────────┬────────────┘
              │
              ▼
┌──────────────────────────┐
│ Load Class Metadata      │
│ (بدون new)               │
│ Class.forName(...)       │
└─────────────┬────────────┘
              │
              ▼
┌──────────────────────────┐
│  Create Instance         │
│ Reflection               │
│ Constructor.newInstance  │
└─────────────┬────────────┘
              │
              ▼
┌──────────────────────────┐
│ Dependency Injection     │
│ @Autowired               │
└─────────────┬────────────┘
              │
              ▼
┌──────────────────────────┐
│ Bean Ready to Use ✅     │
└──────────────────────────┘
`

Framework scans → discovers → loads → instantiates → injects
لفريم ورك بيقرا الـ bytecode مش الكود نفسه

يعني:

يقرأ annotations

يقرأ signatures

من غير تنفيذ الكلاس

# you can use reflection to:
# 1. create proxy over existing class (AOP)

# reflection can call private methods and access private fields

# PROXY => class that wraps another class and adds new behavior
A ----call---> B => with proxy
A ----call---> Proxy ----call---> B

proxy add some behavior before or after calling B

![img_2.png](img_2.png)

# proxy work by using reflection to intercept method calls to B
    ``
    Proxy prxy = Proxy.newProxyInstance(
           B.class.getClassLoader(),
           new Class<?>[] { BInterface.class },
           class implement InvocationHandler {
               public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
                   // add behavior before
                   System.out.println("Before calling method: " + method.getName());
                   
                   // call actual method on B
                   Object result = method.invoke(bInstance, args);
                   
                   // add behavior after
                   System.out.println("After calling method: " + method.getName());
                   
                   return result;
               }
           }
    )``

![img_3.png](img_3.png)

# retention types 
1. SOURCE => annotation exist only in source code => discarded by compiler
2. CLASS => annotation exist in byte code => discarded by JVM at runtime
3. RUNTIME => annotation exist in byte code and available at runtime => can be read using reflection
4. ![img_4.png](img_4.png)
5. ![img_5.png](img_5.png)


JDK Proxy:
Client → Interface → Proxy → Impl

CGLIB:
Client → ProxySubclass → RealClass

![img_6.png](img_6.png)

![img_7.png](img_7.png)
| نقطة      | getDeclaredFields()     | getFields() |
| --------- | ----------------------- | ----------- |
| public    | ✔                       | ✔          |
| private   | ✔                       | ❌         |
| protected | ✔                       | ❌         |
| default   | ✔                       | ❌          
| inherited | ❌                      | ✔          |
| شائع مع   |Reflection / Frameworks | APIs عامة   |


