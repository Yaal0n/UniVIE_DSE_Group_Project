package cf;

public interface Callback <T>{
	public void setResult(T result);
	public void processResult();
	public String getTargetInstanceID();
}
