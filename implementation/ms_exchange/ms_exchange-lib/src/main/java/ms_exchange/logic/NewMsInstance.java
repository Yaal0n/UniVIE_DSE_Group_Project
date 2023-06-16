package ms_exchange.logic;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class NewMsInstance {

	private static Logger logger = LoggerFactory.getLogger(NewMsInstance.class);

	private static boolean terminateFlag = false;

	public static void startNewInstance(int port, int portForReceiver) {
		Runnable newProcess = () -> {

			String javaPath = "C:\\Program Files\\Java\\jdk-17.0.1\\bin\\javaw.exe";

			// Pfad zur Jar-Datei des Microservices
			// String microserviceJarPath =
			// "C:\\Users\\kilia\\git\\DSE_Team_101\\implementation\\ms_exchange\\ms_exchange-lib\\build\\libs\\ms_exchange-lib.jar";
			// String microserviceJarPath =
			// Paths.get("ms_exchange-lib/build/libs/ms_exchange-lib.jar").toString();
			String microserviceJarPath = "build/libs/ms_exchange-lib.jar";

			// Verzeichnis, in dem der neue Prozess ausgefhrt werden soll
			// String workingDirectory = "C:\\Users\\kilia\\Desktop";

			// Starten einer neuen Instanz des Microservices
			System.out.println("Start new Instance");

			try {
				// Erstellen des ProcessBuilder fr den Java-Befehl
				ProcessBuilder processBuilder = new ProcessBuilder("java", "-jar", microserviceJarPath,
						String.valueOf(port), String.valueOf(portForReceiver));
				// ProcessBuilder processBuilder = new ProcessBuilder("notepad.exe",
				// "test.txt");

				// int newPort = port + 1;
				// processBuilder.environment().put("PORT", String.valueOf(newPort));

				// Setzen des Arbeitsverzeichnisses
				// processBuilder.directory(new File("C:\\Users\\kilia\\OneDrive\\Desktop"));

				// Umleitung der Ausgabe des neuen Prozesses
				// processBuilder.redirectOutput(ProcessBuilder.Redirect.INHERIT);

				logger.info("Command Executed: " + processBuilder.command());

				// Starten des neuen Prozesses
				Process microserviceInstance = processBuilder.start();
				logger.info("Instance builded");
				processBuilder.redirectErrorStream(true);

				// processBuilder.redirectErrorStream();

				// Lesen und berprfen Sie die Ausgabe des Prozesses

				BufferedReader reader = new BufferedReader(
						new InputStreamReader(microserviceInstance.getInputStream()));
				String line;
				while ((line = reader.readLine()) != null) {
					System.out.println("Everything from Instance " + port + ": " + line);
				}

				synchronized (NewMsInstance.class) {
					while (!terminateFlag) {
						try {
							System.out.println("HEYYY");
							NewMsInstance.class.wait();
						} catch (InterruptedException e) {
							e.printStackTrace();
						}
					}
				}

				int exitCode = microserviceInstance.waitFor();
				if (exitCode == 0) {
					System.out.println("Instance TErminiert!!!");
					logger.info("Instance terminated successfully!");
				} else {
					logger.warn("Filed to terminate Instance!");
				}

				// Instanz wurde terminiert
				logger.info("Instance terminated");
				System.out.println("Ich bin hier!!");
			} catch (IOException | InterruptedException e) {
				e.printStackTrace();
			}
		};
		Thread newProcessThread = new Thread(newProcess);
		newProcessThread.start();
	}

	public static void terminateInstance() {
		System.out.println("Instance TErminiert!!...");
		System.exit(0);
		synchronized (NewMsInstance.class) {
			terminateFlag = true;
			System.out.println("SUII!!");
			NewMsInstance.class.notifyAll();
		}
		System.out.println("Instance TErminiert!!...");
		logger.info("Instance Termination Requested...");
	}
}
