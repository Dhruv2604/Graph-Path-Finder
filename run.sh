#!/bin/bash
echo "Compiling Graph Path Finder..."
mkdir -p out
javac -d out src/main/java/graphpathfinder/*.java
if [ $? -eq 0 ]; then
    echo "Compilation successful! Starting app..."
    java -cp out graphpathfinder.Main
else
    echo "Compilation failed. Make sure Java JDK is installed."
fi
