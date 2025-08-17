# Assignment 1 – Java RMI Stack Calculator

## Overview

This project implements a Java RMI-based calculator server that maintains a **shared stack**. Clients can remotely perform operations such as:
- Push values to the stack
- Apply stack-wide operations (`min`, `max`, `gcd`, `lcm`)
- Pop values (with optional delay)
- Check if the stack is empty

---

## 📁 File Structure

| File | Description |
|------|-------------|
| `Calculator.java` | Remote interface defining the available RMI methods |
| `CalculatorImplementation.java` | Server-side implementation with stack and logic |
| `CalculatorServer.java` | Starts the RMI registry and binds the service |
| `CalculatorClient.java` | CLI-based client to test remote operations |
| `README.md` | This file – how to compile and run the program |
|`SingleClientTest.java`| This file tests for single clients|
|`MultiClientTest.java`| This file tests for multiple clients|

---

## How to Compile

Ensure all .java files are in the same folder. Then run:

javac *.java


This compiles all source files in the directory.

## How to Run
Step 1: Start the RMI Registry
In a new terminal window, run:
rmiregistry
Leave this terminal window open.

Step 2: Start the Server
In another terminal:
java CalculatorServer


You should see:
Calculator server is ready.

Step 3: Run the Client
In a new terminal:
java CalculatorClient


You will see:
Connected to Calculator Server as: client-<UUID>

Enter commands like:

push 15
push 30
op gcd
pop
isempty
exit


## Automated Testing

This project includes two Java test files for verifying the functionality of the RMI-based calculator server:

SingleClientTest.java

This test simulates a single client session using the following operations:
Pushes three values, performs max, and checks the result.
Pushes three more values, performs gcd, and checks the result.
Pushes two values, performs lcm, and checks the result.
Verifies the delay pop functionality using a 2-second delay.

How to run:
java SingleClientTest

Expected output:
== Single Client Test ==
Expected max = 30, Got: 30
Expected gcd = 5, Got: 5
Expected lcm = 36, Got: 36
Testing delayPop (2 sec):
Expected 99, Got: 99
This ensures all remote methods (pushValue, pushOperation, pop, delayPop, isEmpty) work correctly for an individual client stack.

MultiClientTest.java

This test creates multiple concurrent clients, each with its own isolated stack, and verifies correct parallel behavior without stack conflicts.
Behavior:
Each client pushes two values into its own stack.
The main thread (as a separate client) pushes two values and performs a gcd operation, then pops the result.
How to run:
java MultiClientTest
Expected output:
client-Client-1 pushed: [45, 91]
client-Client-2 pushed: [77, 63]
client-Client-3 pushed: [12, 18]
client-Client-4 pushed: [66, 99]
Main thread popped final result: 6

## Bonus Feature – Client-Specific Stacks

This implementation supports a unique stack per client, meeting the bonus requirement.
How It Works:
Each client session generates a unique clientId. All RMI methods are passed this clientId, so each client interacts only with its own stack. Stack isolation is implemented using a Map<String, Stack<Integer>> on the server.

## Verification
When multiple clients are run in parallel (e.g., with CalculatorClient, MultiClientTest, or multiple terminals), each operates independently — confirmed by differing stack results and no interference.