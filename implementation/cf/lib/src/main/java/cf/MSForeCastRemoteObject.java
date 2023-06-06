package cf;

public class MSForeCastRemoteObject implements IProcessRequest<Integer,String,Boolean,String>{
	private int counter = 0;
	private Object lock = new Object();
	
	
	
	@Override
	public String process(ParameterObject<Integer,String,Boolean> params) {
		System.out.println("MSFORECAST OBJECT CALLED! " + params.getParam1());
		synchronized(lock) {
			this.counter++;
			String res = params.getParam2() + ": " + this.counter + "ArrayFromForeCAST";
			System.out.println(res);
			return res;
		}
	}
}
