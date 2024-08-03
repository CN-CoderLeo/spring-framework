package org.springframework.test.event;

import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;

@Service
public class MyEventListener {

	@EventListener
	public void handleMyEvent(MyEvent event) {
		System.out.println("my event listener, Received event: " + event.getMessage());
	}



}
