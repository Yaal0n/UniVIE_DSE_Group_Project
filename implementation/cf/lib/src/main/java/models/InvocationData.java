package models;

import messages.RequestMessage;
import sender.Callback;

public class InvocationData {
	
	private RequestMessage request;
	private Callback callback;
	
	public InvocationData(RequestMessage request,Callback callback){
		this.request = request;
		this.callback = callback;
	}

	public RequestMessage getRequest() {
		return request;
	}

	public void setRequest(RequestMessage request) {
		this.request = request;
	}

	public Callback getCallback() {
		return callback;
	}

	public void setCallback(Callback callback) {
		this.callback = callback;
	}
	
	
}

