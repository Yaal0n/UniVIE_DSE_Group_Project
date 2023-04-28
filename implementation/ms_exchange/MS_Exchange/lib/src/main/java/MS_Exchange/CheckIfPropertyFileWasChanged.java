package MS_Exchange;

import java.util.Properties;

public class CheckIfPropertyFileWasChanged implements Runnable {

	Properties configFile;

	public CheckIfPropertyFileWasChanged(Properties configFile) {
		super();
		this.configFile = configFile;
	}

	@Override
	public void run() {
		// TODO Auto-generated method stub

	}

}
