/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package in.gadgethub1.dao.implement;

import in.gadgethub1.dao.UserDao;
import in.gadgethub1.pojo.UserPojo;
import in.gadgethub1.utility.DBUtil;
import in.gadgethub1.utility.MailMessage;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import javax.mail.MessagingException;

public class UserDaoImpl implements UserDao {

    @Override
    public boolean isRegister(String emailId) {
        Connection conn = DBUtil.provideConnection();
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            ps = conn.prepareStatement("select * from users where useremail=?");
            ps.setString(1, emailId);
            rs = ps.executeQuery();
            if (rs.next()) {
                System.out.println("me chala");
                return true;
            }
        } catch (SQLException ex) {
            System.out.println("error in DaoIsRegisgter method" + ex.getMessage());
        }
        DBUtil.closeStatement(ps);
        DBUtil.closeResultSet(rs);
        return false;
    }

    @Override
    public String register(UserPojo user) {
        String str = "Registeration falied";
        boolean flag = isRegister(user.getUseremail());
        System.out.println(flag);
        if (flag) {
            str = "User is already registered";
        } else {
            Connection conn = DBUtil.provideConnection();
            PreparedStatement ps;
            try {
                ps = conn.prepareStatement("insert into users values(?,?,?,?,?,?)");
                ps.setString(1, user.getUseremail());
                ps.setString(2, user.getUsername());
                ps.setString(3, user.getMobile());
                ps.setString(4, user.getAddress());
                ps.setInt(5, user.getPincode());
                ps.setString(6, user.getPassword());
                int count = ps.executeUpdate();
                if (count == 1) {
                    str = "Registration Successfull";
                    ExecutorService executor = Executors.newSingleThreadExecutor();
                    executor.submit(() -> {
                        try {
                            MailMessage.registrationSuccess(user.getUseremail(), user.getUsername());
                        } catch (MessagingException ex) {
                            System.out.println("Error while sending email:" + ex);
                        }
                    });
                    executor.shutdown();
                }
            } catch (Exception ex) {
                System.out.println("Error in DaoRegister method" + ex.getMessage());
            }
        }

        System.out.println(str);
        return str;
    }

    @Override
    public String isValidCredentials(String emailId, String password) {

        String str = "Login denyed ! Invalid username or password";
        Connection conn = DBUtil.provideConnection();
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            ps = conn.prepareStatement("select * from users where useremail=? and password=?");
            ps.setString(1, emailId);
            ps.setString(2, password);
            rs = ps.executeQuery();
            
            if (rs.next()) {
                str = "Login successful";
            }
        } catch (SQLException ex) {
            System.out.println("error in DaoIsValidCredentails method" + ex.getMessage());
        }
        DBUtil.closeStatement(ps);
        DBUtil.closeResultSet(rs);
        return str;
    }

    @Override
    public UserPojo getUserDetails(String emailId) {
        Connection conn = DBUtil.provideConnection();
        PreparedStatement ps = null;
        ResultSet rs = null;
        UserPojo user1 = null;
        try {
            ps = conn.prepareStatement("select * from users where useremail=?");
            ps.setString(1, emailId);
            rs = ps.executeQuery();
            if (rs.next()) {
                user1 = new UserPojo();
                user1.setUseremail(rs.getString("useremail"));
                user1.setUsername(rs.getString("username"));
                user1.setPassword(rs.getString("password"));
                user1.setMobile(rs.getString("mobile"));
                user1.setAddress(rs.getString("address"));
                user1.setPincode(rs.getInt("pincode"));
            }
            System.out.println(user1);
        } catch (SQLException ex) {
            System.out.println("Error in DaoIsRegisgter method" + ex.getStackTrace());
        }
        DBUtil.closeStatement(ps);
        DBUtil.closeResultSet(rs);
        return user1;
    }

    @Override
    public String getFirstName(String emailid) {
        Connection conn = DBUtil.provideConnection();
        PreparedStatement ps = null;
        ResultSet rs = null;
        String firstName = "Invalid user";
        try {
            ps = conn.prepareStatement("select * from users where useremail=?");
            ps.setString(1, emailid);
            rs = ps.executeQuery();
            if (rs.next()) {
                firstName = rs.getString("username");
                String nameArr[] = firstName.split(" ");
                return nameArr[0];
            }
        } catch (SQLException ex) {
            System.out.println("error in DaoGetFirstName method" + ex.getMessage());
        }
        DBUtil.closeStatement(ps);
        DBUtil.closeResultSet(rs);
        return firstName;

    }

    @Override
    public String getAddress(String emailid) {

        Connection conn = DBUtil.provideConnection();
        PreparedStatement ps = null;
        ResultSet rs = null;
        String address = null;
        try {
            ps = conn.prepareStatement("select 1 from users where useremail=?");
            ps.setString(1, emailid);
            rs = ps.executeQuery();
            if (rs.next()) {
                address = rs.getString("address");
            }
        } catch (SQLException ex) {
            System.out.println("error in DaoGetAddres method" + ex.getStackTrace());
        }
        DBUtil.closeStatement(ps);
        DBUtil.closeResultSet(rs);
        return address;
    }

}
