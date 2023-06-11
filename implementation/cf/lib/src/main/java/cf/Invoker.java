
package cf;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.InetAddress;


public class Invoker <T>{
	private IProcessRequest<?, ?, ?, ?> remoteObject;
	private InstanceInfo myHostInfos;

	public Invoker(IProcessRequest<?, ?, ?, ?> remoteObject,InstanceInfo myHostInfos) {
		this.remoteObject = remoteObject;
		this.myHostInfos = myHostInfos;
	}
	
	
	public DatagramPacket invoke(byte[] data) {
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
			
			T result = (T) remoteObject.process(request);
			response.setResult(result);
			response.setErrorCode(ErrorCode.OK);
			packet = this.createDatagramPacket(response);
			return packet;
			
		} catch (ClassNotFoundException | IOException e) {
			response.setErrorCode(ErrorCode.ERROR);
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
