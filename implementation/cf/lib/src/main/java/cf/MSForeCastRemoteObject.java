package cf;

public class MSForeCastRemoteObject implements IProcessRequest<Float,Float,String,String>{
	private int counter = 0;
	private Object lock = new Object();
	
	
	@Override
	public String process(ParameterObject<Float,Float,String> params) {
		System.out.println("SuccessfullyCalled");
		//other logic
		return "currentForecast";
	}
}
