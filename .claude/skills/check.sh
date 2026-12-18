#!/bin/bash

# 1. Print a message to the terminal 
echo "Running verification checks..." 

# 2. Run terminal commands sequentially (same commands you would type manually) 
mvn test
git diff --stat main