package cf;

public class InvocationData {
	
	private ParameterObject<?,?,?> params;
	private String ipAdress;
	private int port;
	
	public InvocationData(ParameterObject<?,?,?> params, String ip, int port) {
		this.ipAdress = ip;
		this.port = port;
		this.params = params;
	}

	public ParameterObject<?, ?, ?> getParams() {
		return params;
	}

	public String getIpAdress() {
		return ipAdress;
	}

	public int getPort() {
		return port;
	}
}
