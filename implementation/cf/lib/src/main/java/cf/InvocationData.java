package cf;

public class InvocationData {
	
	private ParameterObject<?,?,?> params;
	private String ipAdress;
	private int port;
	private String correlationID;
	
	private PollObject pollObject;
	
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
	
	public void setPollObject(PollObject object) {
		this.pollObject = object;
	}
	public void setUUID(String id) {
		this.correlationID = id;
	}
	public String getUUID() {
		return this.correlationID;
	}
}
