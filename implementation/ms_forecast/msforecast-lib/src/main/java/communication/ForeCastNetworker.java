package communication;

import Execution.ForeCastExecutor;
import cf.CommunicationFramework;
import cf.IProcessRequest;
import cf.InstanceType;
import cf.MSForeCastRemoteObject;
import cf.MSForecastMethods;
import cf.RecieverBroker;
import cf.RequestMessage;
import cf.SenderBroker;
import helper.EForeCastPeriod;
import main.EPredictionType;

public class ForeCastNetworker implements IProcessRequest<String, String, String, String> {
    private String ip = "localhost";
    private int sendingPort;
    private int receivingPort;
    private SenderBroker senderBroker;
    private RecieverBroker<?> recieverBroker;
    private ForeCastExecutor msForecast;
    
    public ForeCastNetworker(/*int receivePort, int sendPort*/) {
    	super();
//    	sendingPort = sendPort;
//    	receivingPort = receivePort;
//    	ip = ipAddress;
//    	sendPortNumber = sendPort;
//    	receivePortNumber = receivePort;
    	msForecast = new ForeCastExecutor();
    	
    	CommunicationFramework<?> communicationFramework = CommunicationFramework.getInstance();
		senderBroker = communicationFramework.createSenderBroker(9000, "localhost","msforecast", InstanceType.MSForecast);
		senderBroker.startRequestor();
    	
		recieverBroker = communicationFramework.createRecieverBroker(4000, "localhost","msforecast",InstanceType.MSForecast);
		IProcessRequest<String, String, String, String> remoteObject = this;
		recieverBroker.registerRemoteObject(remoteObject);
		recieverBroker.startListening();
    }

	@Override
	public String process(RequestMessage request) {
		if(request.getMethodNameForecast() == MSForecastMethods.calculateForeCast) {
//			EPredictionType predType = (EPredictionType) request.getParameterObject().getParam1();
//			String id = request.getSenderInfo().getInstanceID();
			
			//Testing
			//System.out.println(request.getSenderInfo() + "für Producer/Consumer: " + (String)request.getParameterObject().getParam2());
			
			var param1 = (EPredictionType)request.getParameterObject().getParam1();
			var param2 = (String)request.getParameterObject().getParam2();

			System.out.println("MSForecast bekommt folgende werte Param1: " + param1 + " und Param2: " + param2);
			msForecast.calculateForeCast(request, senderBroker);
		}
		
		return "Calculation started";
		
	}

}
