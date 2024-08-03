package org.springframework.test.event;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

@Service
public class MyEventPublisher {

	@Autowired
	private ApplicationEventPublisher publisher;

	public void publishEvent(String message) {
		//publisher.publishEvent(new MyEvent(this, message));
		publisher.publishEvent(new MyExtendEvent(this, message, "extra message " + message));
	}
}
