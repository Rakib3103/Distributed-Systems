// ListManager.java
import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;

public interface ListManager extends Remote {
    void addElement(String item) throws RemoteException;
    void removeElement(String item) throws RemoteException;
    List<String> getElements() throws RemoteException;
}
