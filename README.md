# CoreJava

Small Core Java practice programs, grouped by topic. Each class has its own `main` method.

| Package | Topics |
|---|---|
| `com.corejava.basics` | Variables, arithmetic operators, reading input with `Scanner` |
| `com.corejava.controlflow` | `for`, `while`, `do-while`, nested loops, `++i` vs `i++` |
| `com.corejava.patterns` | Star and number patterns (triangles, diamond, Pascal) |
| `com.corejava.arrays` | Array sum, removing/inserting elements, looping over a `String` |
| `com.corejava.oop` | Classes, constructors, inheritance, overloading, overriding, abstract classes, static members |
| `com.corejava.programs` | Factorial, Fibonacci, multiplication table, swap, sums, calculators |

## Build and run

Requires JDK 8 or newer.

```bash
javac -d bin $(find src -name "*.java")
java -cp bin com.corejava.programs.FibonacciSeries
```

Replace the class name with any program above, e.g. `com.corejava.patterns.DiamondPattern`.
