@echo off
rem Runs Nasdanika Explorer over the demo project from this module's target directory, after "mvn package".
rem   work               the demo project, generated in memory
rem   work DIRECTORY     a project saved in DIRECTORY, such as target\demo-project after "mvn test"
rem   work release       the next release of the runtime, made from how it is released
for %%f in ("%~dp0target\work-*.jar") do java -jar "%%f" %*
