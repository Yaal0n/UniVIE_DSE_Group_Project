package cf;

public class RemoteObject implements IProcessRequest<Integer,String,Boolean,String>{

	public static void main(String[] args) {
		IProcessRequest<Integer, String, Boolean, String> object = new RemoteObject();
		
		ParameterObject params = new ParameterObject<>(1, "Hello", true);
		
		String i = object.process(params);
		System.out.println(i);
		
	}

	
	
	@Override
	public String process(ParameterObject<Integer,String,Boolean> params) {
		return params.getParam2();
	}
}
