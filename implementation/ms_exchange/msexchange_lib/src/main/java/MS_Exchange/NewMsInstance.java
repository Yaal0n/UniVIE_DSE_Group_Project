package ms_exchange;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class NewMsInstance {

	public static void startNewInstance(int port, int portForReceiver) {
		Runnable newProcess = () -> {

			String javaPath = "C:\\Program Files\\Java\\jdk-17.0.1\\bin\\javaw.exe";

			// Pfad zur Jar-Datei des Microservices
			String microserviceJarPath = "C:\\Users\\kilia\\git\\DSE_Team_101\\implementation\\ms_exchange\\lib\\build\\libs\\lib.jar";

			// Verzeichnis, in dem der neue Prozess ausgeführt werden soll
			// String workingDirectory = "C:\\Users\\kilia\\Desktop";

			// Starten einer neuen Instanz des Microservices
			System.out.println("Start new Instance");

			try {
				// Erstellen des ProcessBuilder für den Java-Befehl
				ProcessBuilder processBuilder = new ProcessBuilder(javaPath, "-jar", microserviceJarPath,
						String.valueOf(port), String.valueOf(portForReceiver));
				// ProcessBuilder processBuilder = new ProcessBuilder("notepad.exe",
				// "test.txt");

				// int newPort = port + 1;
				// processBuilder.environment().put("PORT", String.valueOf(newPort));

				// Setzen des Arbeitsverzeichnisses
				// processBuilder.directory(new File("C:\\Users\\kilia\\OneDrive\\Desktop"));
				System.out.println("command: " + processBuilder.command());

				// Starten des neuen Prozesses
				Process microserviceInstance = processBuilder.start();
				System.out.println("Instance builded");
				processBuilder.redirectErrorStream(true);

				System.out.println(processBuilder.redirectErrorStream());

				// Lesen und überprüfen Sie die Ausgabe des Prozesses
				BufferedReader reader = new BufferedReader(
						new InputStreamReader(microserviceInstance.getInputStream()));
				String line;
				while ((line = reader.readLine()) != null) {
					System.out.println(line);
				}
				// Thread.sleep(1111110);
				// Überprüfen Sie die Exit-Code des Prozesses
				int exitCode = microserviceInstance.waitFor();
				if (exitCode == 0) {
					// Die Instanz wurde erfolgreich beendet
				} else {
					// Es ist ein Fehler aufgetreten
				}
			} catch (IOException | InterruptedException e) {
				e.printStackTrace();
			}
		};
		Thread newProcessThread = new Thread(newProcess);
		newProcessThread.start();
	}

	public static void terminateInstance() {
		System.out.println("Instance Terminated...");
		System.exit(0); // successful termination
	}
}