
package in.gadgethub1.dao.implement;
import in.gadgethub1.dao.DemandDao;
import in.gadgethub1.pojo.DemandPojo;
import in.gadgethub1.utility.DBUtil;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author DELL
 */

public class DemandDaoImpl implements DemandDao{
    
    @Override
    public boolean addProduct(DemandPojo demandPojo){

        boolean flag=false;
        Connection conn = DBUtil.provideConnection();
        String updateSql="update userdemand set quantity=quantity+? where useremail=? and pid=?";
        String insertSql="insert into userdemand values(?,?,?)";
        PreparedStatement ps1 = null;
        PreparedStatement ps2=null;
        try {
            ps1 = conn.prepareStatement(updateSql);
            ps1.setInt(1,demandPojo.getQuantity());
            ps1.setString(2,demandPojo.getUserEmail());
            ps1.setString(3,demandPojo.getpId());
            int count = ps1.executeUpdate();
            if (count == 0) {
                ps2=conn.prepareStatement(insertSql);
                ps2.setString(1,demandPojo.getUserEmail());
                ps2.setString(2,demandPojo.getpId());
                ps2.setInt(3, demandPojo.getQuantity());
                ps2.executeUpdate();
            }
            flag=true;

        } catch (SQLException ex) {
            System.out.println("error in addProduct method" + ex.getMessage());
        }
        DBUtil.closeStatement(ps1);
        DBUtil.closeStatement(ps2);
        return flag;
    }
    @Override    
    public boolean removeProduct(String userEmail,String proId){
        
        boolean status=false;
        Connection conn = DBUtil.provideConnection();
        PreparedStatement ps = null;
        int count;
            try {
                    ps = conn.prepareStatement("delete from userdemand where useremail=? and pid=?");
                    ps.setString(1, userEmail);
                    ps.setString(2, proId);
                    count = ps.executeUpdate();
                    if (count == 1) {
                        status = true;
                    }
                } catch (SQLException ex) {
                    System.out.println("error in removeProduct" + ex.getMessage());
            }    
        DBUtil.closeStatement(ps);
        return status;
    }
    
    @Override
    public List<DemandPojo> haveDemanded(String proId){
        
        List<DemandPojo> list=new ArrayList<>();
        Connection conn=DBUtil.provideConnection();
        PreparedStatement ps=null;
        ResultSet rs=null;
  
        try{
            ps=conn.prepareStatement("select * from userDemand where pId=?");
            ps.setString(1, proId);
            rs=ps.executeQuery();
            while(rs.next()){
                DemandPojo user=new DemandPojo();
                user.setUserEmail(rs.getString(1));
                user.setpId(rs.getString(2));
                user.setQuantity(rs.getInt(3));
                list.add(user);
            }
        }catch(SQLException ex){
            System.out.println("error in hasDemanded"+ex.getMessage());
        }finally{
            DBUtil.closeStatement(ps);
            DBUtil.closeResultSet(rs);
            return list;
        }
    }
    
}
