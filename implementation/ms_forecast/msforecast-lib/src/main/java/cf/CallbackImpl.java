package cf;

import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;

public class CallbackImpl implements Callback{
	private HashMap<String,ResponseMessage> responses;
	private ErrorCode error;
	
	@Override
	public void onSuccess() {
		System.out.println("RESPONSESECALLBACK:" + responses);
	}

	@Override
	public void onError() {
		System.out.println("ERROR");
		
	}

	@Override
	public void setResponses(HashMap<String,ResponseMessage> responses) {
		this.responses = responses;	
	}
	
	
	
}
