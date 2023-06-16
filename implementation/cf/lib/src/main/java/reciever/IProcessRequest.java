package reciever;

import messages.RequestMessage;

public interface IProcessRequest <R> {
	public R process(RequestMessage request);
}
