rem set classpath=.;lib\ucanaccess.jar;lib\jackcess.jar;lib\hsqldb.jar;lib\commons-logging.jar;lib\commons-lang.jar;mysql-connector-j-8.2.0.jar
rem set classpath=.;mysql-connector-j-8.2.0.jar
rem javac DBManagerImp.java
rem java DBManagerImp

set classpath=.;mysql-connector-j-8.2.0.jar;
javac -d . DBManager.java
javac -d . DBManagerImp.java
java frames.DBManagerImp

pause