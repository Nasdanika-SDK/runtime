@echo off
rem Runs Nasdanika Commander from this module's target directory, after "mvn package".
rem   commander [left directory] [right directory]
for /f "delims=" %%f in ('dir /b "%~dp0target\commander-*.jar" ^| findstr /v /e "javadoc.jar sources.jar"') do java -jar "%~dp0target\%%f" %*
