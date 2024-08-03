package org.springframework.test.event;

import java.io.Serializable;

public class MyExtendEvent extends MyEvent implements Serializable {

	private static final long serialVersionUID = 10000000000L;

	private final String extraMessage;

	public MyExtendEvent(Object source, String message, String extraMessage) {
		super(source, message);
		this.extraMessage = extraMessage;
	}

	public MyExtendEvent(Object source, String message) {
		super(source, message);
		this.extraMessage = null;
	}


	public String getExtraMessage() {
		return this.extraMessage;
	}

}
