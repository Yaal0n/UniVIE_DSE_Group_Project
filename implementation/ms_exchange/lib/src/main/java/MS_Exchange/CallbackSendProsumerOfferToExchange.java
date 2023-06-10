package ms_exchange;

import java.util.HashMap;

import cf.Callback;
import cf.ResponseMessage;

public class CallbackSendProsumerOfferToExchange implements Callback {
	private HashMap<String, ResponseMessage> response;

	public CallbackSendProsumerOfferToExchange() {
		super();
	}

	@Override
	public void setResponses(HashMap<String, ResponseMessage> responses) {
		this.response = response;
	}

	@Override
	public void onSuccess() {
		System.out.println("Success!!");
	}

	@Override
	public void onError() {
		System.err.println("Error!!");
	}

}
