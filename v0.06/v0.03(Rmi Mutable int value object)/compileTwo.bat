rem javac RemoteMutableServer.java
javac *.java
rmic RemoteMutableImpl
start rmiregistry
pause
java RemoteMutableServer
pause