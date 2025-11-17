set classpath=.;lib\ucanaccess.jar;lib\jackcess.jar;lib\hsqldb.jar;lib\commons-logging.jar;lib\commons-lang.jar
javac RmiServer.java
rem start rmiregistry
java RmiServer
pause