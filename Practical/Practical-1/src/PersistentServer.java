// PersistentServer.java
import java.rmi.Naming;
import java.rmi.registry.LocateRegistry;

public class PersistentServer {
    public static void main(String[] args) {
        try {
            LocateRegistry.createRegistry(1099);
            ListManager manager = new ListManagerImpl();
            Naming.rebind("ListService", manager);
            System.out.println("Persistent server is ready...");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
