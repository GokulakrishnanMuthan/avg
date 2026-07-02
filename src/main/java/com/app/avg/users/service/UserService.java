package com.app.avg.users.service;

import jakarta.servlet.http.HttpSession;

import com.app.avg.users.model.UserVO;

public interface UserService {

	public UserVO avgAuthentication(String userId, String password, HttpSession session) throws Exception;

}
