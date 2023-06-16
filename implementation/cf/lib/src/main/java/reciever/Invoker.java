
package reciever;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.InetAddress;
import java.util.Map;

import cf.Marshaller;
import messageEnums.DiscoveryStatus;
import messageEnums.ErrorCode;
import messages.RequestMessage;
import messages.ResponseMessage;
import models.InstanceInfo;
import models.ParameterObject;


public class Invoker <T>{
	private IProcessRequest<?> remoteObject;
	private InstanceInfo myHostInfos;
	private Map<String, ResponseMessage<?>> alreadyRecieved;
	
	public Invoker(IProcessRequest<?> remoteObject,InstanceInfo myHostInfos,Map<String,ResponseMessage<?>> allUUIDS) {
		this.remoteObject = remoteObject;
		this.myHostInfos = myHostInfos;
		this.alreadyRecieved = allUUIDS;
	}
	

	public DatagramPacket invoke(byte[] data, Object lock) {
		ResponseMessage<T> response = new ResponseMessage<T>(null,null);
		DatagramPacket packet = null;
		try {
			RequestMessage request = (RequestMessage) Marshaller.unmarshallRequest(data);	
			
			response.setCorrelationID(request.getCorrelationID());
			response.setSender(request.getSenderInfo());
			response.setReciever(this.myHostInfos);
			
			ParameterObject params = request.getParameterObject();
			
			
			if(request.getDiscoveryStatus() == DiscoveryStatus.DISCOVERY) {			
				response.setDiscoveryStatus(DiscoveryStatus.DISCOVERY);;
				response.setReciever(myHostInfos);
				packet = this.createDatagramPacket(response);
				return packet;
			}
			
			synchronized(lock) {
				if(this.alreadyRecieved.containsKey(response.getCorrelationID())) {
					return packet = this.createDatagramPacket(this.alreadyRecieved.get(response.getCorrelationID()));
				}
				T result = (T) remoteObject.process(request);
				response.setResult(result);
				response.setErrorCode(ErrorCode.OK);
				packet = this.createDatagramPacket(response);
				this.alreadyRecieved.put(response.getCorrelationID(), response);
			}
			return packet;
			
		} catch (ClassNotFoundException | IOException e) {
			response.setErrorCode(ErrorCode.INVOCATION_FAILED);
			try {
				packet = this.createDatagramPacket(response);
			} catch (IOException e1) {
				e1.printStackTrace();
			}
			e.printStackTrace();
		}
		return packet;
	}	
	
	private DatagramPacket createDatagramPacket(ResponseMessage<?> response) throws IOException {
		byte[] responseByte = Marshaller.marshallResponse(response);
		DatagramPacket packet = new DatagramPacket(responseByte,responseByte.length);
		packet.setAddress(InetAddress.getByName(response.getSender().getIp()));
		packet.setPort(response.getSender().getPort());
		return packet;
	}
	
}
