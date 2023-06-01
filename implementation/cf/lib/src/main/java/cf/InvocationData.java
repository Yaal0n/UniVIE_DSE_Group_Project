package cf;

public class InvocationData {
	
	private ParameterObject<?,?,?> params;
	private String correlationID;
	private InstanceType serviceType;
	private PollObject pollObject;
	
	public InvocationData(ParameterObject<?,?,?> params) {
		this.params = params;
	}

	public ParameterObject<?, ?, ?> getParams() {
		return params;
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
	public void setServiceType(InstanceType type) {
		this.serviceType = type;
	}
	
	public InstanceType getServiceType() {
		return this.serviceType;
	}
}
