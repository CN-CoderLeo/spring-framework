package org.springframework.test.aop2cycle;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BizBService {

	@Autowired
	private BizAService bizAService;


}
