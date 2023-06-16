package cf;

import java.util.LinkedList;

public class MSExchangeRemoteObject implements IProcessRequest<Float,Float,String,String>{
	private int counter = 0;
	private Object lock = new Object();
	
	@Override
	public String process(RequestMessage request) {
		++counter;
		return "Counter: " + counter;
	}
}
 