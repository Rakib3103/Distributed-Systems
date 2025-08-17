import java.rmi.Naming;
import java.util.Scanner;
import java.util.UUID;

public class CalculatorClient {
    public static void main(String[] args) {
        try {
            Calculator calc = (Calculator) Naming.lookup("rmi://localhost/CalculatorService");
            Scanner scanner = new Scanner(System.in);
            String input;

            // Generate a unique client ID for this session
            String clientId = "client-" + UUID.randomUUID().toString();
            System.out.println("Connected to Calculator Server as: " + clientId);
            System.out.println("Commands: push <val>, op <min|max|gcd|lcm>, pop, delay <ms>, isempty, exit");

            while (true) {
                System.out.print("> ");
                input = scanner.nextLine().trim();

                if (input.startsWith("push")) {
                    int val = Integer.parseInt(input.split(" ")[1]);
                    calc.pushValue(clientId, val);
                } else if (input.startsWith("op")) {
                    String op = input.split(" ")[1];
                    calc.pushOperation(clientId, op);
                } else if (input.equals("pop")) {
                    System.out.println("Popped: " + calc.pop(clientId));
                } else if (input.startsWith("delay")) {
                    int ms = Integer.parseInt(input.split(" ")[1]);
                    System.out.println("Delayed Pop Result: " + calc.delayPop(clientId, ms));
                } else if (input.equals("isempty")) {
                    System.out.println("Stack empty: " + calc.isEmpty(clientId));
                } else if (input.equals("exit")) {
                    break;
                } else {
                    System.out.println("Unknown command.");
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
