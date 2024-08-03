package org.springframework.test.aop.annotation;

import org.springframework.stereotype.Service;

@Service(value = "goodService")
public class GoodServiceImpl implements GoodServiceI {
    @Override
    public String getName(String goodName) {
        System.out.printf("good name is %s", goodName);
		return "x-"+goodName;
    }
}
