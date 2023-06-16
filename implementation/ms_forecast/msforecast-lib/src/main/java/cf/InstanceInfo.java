
package cf;


import java.io.Serializable;

public class InstanceInfo implements Serializable {
	
	private static final long serialVersionUID = 1L;
	private InstanceType type;
	private int port;
	private String ip;
	private String instanceID;
	
	public InstanceInfo(InstanceType type,int port, String ip,String id) {
		this.type = type;
		this.port = port;
		this.ip = ip;
		this.instanceID = id;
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
	
	public String getInstanceID() {
		return this.instanceID;
	}

	@Override
	public String toString() {
		return "InstanceInfo [type=" + type + ", port=" + port + ", ip=" + ip + ", instanceID=" + instanceID + "]";
	}
	
}
