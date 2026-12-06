@echo off
rem Compila e roda os testes. Uso: testar        (todos)   ou   testar 2   (so o exercicio 2)
javac -encoding UTF-8 -d out src\*.java || exit /b 1
java -cp out Testes %*
