package CF;

import java.io.IOException;

public class Requestor implements Runnable {

	private InstanceInfo targetInfo;
	private InstanceInfo senderInfo;
	private MethodName methodName;
	private ParameterObject params;
	private PollObject pollObject;
	
	public Requestor(InstanceInfo recieverInfo, InstanceInfo targetInfo, MethodName methodName, ParameterObject params) {
	
	}

	@Override
	public void run() {
	
	}
	
	public void setCurrentPollObject(PollObject pollObject) {
		this.pollObject = pollObject;
	}

	private RequestMessage createRequestMessage() {
		return null;
	}
	
}
