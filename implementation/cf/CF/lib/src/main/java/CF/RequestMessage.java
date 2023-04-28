package CF;

import java.io.Serializable;

public class RequestMessage <T> implements Serializable{
	private InstanceInfo sender;
	private InstanceInfo reciever;
	private MethodType methodName ;
	private ParameterObject params;
	private T result;
	
	
	public RequestMessage(InstanceInfo sender,InstanceInfo reciever,ParameterObject params,MethodType methodName) {
	
	}
	public void setResult(T result) {
		this.result = result;
	}
	public T getResult() {
		return this.result;
	}
	public MethodType getMethodType() {
		return this.methodName;
	}
	public ParameterObject getParameterObject() {
		return this.params;
	}
	public InstanceInfo getSenderInfo() {
		return this.sender;
	}
}
