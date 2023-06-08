
package cf;


import java.io.Serializable;

public class InstanceInfo implements Serializable {
	
	private InstanceType type;
	private int port;
	private String ip;
	
	public InstanceInfo(InstanceType type,int port, String ip) {
		this.type = type;
		this.port = port;
		this.ip = ip;
	}

	public InstanceType getType() {
		return type;
	}

	public int getPort() {
		return port;
	}

	public String getIp() {
		return ip;
	}
	
}
