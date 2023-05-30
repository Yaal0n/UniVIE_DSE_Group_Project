package cf;

import java.io.Serializable;

public class RequestMessage extends Message implements Serializable{
	private ParameterObject<?, ?, ?> params;
	private String correlationID;
	
	public RequestMessage(InstanceInfo sender,InstanceInfo reciever,ParameterObject<?, ?, ?> params) {
		super(sender,reciever);
		this.params = params;
	}
	
	
	public ParameterObject<?, ?, ?> getParameterObject() {
		return this.params;
	}
	public InstanceInfo getSenderInfo() {
		return super.getSender();
	}
	public InstanceInfo getRecieverInfo() {
		return super.getReceiver();
	}
	
	public void setUUID(String id) {
		this.correlationID = id;
	}
	public String getUUID(String id) {
		return this.correlationID;
	}
}
