@echo off
echo Compiling Graph Path Finder...
if not exist out mkdir out
javac -d out src\main\java\graphpathfinder\*.java
if %errorlevel% == 0 (
    echo Compilation successful! Starting app...
    java -cp out graphpathfinder.Main
) else (
    echo Compilation failed. Make sure Java JDK is installed.
)
