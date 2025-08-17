import java.rmi.server.UnicastRemoteObject;
import java.rmi.RemoteException;
import java.util.*;

public class CalculatorImplementation extends UnicastRemoteObject implements Calculator {
    private final Map<String, Stack<Integer>> clientStacks;

    public CalculatorImplementation() throws RemoteException {
        super();
        clientStacks = new HashMap<>();
    }

    private Stack<Integer> getStack(String clientId) {
        return clientStacks.computeIfAbsent(clientId, k -> new Stack<>());
    }

    @Override
    public synchronized void pushValue(String clientId, int val) {
        getStack(clientId).push(val);
        System.out.println("[" + clientId + "] Pushed: " + val);
    }

    @Override
    public synchronized void pushOperation(String clientId, String operator) throws RemoteException {
        Stack<Integer> stack = getStack(clientId);
        if (stack.isEmpty()) return;

        int result = stack.pop();
        while (!stack.isEmpty()) {
            int next = stack.pop();
            switch (operator) {
                case "min":
                    result = Math.min(result, next); break;
                case "max":
                    result = Math.max(result, next); break;
                case "gcd":
                    result = gcd(result, next); break;
                case "lcm":
                    result = lcm(result, next); break;
                default:
                    throw new RemoteException("Invalid operation: " + operator);
            }
        }
        stack.push(result);
        System.out.println("[" + clientId + "] Operation " + operator + ", result: " + result);
    }

    @Override
    public synchronized int pop(String clientId) throws RemoteException {
        Stack<Integer> stack = getStack(clientId);
        if (stack.isEmpty()) throw new RemoteException("Stack is empty.");
        int val = stack.pop();
        System.out.println("[" + clientId + "] Popped: " + val);
        return val;
    }

    @Override
    public synchronized boolean isEmpty(String clientId) {
        return getStack(clientId).isEmpty();
    }

    @Override
    public synchronized int delayPop(String clientId, int millis) throws RemoteException {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            throw new RemoteException("Interrupted during delayPop", e);
        }
        return pop(clientId);
    }

    private int gcd(int a, int b) {
        return b == 0 ? Math.abs(a) : gcd(b, a % b);
    }

    private int lcm(int a, int b) {
        return Math.abs(a * b) / gcd(a, b);
    }
}
