package messageData;

import java.util.HashMap;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import consumer.ConsumerService;
import sender.Callback;
import messages.ResponseMessage;


// get Responses from my send objects
public class CallbackObject implements Callback{
	private HashMap<String, ResponseMessage<?>> responses;
	private static final Logger LOG = LoggerFactory.getLogger(ConsumerService.class);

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
		//LOG.error("Callback Object Error: Cannot get response from sent object!");
	}

}
