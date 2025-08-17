// PersistentClient.java
import java.rmi.Naming;
import java.util.List;

public class PersistentClient {
    public static void main(String[] args) {
        try {
            ListManager manager = (ListManager) Naming.lookup("rmi://localhost/ListService");

            manager.addElement("Apple");
            manager.addElement("Banana");
            manager.removeElement("Apple");

            List<String> elements = manager.getElements();
            System.out.println("Current List: " + elements);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
