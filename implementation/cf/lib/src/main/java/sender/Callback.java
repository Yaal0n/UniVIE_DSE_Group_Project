package sender;

import java.util.HashMap;

import messages.ResponseMessage;


public interface Callback {
	public void setResponses(HashMap<String,ResponseMessage<?>> responses);
	public void onSuccess();
	public void onError();
}



