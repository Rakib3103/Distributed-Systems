all:
	javac *.java

rmiregistry:
	rmiregistry &

run-server:
	java CalculatorServer

run-client:
	java CalculatorClient

run-single-test:
	java SingleClientTest

run-multi-test:
	java MultiClientTest

clean:
	rm -f *.class