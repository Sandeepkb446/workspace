package com.exception;

import java.util.concurrent.CompletionException;

public class MinimumBalanceReq  extends CompletionException{

	public MinimumBalanceReq(String   mes) {
		super(mes);
	}

}
