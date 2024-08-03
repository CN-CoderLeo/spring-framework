package org.springframework.test.context.valueAnno;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ServiceBean {

	@Autowired
	private AppConfig appConfig;

	public void getConfig(){
		System.out.println("appConfig.name=" + appConfig.getName());
	}

}
