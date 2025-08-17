import java.rmi.Naming;
import java.rmi.registry.LocateRegistry;

public class CalculatorServer {
    public static void main(String[] args) {
        try {
            //LocateRegistry.createRegistry(1099);
            Calculator calc = new CalculatorImplementation();
            Naming.rebind("rmi://localhost/CalculatorService", calc);
            System.out.println("Calculator server is ready.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
