@echo off
rem Runs Nasdanika Explorer over a repository of JVM modules from this module's target directory, after "mvn package".
rem   jvm                         the JVM that runs it, scanned into memory
rem   jvm FILE                    the repository in FILE.mv.db, such as target\jvm after the tests
rem   jvm FILE scan               scans the JDK that runs it into the repository
rem   jvm FILE scan JAVA_HOME     scans another JDK into it
for /f "delims=" %%f in ('dir /b "%~dp0target\jvm-*.jar" ^| findstr /v /e "javadoc.jar sources.jar"') do java -jar "%~dp0target\%%f" %*
