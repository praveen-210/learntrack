# JVM Basics

## JDK, JRE and JVM

- **JVM (Java Virtual Machine)** is the program that actually runs Java programs. It reads compiled Java code
  (bytecode), turns it into instructions your computer understands, and manages memory while the program runs.
  There is a different JVM for Windows, macOS and Linux.
- **JRE (Java Runtime Environment)** is everything needed to *run* Java programs: the JVM plus the standard
  Java libraries (like `String`, `ArrayList`, `Scanner`). If you only want to run Java software, a JRE is enough.
- **JDK (Java Development Kit)** is everything needed to *write and run* Java programs: the JRE plus developer
  tools such as `javac` (the compiler), `jar`, and the debugger. As a developer you install the JDK.

A simple way to remember it: **JDK ⊃ JRE ⊃ JVM**, like boxes inside boxes. The JDK contains the JRE,
and the JRE contains the JVM.

## What is bytecode?

When you compile a `.java` file with `javac`, you do not get machine code for your specific computer.
You get a `.class` file full of **bytecode**: a compact, low-level instruction set made for the JVM, not for
any real processor. The JVM reads the bytecode and runs it, translating hot (frequently used) parts into fast
native machine code while the program runs.

```
Student.java --javac--> Student.class (bytecode) --JVM--> runs on your computer
```

## "Write once, run anywhere"

Because Java is compiled to bytecode instead of machine code, the same `.class` files can run on any
operating system that has a JVM. You compile your program once on Windows, and the exact same bytecode runs on
macOS or Linux without changing or recompiling the source code. Only the JVM is different on each platform,
and it hides those differences from your program.

This is why the slogan is "write once, run anywhere": the Java developer writes and compiles the code a single
time, and each machine's JVM takes care of running it.
