package com.cg;

public interface UserService {
	
	public User login(String userId,String pin) throws InvalidPinException;

}
