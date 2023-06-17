package communication;

import java.util.HashMap;


import Execution.ForeCastExecutor;
import messages.ResponseMessage;
import sender.Callback;

public class ForeCastCallbackObject implements Callback {
	private HashMap<String, ResponseMessage<?>> response;
	//private static Logger logger = LoggerFactory.getLogger(ForeCastCallbackObject.class);

	public ForeCastCallbackObject() {
		super();
	}
	

	@Override
	public void onSuccess() {
		//logger.info("CallbackObject success!");
		System.out.println("CallbackObject success!");
	}

	@Override
	public void onError() {
		//logger.info("CallbackObject error!");
		System.out.println("CallbackObject error!");

	}


	@Override
	public void setResponses(HashMap<String, ResponseMessage<?>> arg0) {
		response = arg0;
	}

}
