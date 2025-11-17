set classpath=.;D:\usb\Softwares\jdk1.6\bin;
javac Server.java
rmic ClassDownloadImpl
start rmiregistry
java Server
pause