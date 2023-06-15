package cf;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class NetworkScanner implements Runnable{
	
	private HashMap<InstanceType,String> staticIPs= new HashMap<>();
	private DatagramSocket socket;
	private Map<String,InstanceInfo> register;
	private UUIDGenerator generator = new UUIDGenerator();
	private InstanceInfo senderInfo;
	
	private ExecutorService executor = Executors.newFixedThreadPool(4); 

//	private final String IPADRESSMSEXCHANGE = "10.101.101.17";
//	private final String IPADRESSMSFORECAST = "10.101.101.5";
//	private final String IPADRESSMSPROSUMER = "10.101.101.13";
//	private final String IPADDRESSMSSTORAGE = "10.101.101.13";
	
	private final String IPADRESSMSEXCHANGE = "localhost";
	private final String IPADRESSMSFORECAST = "localhost";
	private final String IPADRESSMSPROSUMER = "localhost";
	private final String IPADDRESSMSSTORAGE = "localhost";
	
	
	private final int MSExchangeStartRange = 5000;
	private final int MSExchangeEndRange = 5020;
	
	private final int MSForecastStartRange = 4000;
	private final int MSForecastEndRange = 4005;

	private final int MSProsumerStartRange = 6000;
	private final int MSProsumerEndRange = 6025;
	
	private final int MSStorageStartRange = 7000;
	private final int MSStorageEndRange = 7020;

	private boolean isClosed = false;

	
	private ArrayList<InstanceType> types = new ArrayList<>(Arrays.asList(InstanceType.MSExchange, InstanceType.MSForecast,InstanceType.MSProsumer,InstanceType.MSExchange));

	private HashMap<InstanceType,Runnable> scanners = new HashMap<>();
	
	
	public NetworkScanner(DatagramSocket socket, Map<String, InstanceInfo> register,InstanceInfo senderInfo) {
		this.socket = socket;
		this.register = register;
		this.senderInfo = senderInfo;
		this.scanners.put(InstanceType.MSExchange,(this.createScannerRunnable(IPADRESSMSEXCHANGE, MSExchangeStartRange, MSExchangeEndRange, senderInfo)));
		this.scanners.put(InstanceType.MSForecast,(this.createScannerRunnable(IPADRESSMSFORECAST, MSForecastStartRange, MSForecastEndRange, senderInfo)));
		this.scanners.put(InstanceType.MSProsumer, (this.createScannerRunnable(IPADRESSMSPROSUMER, MSProsumerStartRange, MSProsumerEndRange, senderInfo)));
		this.scanners.put(InstanceType.MSStorage, (this.createScannerRunnable(IPADDRESSMSSTORAGE, MSStorageStartRange, MSStorageEndRange, senderInfo)));

	}
	
	
	private void scanNetwork() throws IOException {
		while(!this.isClosed()) {
			for(InstanceType type : this.types) {
				executor.execute(scanners.get(type));
			}	
			try {
				Thread.sleep(3000);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
		executor.shutdown();
	}
	
	private Runnable createScannerRunnable(String ip,int begin, int end,InstanceInfo senderInfo) {
		DatagramSocket socket = this.socket;
		Runnable task = new Runnable() {
			@Override
			public void run() {
				int currentPort = begin;
				while(currentPort < end) {
					RequestMessage discoveryRequest = NetworkScanner.createDiscoveryReqeust(senderInfo);
					byte[] data = null;
					DatagramPacket packet = null;
					try {
						data = Marshaller.marshallRequest(discoveryRequest);
						packet = new DatagramPacket(data,data.length,InetAddress.getByName(ip),currentPort);
						if(!socket.isClosed()) {
//							System.out.println(packet.getPort());
                            socket.send(packet);
                            //System.out.println("Sending packet to IP: " + ip + ", Port: " + currentPort);
                            //System.out.println("Packet sent successfully!");
						} 
//						else {
//                            System.out.println("Socket is closed! Can't send packet to IP: " + ip + ", Port: " + currentPort);
//                        }
						
					} catch (IOException e) {
//						System.out.println("Exception caught when trying to send packet to IP: " + ip + ", Port: " + currentPort);
						e.printStackTrace();
					}
					++currentPort;
				}
				try {
					Thread.sleep(1000);
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
			}
		};
		return task; 
	}
	
	@Override
	public void run() {
		try {
			this.scanNetwork();
		} catch (IOException e) {
			e.printStackTrace();
		}
		System.out.println("NetworkScanner is finished!");
	}
	
	private static RequestMessage createDiscoveryReqeust(InstanceInfo senderInfo) {
		String uuid = UUIDGenerator.generateUUID();
		
		RequestMessage discoveryRequest = new RequestMessage(senderInfo,null,null);
		discoveryRequest.setDiscoveryStatus(DiscoveryStatus.DISCOVERY);
		return discoveryRequest;
	}
	
	public synchronized void close() {
		System.out.println("Closing the socket...");
        this.isClosed = true;
        if (socket != null) {
            socket.close();
        }
        System.out.println("Socket is closed!");
	}
	
	private synchronized boolean isClosed() {
		return this.isClosed;
	}
}
