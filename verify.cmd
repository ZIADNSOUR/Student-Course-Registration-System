@echo off
cd /d "%~dp0"
if not exist out mkdir out
if not exist evidence mkdir evidence
javac -cp lib/junit.jar -d out src/*.java test/*.java || exit /b 1
java -jar lib/junit.jar execute -cp out --select-class RegistrationSystemTest --disable-ansi-colors --details=tree --details-theme=ascii --reports-dir=evidence > evidence/junit.txt
if errorlevel 1 (type evidence\junit.txt & exit /b 1)
type evidence\junit.txt
java -jar lib/checkstyle.jar -c checkstyle.xml -o evidence/checkstyle.txt src test
if errorlevel 1 (type evidence\checkstyle.txt & exit /b 1)
type evidence\checkstyle.txt
