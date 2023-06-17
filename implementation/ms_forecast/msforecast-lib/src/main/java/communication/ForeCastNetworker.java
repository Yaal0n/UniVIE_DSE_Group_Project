package communication;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import Execution.ForeCastExecutor;

import helper.EForeCastPeriod;
import messageData.EPredictionType;
import messages.RequestMessage;
import methodTypes.MSForecastMethods;
import models.InstanceType;
import reciever.IProcessRequest;
import reciever.RecieverBroker;
import sender.SenderBroker;
import cf.CommunicationFramework;

public class ForeCastNetworker implements IProcessRequest<String>{
//    private String ip = "localhost";
    private int sendingPort;
    private int receivingPort;
    private SenderBroker senderBroker;
    private RecieverBroker recieverBroker;
    private ForeCastExecutor msForecast;
    private static Logger logger = LoggerFactory.getLogger(ForeCastExecutor.class);
    String locaIP = "localhost";
    String vpnIP = "10.101.101.9";
    
    public ForeCastNetworker() {
    	super();
//    	sendingPort = sendPort;
//    	receivingPort = receivePort;
//    	ip = ipAddress;
//    	sendPortNumber = sendPort;
//    	receivePortNumber = receivePort;
    	msForecast = new ForeCastExecutor();
    	
    	CommunicationFramework communicationFramework = CommunicationFramework.getInstance();
		senderBroker = communicationFramework.createSenderBroker(9000, vpnIP,"msforecast", InstanceType.MSForecast);
		senderBroker.startRequestor();
    	
		recieverBroker = communicationFramework.createRecieverBroker(4000, vpnIP,"msforecast",InstanceType.MSForecast);
		IProcessRequest<String> remoteObject = this;
		recieverBroker.registerRemoteObject(remoteObject);
		recieverBroker.startListening();
    }

	@Override
	public String process(RequestMessage request) {
		if(request.getMethodNameForecast() == MSForecastMethods.calculateForeCast) {
			logger.debug("Received request");
			
			msForecast.calculateForeCast(request, senderBroker);
		}
		
		return "Calculation started";
	}

}
