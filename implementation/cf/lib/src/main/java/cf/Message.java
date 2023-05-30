package cf;
import java.io.Serializable;

public class Message implements Serializable {
    private static final long serialVersionUID = 1L;
	private InstanceInfo sender;
    private InstanceInfo receiver;
    private String correlationID;
    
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
    
    public void setCorrelationID(String id) {
    	this.correlationID = id;
    }
    
    public String getCorrelationID() {
    	return this.correlationID;
    }
}
