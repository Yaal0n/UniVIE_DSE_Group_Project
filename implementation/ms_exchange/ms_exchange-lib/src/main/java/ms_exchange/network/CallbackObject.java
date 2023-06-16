package ms_exchange.network;

import java.util.HashMap;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import messages.ResponseMessage;
import sender.Callback;

public class CallbackObject implements Callback {
	private HashMap<String, ResponseMessage<?>> response;

	private static Logger logger = LoggerFactory.getLogger(CallbackObject.class);

	public CallbackObject() {
		super();
	}

	@Override
	public void setResponses(HashMap<String, ResponseMessage<?>> response) {
		this.response = response;
	}

	@Override
	public void onSuccess() {
		logger.info("Callback: OnSuccess");
	}

	@Override
	public void onError() {
		logger.error("Callback: Error!!");
	}
}
