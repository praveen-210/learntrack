# Setup Instructions

## JDK version used

> **TODO – fill this in from your own machine.** Run `java -version` and `javac -version` and paste the output.

```
JDK version: <paste the output of `javac -version` here, e.g. javac 17.0.x>
Operating system: <e.g. Windows 11>
IDE / editor: <e.g. IntelliJ IDEA, VS Code, or plain terminal>
```

## Installing the JDK

1. Download a JDK (version 11 or newer is fine; LearnTrack uses nothing newer than Java 8 features) from
   [Adoptium (Temurin)](https://adoptium.net/) or [Oracle](https://www.oracle.com/java/technologies/downloads/).
2. Run the installer.
3. Make sure the `bin` folder of the JDK is on your `PATH` (the installer can do this for you), and that
   `JAVA_HOME` points to the JDK folder.
4. Open a **new** terminal and check both tools are found:

```bash
java -version
javac -version
```

If `java` works but `javac` says "command not found", you installed only a JRE (or the PATH points to it).
Install the JDK and fix the PATH.

## Hello World

Create a file called `HelloWorld.java`:

```java
public class HelloWorld {
    public static void main(String[] args) {
        System.out.println("Hello, World!");
    }
}
```

Compile it, then run it:

```bash
javac HelloWorld.java     # creates HelloWorld.class (bytecode)
java HelloWorld           # the JVM runs the bytecode
```

Expected output:

```
Hello, World!
```

What happened: `javac` turned the source file into **bytecode** (`HelloWorld.class`), and `java` started the
**JVM**, which loaded that class and ran its `main` method.

**Screenshot of my run:**

> **TODO – add your own screenshot here**, for example
> `![Hello World run](images/hello_world.png)`
> (save the image in a `docs/images/` folder and keep the line above pointing to it).

## Running LearnTrack

See the "How to compile and run" section in the main [README](../README.md).
