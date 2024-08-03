package org.springframework.test.event;

import org.springframework.context.ApplicationEvent;

import java.io.Serializable;

public class MyEvent extends ApplicationEvent implements Serializable {

	private static final long serialVersionUID = 10000000000L;

	private final String message;
	/**
	 * Create a new {@code ApplicationEvent}.
	 *
	 * @param source the object on which the event initially occurred or with
	 *               which the event is associated (never {@code null})
	 */
	public MyEvent(Object source, String message) {
		super(source);
		this.message = message;
	}

	public MyEvent(Object source) {
		super(source);
		this.message = null;
	}

	public String getMessage() {
		return message;
	}
}
