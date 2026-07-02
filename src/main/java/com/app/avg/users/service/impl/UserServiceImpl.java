package com.app.avg.users.service.impl;
import org.springframework.stereotype.Service;

import java.util.logging.Logger;

import jakarta.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;

import com.app.avg.users.dao.UserDao;
import com.app.avg.users.model.UserVO;
import com.app.avg.users.service.UserService;

@Service("userService")
public class UserServiceImpl implements UserService {

	@Autowired
	@Qualifier(value = "userDao")
	private UserDao userDao;
	
	private Logger logger = Logger.getLogger(getClass().getName());

	public UserVO avgAuthentication(String userId,String password,HttpSession session) throws Exception {
		UserVO auth = new UserVO();
		try {
			auth = userDao.avgAuthentication(userId,password,session) ;
		} catch (Exception e){
			logger.info("UserServiceImpl --> avgAuthentication: "+e.getMessage());
		}
		return auth;
	}
	
}
