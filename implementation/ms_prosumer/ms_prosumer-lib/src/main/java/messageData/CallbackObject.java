package messageData;

import java.util.HashMap;


import sender.Callback;
import messages.ResponseMessage;


// get Responses from my send objects
public class CallbackObject implements Callback{
	private HashMap<String, ResponseMessage<?>> responses;

	@Override
	public void setResponses(HashMap<String, ResponseMessage<?>> responses) {
		this.responses = responses;
	}

	@Override
	public void onSuccess() {
		// System.out.println("Success"); // MOMO COMMENT
	}

	@Override
	public void onError() {
		//System.out.println("Error"); // MAKE LOG!!!
	}

}
