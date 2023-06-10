package cf;

public class MSExchangeRemoteObject implements IProcessRequest<Float,Float,String,String>{
	private int counter = 0;
	private Object lock = new Object();
	
	@Override
	public String process(RequestMessage request) {
		request.getParameterObject();
		System.out.println((ProsumerOffer)request.getParameterObject().getParam1());
		System.out.println(request.getMethodNameExchanged());
		System.out.println(request.getMethodNameForecast());
		System.out.println(request.getMethodNameProsumer());
		return "hello from Prosumer";
	}
}
 