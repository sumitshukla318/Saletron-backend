package com.saletron.app.adminservices;

import com.saletron.app.entities.User;

public interface AdminUserServiceContract {

	public User modifyUser(Integer userId, String username, String email, String role);
	
    public User getUserById(Integer userId);
}
