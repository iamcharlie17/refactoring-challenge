#!/bin/bash
# Compile all java files
javac $(find src/edu/iutcs/cr -name "*.java")

# Run the project
java -cp src edu.iutcs.cr.Main
