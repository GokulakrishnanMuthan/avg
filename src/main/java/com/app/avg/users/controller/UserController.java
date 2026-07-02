package com.app.avg.users.controller;

import java.util.logging.Logger;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.app.avg.users.model.UserVO;
import com.app.avg.users.service.UserService;


@Controller(value="userController")
@RequestMapping(value="/user")

public class UserController {

	@Autowired
	@Qualifier(value = "userService")
	private UserService userService;
	
	private Logger logger = Logger.getLogger(getClass().getName());
	
	/**
	 * @param userId
	 * @param password
	 * @param session
	 * @return
	 * @throws Exception
	 * Mar 25, 2019 11:30:04 AM
	 */
	@RequestMapping(value = "/avgAuthentication", method = RequestMethod.POST)
	public @ResponseBody UserVO avgAuthentication(@RequestParam("userId") String userId,@RequestParam("password") String password,HttpSession session) throws Exception {
		UserVO user= null;
		try{
			user = userService.avgAuthentication(userId,password,session);
		} catch (Exception e){
			logger.info("userController --> avgAuthentication: "+e.getMessage());
		}
		return user;
	}
	
}
