package org.springframework.test.event;

import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;

@Service
public class MyExtendEventListener {

	@EventListener
	public void handleMyEvent(MyExtendEvent event) {
		System.out.println("my extend event listener, Received event: " + event.getMessage()
				+ "extra message " + event.getExtraMessage());
	}
}
