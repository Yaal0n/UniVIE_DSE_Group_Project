package cf;

public class InvocationData {
	
	private ParameterObject<?,?,?> params;
	private String correlationID;
	private InstanceType serviceType;
	private Callback callbackObject;
	
	public InvocationData(ParameterObject<?,?,?> params) {
		this.params = params;
	}

	public ParameterObject<?, ?, ?> getParams() {
		return params;
	}
	
	public void setCallbackObject(Callback object) {
		this.callbackObject = object;
	}
	public void setUUID(String id) {
		this.correlationID = id;
	}
	public String getUUID() {
		return this.correlationID;
	}
	public void setServiceType(InstanceType type) {
		this.serviceType = type;
	}
	
	public InstanceType getServiceType() {
		return this.serviceType;
	}
	
	public Callback getCallbackObject() {
		return this.callbackObject;
	}
}
