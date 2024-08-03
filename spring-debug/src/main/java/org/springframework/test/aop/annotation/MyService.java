package org.springframework.test.aop.annotation;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
public class MyService {

	@Qualifier("goodService")
	@Autowired
	private GoodServiceI goodService;

	public void getGoodName(String name) {
		goodService.getName(name);
	}

}

