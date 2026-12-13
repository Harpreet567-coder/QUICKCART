@echo off
if not exist out_test mkdir out_test
javac -encoding UTF-8 -d out_test src\quickkart\model\*.java src\quickkart\exception\*.java src\quickkart\util\*.java src\quickkart\service\*.java src\quickkart\dao\*.java src\quickkart\db\*.java src\quickkart\thread\*.java test\quickkart\QuickKartTests.java
if errorlevel 1 (
  echo Compilation failed.
  pause
  exit /b 1
)
java -cp out_test quickkart.QuickKartTests
pause
