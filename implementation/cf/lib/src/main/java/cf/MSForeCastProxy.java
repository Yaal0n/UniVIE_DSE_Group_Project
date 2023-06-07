package cf;


public class MSForeCastProxy{
	private RequestorCoordinator coordinator;
	
	public MSForeCastProxy(RequestorCoordinator coor) {
		this.coordinator = coor;
	}
	public void asynch_getCounter(Callback callback,int param1,String param2,boolean param3) {
		ParameterObject<Integer,String,Boolean> params = new ParameterObject<Integer,String,Boolean>(param1,param2,param3);
		InvocationData invocData = new InvocationData(params,callback.getTargetInstanceID());
		invocData.setCallbackObject(callback);;
		invocData.setServiceType(InstanceType.MSForecast);
		this.coordinator.submitTask(invocData);
	} 
}
