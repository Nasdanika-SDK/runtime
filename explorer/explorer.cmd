@echo off
rem Runs Nasdanika Explorer from this module's target directory, after "mvn package".
rem   explorer
for /f "delims=" %%f in ('dir /b "%~dp0target\explorer-*.jar" ^| findstr /v /e "javadoc.jar sources.jar"') do java -jar "%~dp0target\%%f" %*
