package org.springframework.test.transaction.annotation;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.test.transaction.annotation.dao.UserDao;
import org.springframework.test.transaction.annotation.entity.UserDO;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserService {
	@Autowired
	private UserDao userDao;


	@Transactional(rollbackFor = Exception.class)
	public boolean updateUserName(Integer id, String name) {
		if (id == null || name == null) {
			return false;
		}
		UserDO userDO = userDao.findById(id);
		if (userDO == null) {
			return false;
		}
		userDO.setName(name);
		int count = userDao.updateUser(userDO);
		return count > 0;
	}

}
