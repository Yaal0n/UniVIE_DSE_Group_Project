package cf;


public class MSForeCastProxy{
	private RequestorCoordinator coordinator;
	
	public MSForeCastProxy(RequestorCoordinator coor) {
		this.coordinator = coor;
	}
	public void getForecast(Callback callback, boolean broadcasting) {
		ParameterObject<Integer,String,Boolean> params = new ParameterObject<Integer,String,Boolean>(null,null,null);
		InvocationData invocData = new InvocationData(params,callback.getTargetInstanceID());
		invocData.setCallbackObject(callback);;
		invocData.setServiceType(InstanceType.MSForecast);
		invocData.setBroadcasting(broadcasting);
		this.coordinator.submitTask(invocData);
	} 
}
