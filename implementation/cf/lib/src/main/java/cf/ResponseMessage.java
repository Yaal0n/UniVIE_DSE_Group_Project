package cf;

import java.io.Serializable;

public class ResponseMessage <T> extends Message implements Serializable{
	private T result;
	private ErrorCode errorCode;
	
	public ResponseMessage(InstanceInfo sender, InstanceInfo receiver) {
		super(sender, receiver);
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
}
