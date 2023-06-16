package cf;

public interface IProcessRequest <R> {
	public R process(RequestMessage request);
}
