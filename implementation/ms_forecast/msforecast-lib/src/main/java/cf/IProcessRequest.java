package cf;

public interface IProcessRequest <T1,T2,T3,R> {
	public R process(RequestMessage request);
}
