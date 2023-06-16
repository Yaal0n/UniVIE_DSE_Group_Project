package ms_exchange.logic;

import java.io.IOException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class NewMsInstance {

	private static Logger logger = LoggerFactory.getLogger(NewMsInstance.class);

	private static boolean terminateFlag = false;

	public static void startNewInstance(int port, int portForReceiver) {
		Runnable newProcess = () -> {

			String microserviceJarPath = "build/libs/ms_exchange-lib.jar";

			try {
				ProcessBuilder processBuilder = new ProcessBuilder("java", "-jar", microserviceJarPath,
						String.valueOf(port), String.valueOf(portForReceiver));

				// Umleitung der Ausgabe des neuen Prozesses
				processBuilder.redirectOutput(ProcessBuilder.Redirect.INHERIT);

				logger.info("Command Executed: " + processBuilder.command());

				// Starten des neuen Prozesses
				Process microserviceInstance = processBuilder.start();
				logger.info("Instance builded");

				synchronized (NewMsInstance.class) {
					while (!terminateFlag) {
						try {
							NewMsInstance.class.wait();
						} catch (InterruptedException e) {
							e.printStackTrace();
						}
					}
				}

				int exitCode = microserviceInstance.waitFor();
				if (exitCode == 0) {
					System.out.println(port + ": Instance terminated");
					logger.info("Instance terminated successfully!");
				} else {
					System.out.println(port + ": Instance terminated");
					logger.warn("Filed to terminate Instance!");
				}

				// Instanz wurde terminiert
			} catch (IOException | InterruptedException e) {
				e.printStackTrace();
			}
		};
		Thread newProcessThread = new Thread(newProcess);
		newProcessThread.start();
	}

	public static void terminateInstance() {
		System.out.println("Instance terminated...");
		synchronized (NewMsInstance.class) {
			terminateFlag = true;
			NewMsInstance.class.notifyAll();
		}
	}
}
