package cf;

public class MSExchangeRemoteObject implements IProcessRequest<Float,Float,String,String>{
	private int counter = 0;
	private Object lock = new Object();
	
	@Override
	public String process(ParameterObject<Float,Float,String> params) {
		System.out.println("MSEXCHANGE OBJECT CALLED!" + params.getParam1());
		synchronized(lock) {
			return "ArrayFromEXCHANGE";
		}
	}
}
 