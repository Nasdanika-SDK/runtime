@echo off
rem Runs Nasdanika Explorer over the demo ledger from this module's target directory, after "mvn package".
rem   accounting               the demo ledger, generated in memory
rem   accounting DIRECTORY     a ledger saved in DIRECTORY, such as target\demo-ledger after "mvn test"
for /f "delims=" %%f in ('dir /b "%~dp0target\accounting-*.jar" ^| findstr /v /e "javadoc.jar sources.jar"') do java -jar "%~dp0target\%%f" %*
