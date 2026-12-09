@echo off
if not exist bin mkdir bin
javac -d bin EmployeePrivate2.java UseEmployeePrivate2.java
if %errorlevel% neq 0 exit /b
java -cp bin UseEmployeePrivate2
pause