package org.springframework.test.transaction.annotation.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import org.springframework.test.transaction.annotation.entity.UserDO;

@Repository
public class UserDao {

	@Autowired
	private JdbcTemplate jdbcTemplate;

	public UserDO findById(Integer id) {
		String sql = "SELECT id, name, create_time, update_time FROM user WHERE id = ?";
		return jdbcTemplate.queryForObject(
				sql,
				new BeanPropertyRowMapper<>(UserDO.class),
				id
		);
	}

	public int updateUser(UserDO user) {
		String sql = "update user set name = ?, update_time = ? where id = ?";
		return jdbcTemplate.update(sql, user.getName(), user.getUpdateTime(), user.getId());
	}
}

