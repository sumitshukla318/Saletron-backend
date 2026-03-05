package com.saletron.app.userservices;

import java.util.Map;

import com.saletron.app.entities.User;

public interface OrderServiceContract {

	public Map<String, Object> getOrdersForUser(User user);
}
