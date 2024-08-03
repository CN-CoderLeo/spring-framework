package org.springframework.test.aop2cycle;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BizAService {

	@Autowired
	private BizBService bizBService;

	public void doSomething() {
		System.out.println("AService doSomething");
	}

}
