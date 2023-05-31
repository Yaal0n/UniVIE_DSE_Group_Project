
package cf;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.InetAddress;


public class Invoker <T>{
	private IProcessRequest<?, ?, ?, ?> remoteObject;
	

	public Invoker(IProcessRequest<?, ?, ?, ?> remoteObject) {
		this.remoteObject = remoteObject;
	}
	
	
	public DatagramPacket invoke(byte[] data) {
		ResponseMessage<T> response = new ResponseMessage<T>(null,null);
		
		try {
			RequestMessage request = (RequestMessage) Marshaller.unmarshall(data);			
			response.setUUID(request.getUUID());
			ParameterObject params = request.getParameterObject();
			
			T result = (T) remoteObject.process(params);
			
			response.setResult(result);
			
			response.setErrorCode(ErrorCode.OK);
			
			DatagramPacket packet = this.createDatagramPacket(response, request);
			return packet;
			
		} catch (ClassNotFoundException | IOException e) {
			response.setErrorCode(ErrorCode.ERROR);
			e.printStackTrace();
		}
		return null;
	}	
	
	private DatagramPacket createDatagramPacket(ResponseMessage response,RequestMessage request) throws IOException {
		
		byte[] responseByte = Marshaller.marshall(response);
		DatagramPacket packet = new DatagramPacket(responseByte,responseByte.length);
		packet.setAddress(InetAddress.getByName(request.getSenderInfo().getIp()));
		packet.setPort(request.getSenderInfo().getPort());
		return packet;
	}
}
