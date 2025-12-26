# JVM Basics

## JDK, JRE, and JVM
**JDK (Java Development Kit)** is a complete toolkit for developing Java applications. It includes the JRE plus development tools like the Java compiler (javac), debugger, and other utilities needed to write, compile, and build Java programs.

**JRE (Java Runtime Environment)** provides the environment to run Java programs. It includes the JVM and core libraries, but not development tools. If you only want to run Java applications (not create them), the JRE is sufficient.

**JVM (Java Virtual Machine)** is the engine that executes Java programs. It loads Java bytecode, verifies it, and executes it on the host system. The JVM abstracts away hardware and operating system details.

## Bytecode
**Bytecode** is the intermediate code produced when Java source code (.java) is compiled. It is stored in .class files and is not machine-specific. Instead of running directly on hardware, bytecode is executed by the JVM, which translates it into native machine instructions for the underlying system.

## Write Once, Run Anywhere
**“Write once, run anywhere”** means that a Java program only needs to be written and compiled one time, and the resulting bytecode can run on any platform (Windows, Linux, macOS, etc.) that has a compatible JVM.

This is possible because Java source code is compiled into platform-independent bytecode. Each platform has its own JVM implementation, which interprets or compiles the bytecode into native machine code, allowing the same program to run without modification across different systems.