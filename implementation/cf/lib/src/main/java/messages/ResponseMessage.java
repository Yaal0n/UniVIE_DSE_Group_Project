package messages;

import java.io.Serializable;
import java.util.Objects;

import messageEnums.DiscoveryStatus;
import messageEnums.ErrorCode;
import models.InstanceInfo;

public class ResponseMessage <T> implements Serializable{
	private static final long serialVersionUID = 1L;
	private T result;
	private ErrorCode errorCode;
	
	private InstanceInfo sender;
	private InstanceInfo reciever;
	private String correlationID;
	
	private DiscoveryStatus discoveryStatus = DiscoveryStatus.NOT_DISCOVERY;
	
	
	public ResponseMessage(InstanceInfo sender, InstanceInfo reciever) {
		this.sender = sender;
		this.reciever = reciever;
	}
	
	public T getResult() {
		return this.result;
	}
	
	public ErrorCode getErrorCode() {
		return this.errorCode;
	}
	
	public void setResult(T result) {
		this.result = result;
	}
	
	public void setErrorCode(ErrorCode code) {
		this.errorCode = code;
	}
	
	public void setCorrelationID(String correlationID) {
		this.correlationID = correlationID;
	}
	
	public String getCorrelationID() {
		return this.correlationID;
	}
	

	public InstanceInfo getSender() {
		return sender;
	}

	public void setSender(InstanceInfo sender) {
		this.sender = sender;
	}

	public InstanceInfo getReciever() {
		return reciever;
	}

	public void setReciever(InstanceInfo reciever) {
		this.reciever = reciever;
	}
	
	public DiscoveryStatus getDiscoveryStatus() {
		return discoveryStatus;
	}

	public void setDiscoveryStatus(DiscoveryStatus discoveryStatus) {
		this.discoveryStatus = discoveryStatus;
	}

	@Override
	public String toString() {
		return "ResponseMessage [result=" + result + ", errorCode=" + errorCode + ", sender=" + sender + ", reciever="
				+ reciever + ", correlationID=" + correlationID + ", discoveryStatus=" + discoveryStatus + "]";
	}

	@Override
	public int hashCode() {
		return Objects.hash(correlationID);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		ResponseMessage<?> other = (ResponseMessage<?>) obj;
		return Objects.equals(correlationID, other.correlationID);
	}
	
	
	
}
