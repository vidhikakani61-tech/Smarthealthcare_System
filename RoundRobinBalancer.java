@echo off
javac -d bin src\main\Main.java src\model\*.java src\service\*.java src\ui\*.java src\util\*.java
java -cp bin main.Main
pause
