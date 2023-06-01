package cf;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class NetworkScanner implements Runnable{
	
	private HashMap<InstanceType,String> staticIPs= new HashMap<>();
	private DatagramSocket socket;
	private Map<InstanceType,InstanceInfo> register;
	private UUIDGenerator generator = new UUIDGenerator();
	private InstanceInfo senderInfo;
	
	
	public NetworkScanner(DatagramSocket socket, Map<InstanceType, InstanceInfo> register,InstanceInfo senderInfo) {
		this.socket = socket;
		this.register = register;
		this.staticIPs.put(InstanceType.MSForecast, "localhost");
		this.senderInfo = senderInfo;
	}
	
	
	private void scanNetwork() throws IOException {
		int rangeBegin = 4000;
		int rangeEnd = 4100;
		while(rangeBegin != rangeEnd){
			RequestMessage discoveryRequest = this.createDiscoveryReqeust();
			byte[] data = Marshaller.marshall(discoveryRequest);
			DatagramPacket packet = new DatagramPacket(data,data.length,InetAddress.getByName("localhost"),rangeBegin);
			socket.send(packet);
			
			++rangeBegin;
		}
	}
	
	private RequestMessage createDiscoveryReqeust() {
		String uuid = generator.generateUUID();
		RequestMessage discoveryRequest = new RequestMessage(this.senderInfo,null,null);
		discoveryRequest.setDiscoveryType(DiscoveryStatus.DISCOVERY);
		return discoveryRequest;
	}
	
	
	@Override
	public void run() {
		try {
			this.scanNetwork();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
}
