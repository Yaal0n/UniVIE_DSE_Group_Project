package cf;


public class MSForeCastProxy{
	private RequestorCoordinator coordinator;
	
	public MSForeCastProxy(RequestorCoordinator coor) {
		this.coordinator = coor;
	}
	public PollObject<?> asynch_getCounter(int param1,String param2,boolean param3) {
		
		PollObject pollObject = new PollObject();
		ParameterObject<Integer,String,Boolean> params = new ParameterObject<Integer,String,Boolean>(param1,param2,param3);
		InvocationData invocData = new InvocationData(params);
		invocData.setPollObject(pollObject);
		invocData.setServiceType(InstanceType.MSForecast);
		
		this.coordinator.submitTask(invocData);
		return pollObject;
	}
}
