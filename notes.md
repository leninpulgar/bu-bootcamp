# Bootcamp Notes 
 
## Module 1
- Set up Java and VS Code
- Learned the compile-run cycle
- First Java program: Hello World

This is a test.

## Run tests
1. Compile:
javac -cp "lib/junit-platform-console-standalone-6.1.3.jar" \
  -d module1 module1/*.java

javac -cp "lib/junit-platform-console-standalone-6.1.3.jar" \
  -d module2 module2/*.java

javac -cp "lib/junit-platform-console-standalone-6.1.3.jar" \
  -d module3 module3/*.java

  2. Run all:
  java -jar lib/junit-platform-console-standalone-6.1.3.jar execute \
  --class-path "module1:module2:module3" \
  --scan-class-path