@echo off
if not exist out mkdir out
if not exist lib\mysql-connector-j.jar (
  echo MySQL Connector/J not found at lib\mysql-connector-j.jar
  echo Download MySQL Connector/J and place the JAR in the lib folder.
  pause
  exit /b 1
)
javac -encoding UTF-8 -cp ".;lib/mysql-connector-j.jar" -d out src\quickkart\Main.java src\quickkart\db\*.java src\quickkart\model\*.java src\quickkart\dao\*.java src\quickkart\service\*.java src\quickkart\exception\*.java src\quickkart\util\*.java src\quickkart\thread\*.java src\quickkart\ui\*.java
if errorlevel 1 (
  echo Compilation failed. Check the errors above.
  pause
  exit /b 1
)
java -cp "out;lib/mysql-connector-j.jar" quickkart.Main
