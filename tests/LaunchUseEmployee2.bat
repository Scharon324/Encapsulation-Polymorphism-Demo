@echo off
if not exist bin mkdir bin
javac -d bin UseEmployee2.java Employee2.java
if %errorlevel% neq 0 exit /b
java -cp bin UseEmployee2
pause