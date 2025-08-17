import java.rmi.Naming;
import java.rmi.registry.LocateRegistry;

public class Server {
    public static void main(String[] args) {
        try {
            LocateRegistry.createRegistry(1100);
            Calculator calc = new CalculatorImpl();
            Naming.rebind("rmi://localhost/CalculatorService", calc);
            System.out.println("Server ready");
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }
}