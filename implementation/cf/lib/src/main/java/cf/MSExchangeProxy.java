package cf;

public class MSExchangeProxy {
	private RequestorCoordinator coordinator;
	
	public MSExchangeProxy(RequestorCoordinator coor) {
		this.coordinator = coor;
	}
	public PollObject<?> asynch_callMSExchange(int param1) {
		PollObject pollObject = new PollObject();
		ParameterObject<Integer,String,Boolean> params = new ParameterObject<Integer,String,Boolean>(param1,null,null);
		InvocationData invocData = new InvocationData(params);
		invocData.setPollObject(pollObject);
		invocData.setServiceType(InstanceType.MSExchange);
		this.coordinator.submitTask(invocData);
		return pollObject;
	}
}
