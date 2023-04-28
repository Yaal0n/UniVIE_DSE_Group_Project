package CF;

import java.io.IOException;

public class Requestor implements Runnable {

	private InstanceInfo targetInfo;
	private InstanceInfo senderInfo;
	private MethodType methodName;
	private ParameterObject params;
	private PollObject pollObject;
	
	public Requestor(InstanceInfo targetInfo, InstanceInfo senderInfo, MethodType methodName, ParameterObject params,PollObject object) {
	}

	@Override
	public void run() {
	
	}

	private RequestMessage createRequestMessage(InstanceInfo sender, InstanceInfo target, ParameterObject params,MethodType methodName) {
		return null;
	}
	
}
