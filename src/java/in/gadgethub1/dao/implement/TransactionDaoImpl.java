/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package in.gadgethub1.dao.implement;

import in.gadgethub1.dao.TransactionDao;
import in.gadgethub1.utility.DBUtil;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class TransactionDaoImpl implements TransactionDao{
    
    @Override
    public String getUserId(String transId){
        String userId=" ";
        Connection conn=DBUtil.provideConnection();
        PreparedStatement ps=null;
        ResultSet rs=null;
        try{
            ps=conn.prepareStatement("select useremail from transactions where transid=?");
            ps.setString(1,transId);
            rs=ps.executeQuery();
            if(rs.next()){
                userId=rs.getString("useremail");
            }
        }catch(SQLException ex){
            System.out.println("error in getUserId"+ex.getMessage());
        }
        return userId;
    }
}
