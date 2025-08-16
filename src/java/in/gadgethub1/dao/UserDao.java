/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package in.gadgethub1.dao;

import in.gadgethub1.pojo.UserPojo;

/**
 *
 * @author DELL
 */
public interface UserDao {
    
    String register(UserPojo user);
    boolean isRegister(String emailId);
    String isValidCredentials(String emailId,String password);
    UserPojo getUserDetails(String emailId);
    String getFirstName(String emailId);
    String getAddress(String emailId);
}
