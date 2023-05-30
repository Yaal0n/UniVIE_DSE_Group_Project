package ms_exchange_launcher;

import java.io.File;
import java.io.IOException;

public class MsExchangeLauncher {

	public static void main(String[] args) {
		String configurationFile = "config.properties";
		String javaPath = "C:\\Program Files\\Java\\jdk-17.0.1\\bin\\java.exe"; // Pfad zum Java-Ausführungsprogramm
		String jarPath = "C:\\Users\\kilia\\git\\DSE_Team_101\\implementation\\ms_exchange\\lib\\build\\libs\\lib.jar"; // Pfad
																														// zur
																														// JAR-Datei
		try {
			System.out.println("Started");
			ProcessBuilder msBuilder = new ProcessBuilder(javaPath, "-jar", jarPath, configurationFile);
			msBuilder.directory(new File("C:\\Users\\kilia\\OneDrive\\Desktop"));
			System.out.println("Started oe");
			Process microserviceInstance = msBuilder.start();
			System.out.println("dfs");
			// Optional: Speichern Sie die Process-Instanzen, um sie später zu beenden oder
			// zu verwalten
			// List<Process> vehicleInstances = new ArrayList<>();
			// vehicleInstances.add(vehicleInstance);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
}
