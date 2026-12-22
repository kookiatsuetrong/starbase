set RUNTIME=runtime
set RUNTIME=%RUNTIME%;runtime\json.jar
set RUNTIME=%RUNTIME%;runtime\mysql.jar
set RUNTIME=%RUNTIME%;runtime\bobcat26.jar
set RUNTIME=%RUNTIME%;runtime\rockstar.jar
set RUNTIME=%RUNTIME%;runtime\freemarker.jar
set RUNTIME=%RUNTIME%;runtime\jakarta-mail.jar
set RUNTIME=%RUNTIME%;runtime\jakarta-activation.jar
set RUNTIME=%RUNTIME%;runtime\tomcat-embed-jasper.jar

if not exist runtime           mkdir runtime
if not exist runtime\star      mkdir runtime\star
if not exist runtime\star\web  mkdir runtime\star\web
erase runtime\*.class
erase runtime\star\web\*.class

javac --class-path %RUNTIME% ^
--source-path modules\sample\   modules\sample\code\*.java ^
--source-path code              code\star\web\*.java

move modules\sample\code\*.class   runtime
move code\star\web\*.class         runtime\star\web

java --class-path %RUNTIME% Bobcat --home web --port 7501 ^
--deployment-descriptor web.xml
