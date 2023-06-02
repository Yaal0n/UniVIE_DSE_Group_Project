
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
			RequestMessage request = (RequestMessage) Marshaller.unmarshall(data);	
			response.setUUID(request.getUUID());
			ParameterObject params = request.getParameterObject();
			
			if(request.getDiscoveryType() == DiscoveryStatus.DISCOVERY) {
				response.setDiscoveryType(DiscoveryStatus.DISCOVERY);
				response.setRecieverInfo(this.myHostInfos);
				packet = this.createDatagramPacket(response, request);
				System.out.println("Invoker hat das Discovery Packet bearbeitete!");
				return packet;
			}
			
			
			T result = (T) remoteObject.process(params);
			
			
			response.setResult(result);
			
			response.setErrorCode(ErrorCode.OK);
			
			packet = this.createDatagramPacket(response, request);
			return packet;
			
		} catch (ClassNotFoundException | IOException e) {
			response.setErrorCode(ErrorCode.ERROR);
			e.printStackTrace();
		}
		return packet;
	}	
	
	private DatagramPacket createDatagramPacket(ResponseMessage response,RequestMessage request) throws IOException {
		byte[] responseByte = Marshaller.marshall(response);
		DatagramPacket packet = new DatagramPacket(responseByte,responseByte.length);
		packet.setAddress(InetAddress.getByName(request.getSenderInfo().getIp()));
		packet.setPort(request.getSenderInfo().getPort());
		return packet;
	}
}
