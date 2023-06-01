package cf;
//MSForecast,MSExchange,MSProsumer
//Integer,String,Boolean
public class MSForeCastProxy{
	private RequestorCoordinator coordinator;
	private String ipAdress;
	private int portNumber;
	
	public MSForeCastProxy(RequestorCoordinator coor) {
		this.coordinator = coor;
		this.ipAdress = "localhost";//provisorisch
		this.portNumber = 1234; //provisorisch
	}
	
	
	public PollObject<?> asynch_getCounter(int param1,String param2,boolean param3) {
		PollObject pollObject = new PollObject();
		ParameterObject<Integer, String,Boolean> params = new ParameterObject<>(param1,param2,param3);
		InvocationData invocData = new InvocationData(params,ipAdress,portNumber);
		invocData.setPollObject(pollObject);
		invocData.setServiceType(InstanceType.MSForecast);
		this.coordinator.submitTask(invocData);
		return pollObject;
	}
}
