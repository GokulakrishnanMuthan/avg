package com.app.avg.users.dao.impl;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;

import jakarta.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.SharedSessionContract;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.app.avg.entity.CompanyDetails;
import com.app.avg.entity.Users;
import com.app.avg.salestransaction.dao.constant.SalesTransactionConstant;
import com.app.avg.salestransaction.model.SalesTransactionVO;
import com.app.avg.users.dao.UserDao;
import com.app.avg.users.model.UserVO;

@Repository("userDao")
@Transactional
public class UserDaoImpl implements UserDao {

	private Logger logger = Logger.getLogger(UserDaoImpl.class);
	
	@Autowired
	private SessionFactory sessionFactory;
	
	/**
	 * Get Hibernate Session Factory
	 * 
	 * @return SessionFactory - Hibernate Session Factory
	 */
	public SessionFactory getSessionFactory() {
		return sessionFactory;
	}

	@SuppressWarnings("unchecked")
	public UserVO avgAuthentication(String userId,String password,HttpSession session) throws Exception {
		UserVO auth = new UserVO();
		Session session1 = sessionFactory.openSession();
		List<Users> userDetailsList = null;
		List<SalesTransactionVO> storeCompanyDetails = new ArrayList<SalesTransactionVO>();
		try {
			
			userDetailsList = (session1).createNativeQuery("select us.User_ID as userId,us.User_Name as userName,us.User_Login_ID as userLoginID,us.UserEmail as userEmail from users as us where us.User_Login_ID=:username and us.User_Password=AES_ENCRYPT(:password,'avgbookstore')")
					 .setParameter("username", userId).setParameter("password", password.trim())
					 .setTupleTransformer(new com.app.avg.utility.AliasToBeanTransformer<>(Users.class)).list();
			
			/*company Details - For Header details*/
			storeCompanyDetails = session1.createNativeQuery(SalesTransactionConstant.GET_COMPANY_DETAILS)
					.setTupleTransformer(new com.app.avg.utility.AliasToBeanTransformer<>(CompanyDetails.class)).list();
			auth.setStoreCompanyDetails(storeCompanyDetails);
			storeCompanyDetails = null;
			BigInteger authCount = com.app.avg.utility.SystemUtils.bigInt(sessionFactory.getCurrentSession().createNativeQuery("select count(*) from  Users u where u.Is_Deleted<>'Y' and u.User_Login_ID='"+userId+"' and u.User_Password=aes_encrypt('"+password+"','avgbookstore') limit 1 ")
					.uniqueResult()); 
			if(authCount.intValue() > 0){
				auth.setErrorMsg("match");
				session.setAttribute("userName", userDetailsList.get(0).getUserName());
				session.setAttribute("loginUserId", userDetailsList.get(0).getUserLoginID());
				session.setAttribute("loginUserEmail", userDetailsList.get(0).getUserEmail());
				
			} else {
				auth.setErrorMsg("Login ID and Password Mismatch.");
			}
			auth.setValid(true);
		} catch (Exception e){
			auth.setValid(false);
			auth.setErrorMsg(e.getMessage());
			logger.info("UserServiceImpl --> avgAuthentication: "+e.getMessage());
		}
		return auth;
	}
	
}
