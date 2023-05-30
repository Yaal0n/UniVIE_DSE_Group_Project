
package cf;


import java.io.Serializable;

public class InstanceInfo implements Serializable {
	
	@Override
	public String toString() {
		return null;
	}
	
	private InstanceType type;
	private int port;
	private String ip;
	private String id;
	
	public InstanceInfo(InstanceType type,int port, String ip, String id) {
		this.type = type;
		this.port = port;
		this.ip = ip;
		this.id = id;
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


	public String getId() {
		return id;
	}
	
}
