package cf;
import java.io.Serializable;

public class Message implements Serializable {
    private static final long serialVersionUID = 1L;
	private InstanceInfo sender;
    private InstanceInfo receiver;
    private String correlationID;
    private DiscoveryStatus discoveryState = DiscoveryStatus.NOT_DISCOVERY;
    
    public Message(InstanceInfo sender, InstanceInfo receiver) {
        this.sender = sender;
        this.receiver = receiver;
    }

    public InstanceInfo getSender() {
        return sender;
    }

    public InstanceInfo getReceiver() {
        return receiver;
    }
     
    public void setUUID(String id) {
    	this.correlationID = id;
    }
    public String getUUID() {
    	return this.correlationID;
    }
    public void setDiscoveryType(DiscoveryStatus state) {
    	this.discoveryState = state;
    }
    public DiscoveryStatus getDiscoveryType() {
    	return this.discoveryState;
    }
    public void setRecieverInfo(InstanceInfo info) {
    	this.receiver = info;
    }
}
