import java.rmi.Naming;

public class Client {
    public static void main(String[] args) {
        try {
            Calculator calc = (Calculator) Naming.lookup("rmi://localhost/CalculatorService");
            System.out.println("Result: " + calc.add(10, 20));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
