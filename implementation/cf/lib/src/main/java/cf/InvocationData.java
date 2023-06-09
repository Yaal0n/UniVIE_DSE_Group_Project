package cf;

public class InvocationData {
	
	private ParameterObject<?,?,?> params;
	private String correlationID;
	private InstanceType serviceType;
	private Callback callbackObject;
	private String targetInstanceID;
	
	private boolean broadcasting = false;
	
	
	public InvocationData(ParameterObject<?,?,?> params,String targetInstanceID) {
		this.params = params;
		this.targetInstanceID = targetInstanceID;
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
	
	public String getTargetInstanceID() {
		return this.targetInstanceID;
	}
	
	public boolean isBroadcasting() {
		return this.broadcasting;
	}
	
	public void setBroadcasting(boolean bool) {
		this.broadcasting = bool;
	}
}
