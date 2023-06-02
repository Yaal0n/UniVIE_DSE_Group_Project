package cf;

public class MSExchangeRemoteObject implements IProcessRequest<Integer,String,Boolean,String>{
	private int counter = 0;
	private Object lock = new Object();
	
	@Override
	public String process(ParameterObject<Integer,String,Boolean> params) {
		synchronized(lock) {
			return "ARARAY";
		}
	}
}
