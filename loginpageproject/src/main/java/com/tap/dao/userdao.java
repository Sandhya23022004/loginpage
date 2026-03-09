package com.tap.dao;

import com.tap.model.user;

public interface userdao {
	int  insert(user user);

	String getUser(String email);
	

}
