#!/bin/bash

echo "Compiling Hackathon Management System..."

# Create bin directory if it doesn't exist
mkdir -p bin

# Compile all Java files
javac -d bin -sourcepath src \
  src/model/*.java \
  src/util/*.java \
  src/controller/*.java \
  src/view/*.java \
  src/manager/*.java

if [ $? -eq 0 ]; then
    echo "✓ Compilation successful!"
    echo ""
    echo "To run the application, use: ./run.sh"
else
    echo "✗ Compilation failed!"
    exit 1
fi
