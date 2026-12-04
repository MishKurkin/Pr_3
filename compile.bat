@echo off
cd /d "%~dp0"
javac -encoding UTF-8 -d out -sourcepath src ^
    src\practice05\task1\Main.java ^
    src\practice05\task2\Main.java ^
    src\practice05\task3\Main.java ^
    src\practice05\task4\Main.java ^
    src\practice15\task1\Main.java ^
    src\practice15\task2\Main.java ^
    src\practice15\task3\Main.java ^
    src\practice15\task4\Main.java ^
    src\statics\homework2\Main.java ^
    src\statics\task1\Main.java ^
    src\statics\task2\Test.java ^
    src\statics\task3\C.java ^
    src\statics\task4\TestDate.java ^
    src\statics\task5\LargestCircle.java ^
    src\statics\task6\Main.java
if %errorlevel%==0 echo Compilation successful
