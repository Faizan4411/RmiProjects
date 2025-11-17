import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

public class ClassDownloadImpl extends UnicastRemoteObject implements ClassDownload {

    private static final String classFilesDirectory = "classFiles/";

    public ClassDownloadImpl() throws RemoteException {
        super();
    }

    @Override
    public byte[] downloadClassFile(String className) throws RemoteException {
        try {
            Path path = Paths.get(classFilesDirectory + className + ".class");
            return Files.readAllBytes(path);
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }
}
