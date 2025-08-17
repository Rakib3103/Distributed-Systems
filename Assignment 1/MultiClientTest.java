public class MultiClientTest {
    public static void main(String[] args) {
        Runnable task = () -> {
            try {
                Calculator calc = (Calculator) java.rmi.Naming.lookup("rmi://localhost/CalculatorService");

                String clientId = "client-" + Thread.currentThread().getName();
                int a = (int)(Math.random() * 100 + 1);
                int b = (int)(Math.random() * 100 + 1);

                calc.pushValue(clientId, a);
                calc.pushValue(clientId, b);
                System.out.println(clientId + " pushed: [" + a + ", " + b + "]");

            } catch (Exception e) {
                System.err.println(Thread.currentThread().getName() + " ERROR: " + e.getMessage());
            }
        };

        for (int i = 1; i <= 4; i++) {
            Thread t = new Thread(task, "Client-" + i);
            t.start();
        }

        try {
            Thread.sleep(1000); // wait for all pushers
            Calculator calc = (Calculator) java.rmi.Naming.lookup("rmi://localhost/CalculatorService");

            String masterClientId = "client-master";
            calc.pushValue(masterClientId, 12);
            calc.pushValue(masterClientId, 18);
            calc.pushOperation(masterClientId, "gcd");
            int result = calc.pop(masterClientId);
            System.out.println("Main thread popped final result: " + result);
        } catch (Exception e) {
            System.err.println("Main thread ERROR: " + e.getMessage());
        }
    }
}
