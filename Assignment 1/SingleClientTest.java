public class SingleClientTest {
    public static void main(String[] args) {
        try {
            Calculator calc = (Calculator) java.rmi.Naming.lookup("rmi://localhost/CalculatorService");

            String clientId = "SingleClient";

            System.out.println("== Single Client Test ==");

            calc.pushValue(clientId, 10);
            calc.pushValue(clientId, 20);
            calc.pushValue(clientId, 30);

            calc.pushOperation(clientId, "max");  // Expect 30

            int result = calc.pop(clientId);
            System.out.println("Expected max = 30, Got: " + result);

            calc.pushValue(clientId, 15);
            calc.pushValue(clientId, 25);
            calc.pushValue(clientId, 35);
            calc.pushOperation(clientId, "gcd");  // Expect gcd = 5

            result = calc.pop(clientId);
            System.out.println("Expected gcd = 5, Got: " + result);

            calc.pushValue(clientId, 12);
            calc.pushValue(clientId, 18);
            calc.pushOperation(clientId, "lcm");  // Expect lcm = 36

            result = calc.pop(clientId);
            System.out.println("Expected lcm = 36, Got: " + result);

            System.out.println("Testing delayPop (2 sec):");
            calc.pushValue(clientId, 99);
            result = calc.delayPop(clientId, 2000);
            System.out.println("Expected 99, Got: " + result);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
