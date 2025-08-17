// ListManagerImpl.java
import java.rmi.server.UnicastRemoteObject;
import java.rmi.RemoteException;
import java.util.ArrayList;
import java.util.List;

public class ListManagerImpl extends UnicastRemoteObject implements ListManager {
    private List<String> items;

    protected ListManagerImpl() throws RemoteException {
        super();
        items = new ArrayList<>();
    }

    public void addElement(String item) throws RemoteException {
        items.add(item);
    }

    public void removeElement(String item) throws RemoteException {
        items.remove(item);
    }

    public List<String> getElements() throws RemoteException {
        return items;
    }
}
