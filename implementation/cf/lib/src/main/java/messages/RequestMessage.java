package messages;

import java.io.Serializable;
import java.util.Objects;

import messageEnums.DiscoveryStatus;
import methodTypes.MSExchangeMethods;
import methodTypes.MSForecastMethods;
import methodTypes.MSProsumerMethods;
import models.InstanceInfo;
import models.InstanceType;
import models.ParameterObject;

public class RequestMessage implements Serializable{
	private static final long serialVersionUID = 1L;
	private ParameterObject<?, ?, ?> params;
	private String correlationID;
	private InstanceInfo senderInfo;
	private InstanceInfo recieverInfo;
	
	
	private InstanceType targetInstanceType;

	private MSExchangeMethods exchangeMethodname;
	private MSProsumerMethods prosumerMethodname;
	private MSForecastMethods forecastMethodname;
	
	
	private DiscoveryStatus discoveryStatus = DiscoveryStatus.NOT_DISCOVERY;
	
	public RequestMessage(ParameterObject<?, ?, ?> params, InstanceType msType) {
		this.targetInstanceType = msType;
		this.params = params;
	}

	public RequestMessage(InstanceInfo sender,InstanceInfo reciever,ParameterObject<?, ?, ?> params) {
		this.senderInfo = sender;
		this.recieverInfo = reciever;
		this.params = params;
	}

	
	public void setCorrelationID(String id) {
		this.correlationID = id;
	}
	
	public String getCorrelationID() {
		return this.correlationID;
	}

	public ParameterObject<?, ?, ?> getParameterObject() {
		return this.params;
	}
	public InstanceInfo getSenderInfo() {
		return this.senderInfo;
	}
	public InstanceInfo getRecieverInfo() {
		return this.recieverInfo;
	}
	
	public void setRecieverInfo(InstanceInfo recieverInfo) {
		this.recieverInfo = recieverInfo;
	}
	
	public void setSenderInfo(InstanceInfo sender) {
		this.senderInfo = sender;
	}
	
	public InstanceType getTargetInstanceType() {
		return this.targetInstanceType;
	}
	
	public void setMethodName(MSExchangeMethods methodname) {
		this.exchangeMethodname = methodname;
	}
	
	public void setMethodName(MSProsumerMethods methodname) {
		this.prosumerMethodname = methodname;
	}
	
	public void setMethodName(MSForecastMethods methodname) {
		this.forecastMethodname = methodname;
	}

	public MSExchangeMethods getMethodNameExchanged() {
		return this.exchangeMethodname;
	}
	
	public MSProsumerMethods getMethodNameProsumer() {
		return this.prosumerMethodname;
	}
	
	public MSForecastMethods getMethodNameForecast() {
		return this.forecastMethodname;
	}

	public DiscoveryStatus getDiscoveryStatus() {
		return discoveryStatus;
	}

	public void setDiscoveryStatus(DiscoveryStatus discoveryStatus) {
		this.discoveryStatus = discoveryStatus;
	}

	@Override
	public String toString() {
		return "RequestMessage [params=" + params + ", correlationID=" + correlationID + ", senderInfo=" + senderInfo
				+ ", recieverInfo=" + recieverInfo + ", targetInstanceType=" + targetInstanceType
				+ ", exchangeMethodname=" + exchangeMethodname + ", prosumerMethodname=" + prosumerMethodname
				+ ", forecastMethodname=" + forecastMethodname + ", discoveryStatus=" + discoveryStatus + "]";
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
		RequestMessage other = (RequestMessage) obj;
		return Objects.equals(correlationID, other.correlationID);
	}
	
}
