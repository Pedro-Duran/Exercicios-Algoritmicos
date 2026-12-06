#!/bin/sh
# Compila e roda os testes. Uso: ./testar.sh        (todos)   ou   ./testar.sh 2   (só o exercício 2)
javac -encoding UTF-8 -d out src/*.java && java -cp out Testes "$@"
