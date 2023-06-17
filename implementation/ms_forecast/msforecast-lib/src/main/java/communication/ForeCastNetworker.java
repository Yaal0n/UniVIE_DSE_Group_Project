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
    private SenderBroker senderBroker;
    private RecieverBroker recieverBroker;
    private ForeCastExecutor msForecast;
    private int senderPort = 9000;
    private int receiverPort = 4000;
    private static Logger logger = LoggerFactory.getLogger(ForeCastExecutor.class);
    String locaIP = "localhost";
    String vpnIP = "10.101.101.9";
    
    public ForeCastNetworker() {
    	super();

    	msForecast = new ForeCastExecutor();
    	
    	CommunicationFramework communicationFramework = CommunicationFramework.getInstance();
		senderBroker = communicationFramework.createSenderBroker(senderPort, vpnIP,"msforecast", InstanceType.MSForecast);
		senderBroker.startRequestor();
    	
		recieverBroker = communicationFramework.createRecieverBroker(receiverPort, vpnIP,"msforecast",InstanceType.MSForecast);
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
