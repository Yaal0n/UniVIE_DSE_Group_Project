package CF;

import java.io.Serializable;

public class RequestMessage <T> extends Message implements Serializable{
	private MethodName methodName ;
	private ParameterObject params;
	
	public RequestMessage(InstanceInfo sender,InstanceInfo reciever,ParameterObject params,MethodName methodName) {
		super(sender,reciever);
	}
	
	public MethodName getMethodType() {
		return this.methodName;
	}
	public ParameterObject getParameterObject() {
		return this.params;
	}
	public InstanceInfo getSenderInfo() {
		return super.getSender();
	}
	public InstanceInfo getRecieverInfo() {
		return super.getReceiver();
	}
}
