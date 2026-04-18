package com.cg;

import java.util.HashMap;

public class UserServiceImp  implements UserService {
	HashMap<String, User>map=new HashMap<String,User>();
	
	public UserServiceImp() {
		map.put("Vinod",new User("Vinod","9876",80000));
		map.put("raju",new User("raju","1234",70000));
	}

	@Override
	public User login(String userId, String pin) throws InvalidPinException {
		// TODO Auto-generated method stub
		User user=map.get(userId);
		if(user==null||!user.getPin().equals(pin))
		{
			throw new InvalidPinException("Invalid UserId or Pin");
			
		}
		
		return user; 
	} 

}
