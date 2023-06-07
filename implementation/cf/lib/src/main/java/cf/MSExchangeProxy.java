package cf;

public class MSExchangeProxy {
	private RequestorCoordinator coordinator;
	
	public MSExchangeProxy(RequestorCoordinator coor) {
		this.coordinator = coor;
	}

	public void asynch_callMSExchange(Callback callback, int param1) {
		ParameterObject<Integer,String,Boolean> params = new ParameterObject<Integer,String,Boolean>(param1,null,null);
		InvocationData invocData = new InvocationData(params,callback.getTargetInstanceID());
		invocData.setCallbackObject(callback);
		invocData.setServiceType(InstanceType.MSExchange);
		this.coordinator.submitTask(invocData);
	} 
}
