package cf;

import java.io.Serializable;

public class ParameterObject <T1,T2,T3> implements Serializable{
	private static final long serialVersionUID = 1L;
	private T1 param1;
	private T2 param2;
	private T3 param3;
	
	public ParameterObject(T1 param1,T2 param2,T3 param3) {
		this.param1 = param1;
		this.param2 = param2;
		this.param3 = param3;
	}
	
	public T1 getParam1() {
		return this.param1;
	}
	public T2 getParam2() {
		return this.param2;
	}
	public T3 getParam3() {
		return this.param3;
	}
	
}
