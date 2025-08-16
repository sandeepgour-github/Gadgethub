/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package in.gadgethub1.dao.implement;

import in.gadgethub1.dao.ProductDao;
import in.gadgethub1.pojo.ProductPojo;
import in.gadgethub1.utility.DBUtil;
import in.gadgethub1.utility.IDUtil;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author DELL
 */
public class ProductDaoImpl implements ProductDao {
    @Override
    public String addProduct(ProductPojo product) {

        String status = "Product Registration Failed!";
        if (product.getProId() == null) {
            product.setProId(IDUtil.generateProId());
        }
        Connection conn = DBUtil.provideConnection();
        PreparedStatement ps = null;

        try {
            ps = conn.prepareStatement("insert into products values(?,?,?,?,?,?,?,?)");
            ps.setString(1, product.getProId());
            ps.setString(2, product.getProName());
            ps.setString(3, product.getProType());
            ps.setString(4, product.getProInfo());
            ps.setDouble(5, product.getProPrice());
            ps.setInt(6, product.getProQuantity());
            ps.setBlob(7, product.getProImages());
            ps.setString(8,"Y");
            int count = ps.executeUpdate();
            if (count != 0) {
                status = "product added successfully with id:" + product.getProId();
            }
        } catch (SQLException ex) {
            System.out.println("error in addProduct Method:" + ex.getMessage());
        }
        DBUtil.closeStatement(ps);
        return status;
    }
    @Override
    public String updateProduct(ProductPojo prevProduct, ProductPojo updateProduct) {

        String str = "product is not updated";
        if (prevProduct.getProId().equals(updateProduct.getProId())) {

            Connection conn = DBUtil.provideConnection();
            PreparedStatement ps = null;
            try {
                ps = conn.prepareStatement("update products set pname=?,ptype=?,pinfo=?,pprice=?,pquantity=?,img=? where pid=?");
                ps.setString(1, updateProduct.getProName());
                ps.setString(2, updateProduct.getProInfo());
                ps.setDouble(3, updateProduct.getProPrice());
                ps.setInt(4, updateProduct.getProQuantity());
                ps.setBlob(5, updateProduct.getProImages());
                ps.setString(6, updateProduct.getProId());
                int count = ps.executeUpdate();
                if (count == 1) {
                    str = "Product updated successfully";
                }

            } catch (SQLException ex) {
                System.out.println("error in updateProduct method" + ex.getStackTrace());
            }

        } else {
            str = "Product Id's do not match. Updation falied";
        }
        return str;

    }

    @Override
    public String updateProductPrice(String proId, double updatePrice) {

        String str = "Product price is not updated";
        Connection conn = DBUtil.provideConnection();
        PreparedStatement ps = null;
        try {
            ps = conn.prepareStatement("update products set proPrice=? where proId=?");
            ps.setDouble(1, updatePrice);
            ps.setString(2, proId);

            int count = ps.executeUpdate();
            if (count == 1) {
                str = "Product price updated successfully";
            }

        } catch (SQLException ex) {
            System.out.println("error in updateProductPrice method" + ex.getStackTrace());
        }
        DBUtil.closeStatement(ps);
        return str;
    }

    @Override
    public List<ProductPojo> getAllProducts() {
      
        Connection conn = DBUtil.provideConnection();
        Statement st = null;
        ResultSet rs = null;
        List<ProductPojo> productList = new ArrayList<>();
        try {
            st = conn.createStatement();
            rs=st.executeQuery("select * from products where available='Y'");
            ProductPojo product = null;
            while (rs.next()) {
                product = new ProductPojo();
                product.setProId(rs.getString("pid"));
                product.setProName(rs.getString("pname"));
                product.setProType(rs.getString("ptype"));
                product.setProInfo(rs.getString("pinfo"));
                product.setProPrice(rs.getDouble("pprice"));
                product.setProQuantity(rs.getInt("pquantity"));
                product.setProImages(rs.getAsciiStream("img"));
                productList.add(product);
            }
        } catch (SQLException ex) {
            System.out.println("error in getAllProducts method" + ex.getMessage());
        }
        DBUtil.closeStatement(st);
        DBUtil.closeResultSet(rs);

        return productList;
    }

    @Override
    public List<ProductPojo> getAllproductsByType(String proType) {

        
        List<ProductPojo> proList = new ArrayList<>();
        Connection conn = DBUtil.provideConnection();
        PreparedStatement ps = null;
        ResultSet rs = null;
        proType = proType.toLowerCase();
        try {
            ps = conn.prepareStatement("select * from products where (lower(ptype) like ?) and available='Y'");
            ps.setString(1, "%" + proType + "%");
            rs = ps.executeQuery();
            while (rs.next()) {
                ProductPojo product = new ProductPojo();
                product.setProId(rs.getString("pid"));
                product.setProName(rs.getString("pname"));
                product.setProType(rs.getString("ptype"));
                product.setProInfo(rs.getString("pinfo"));
                product.setProPrice(rs.getDouble("pprice"));
                product.setProQuantity(rs.getInt("pquantity"));
                product.setProImages(rs.getAsciiStream("img"));
                proList.add(product);
            }
        } catch (SQLException ex) {
            System.out.println("error in getAllProductsByType method" + ex.getStackTrace());
        }
        DBUtil.closeStatement(ps);
        DBUtil.closeResultSet(rs);
        return proList;
    }

    @Override
    public List<ProductPojo> searchAllProducts(String search) {

        List<ProductPojo> proList = new ArrayList<>();
        Connection conn = DBUtil.provideConnection();
        PreparedStatement ps = null;
        ResultSet rs = null;
        search = search.toLowerCase();
        try {
            ps = conn.prepareStatement("select * from products where (lower (ptype) like ? or lower(pname) like ? or lower(pinfo) like ?) and available='Y'");
            ps.setString(1, "%" + search + "%");
            ps.setString(2, "%" + search + "%");
            ps.setString(3, "%" + search + "%");
            rs = ps.executeQuery();
            while (rs.next()) {
                ProductPojo product = new ProductPojo();
                product.setProId(rs.getString("pid"));
                product.setProName(rs.getString("pname"));
                product.setProType(rs.getString("ptype"));
                product.setProInfo(rs.getString("pinfo"));
                product.setProPrice(rs.getDouble("pprice"));
                product.setProQuantity(rs.getInt("pquantity"));
                product.setProImages(rs.getAsciiStream("img"));
                proList.add(product);
            }
        } catch (SQLException ex) {
            System.out.println("error in getAllProductsByType method" + ex.getStackTrace());
        }
        DBUtil.closeStatement(ps);
        DBUtil.closeResultSet(rs);
        return proList;
    }

    @Override
    public ProductPojo getProductDetails(String prodId) {

        ProductPojo product = null;
        Connection conn = DBUtil.provideConnection();
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            ps = conn.prepareStatement("select * from products where pid=?");
            ps.setString(1, prodId);
            rs = ps.executeQuery();
            if (rs.next()) {
                product = new ProductPojo();
                product.setProId(rs.getString("pid"));
                product.setProName(rs.getString("pname"));
                product.setProType(rs.getString("ptype"));
                product.setProInfo(rs.getString("pinfo"));
                product.setProPrice(rs.getDouble("pprice"));
                product.setProQuantity(rs.getInt("pquantity"));
                product.setProImages(rs.getAsciiStream("img"));
            }          
        } catch (SQLException ex) {
            System.out.println("error in getProductDetails method" + ex.getMessage());
        }
        DBUtil.closeStatement(ps);
        DBUtil.closeResultSet(rs);
        return product;
    }

    @Override
    public int getProductQuantity(String proId) {
        Connection conn = DBUtil.provideConnection();
        PreparedStatement ps = null;
        ResultSet rs = null;
        int quantity = 0;
        try {
            ps = conn.prepareStatement("select * from products where pid=?");
            ps.setString(1, proId);
            rs = ps.executeQuery();
            if (rs.next()) {
                quantity = rs.getInt("pquantity");
            }

        } catch (SQLException ex) {
            System.out.println("error in getProductQuantity method" + ex.getStackTrace());
        }
        DBUtil.closeStatement(ps);
        DBUtil.closeResultSet(rs);
        return quantity;
    }

    @Override
    public String updateProdcutWithoutimage(String prevProductId, ProductPojo updatedProduct) {
        String str = "product is not updated";
        Connection conn=null;
        PreparedStatement ps=null;
        int prevQuantity = 0;
        if (prevProductId.equals(updatedProduct.getProId())) {

            conn = DBUtil.provideConnection();
            ps = null;
            try {
                prevQuantity = getProductQuantity(prevProductId);
                ps = conn.prepareStatement("update products set pname=?,ptype=?,pinfo=?,pprice=?,pquantity=? where pid=?");
             
                ps.setString(1, updatedProduct.getProName());
                ps.setString(2,updatedProduct.getProType());
                ps.setString(3, updatedProduct.getProInfo());
                ps.setDouble(4, updatedProduct.getProPrice());
                ps.setInt(5, updatedProduct.getProQuantity());
                ps.setString(6,updatedProduct.getProId());
                int count = ps.executeUpdate();
                if (count == 1 && updatedProduct.getProQuantity() > prevQuantity) {
                    str = "Product updated successfully and email sent!";
                    //code for email sending
                   
                } else if (count == 1) {
                    str = "Product updated successfully!";
                
                }
                
            } catch (SQLException ex) {
                System.out.println("error in updateProductWithoutImage method" + ex.getMessage());
            }
        } else {
            str = "Product Id's do not match. Updation failed";
        }
   
        return str;
    }

    @Override
    public double getProductPrice(String proId) {

        Connection conn = DBUtil.provideConnection();
        PreparedStatement ps = null;
        ResultSet rs = null;
        double price = 0.00;
        try {
            ps = conn.prepareStatement("select * from products where pid=?");
            ps.setString(1, proId);
            rs = ps.executeQuery();
            if (rs.next()) {
                price = rs.getDouble("pprice");
            }

        } catch (SQLException ex) {
            System.out.println("error in getProductPrice method" + ex.getStackTrace());
        }
        DBUtil.closeStatement(ps);
        DBUtil.closeResultSet(rs);
        return price;
    }

    @Override
    public Boolean sellNProduct(String proId, int n) {

        Connection conn = DBUtil.provideConnection();
        PreparedStatement ps = null;
        int currQuantity = 0;
        try {

            currQuantity = getProductQuantity(proId);
            int newQuantity = currQuantity - n;
            ps = conn.prepareStatement("update products set pquantity=?  where pid=?");
            ps.setInt(1, newQuantity);
            ps.setString(2, proId);
            int count = ps.executeUpdate();
            if (count == 1) {
                return true;
            }
        } catch (SQLException ex) {
            System.out.println("error in sellNPorduct method" + ex.getStackTrace());
        }
        DBUtil.closeStatement(ps);
        return false;
    }

    @Override
    public List<String> getAllProductsType() {
        List<String> proType = new ArrayList<>();
        Connection conn = DBUtil.provideConnection();
        Statement st = null;
        ResultSet rs = null;
        try {
            st = conn.createStatement();
            rs = st.executeQuery("select distinct ptype from products");
            while (rs.next()) {
                proType.add(rs.getString(1));
            }
        } catch (SQLException ex) {
            System.out.println("error in getAllProductsType method" + ex.getMessage());
        }

        DBUtil.closeStatement(st);
        DBUtil.closeResultSet(rs);
        return proType;
    }

    @Override
    public byte[] getImage(String proId) {

        byte[] arr = null;
        Connection conn = DBUtil.provideConnection();
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            ps = conn.prepareStatement("select img from products where pid=?");
            ps.setString(1, proId);
            rs = ps.executeQuery();
            if (rs.next()) {
                arr = rs.getBytes("img");
            }
        } catch (SQLException ex) {
            System.out.println("error in getImage method" + ex.getMessage());
        }
        DBUtil.closeStatement(ps);
        DBUtil.closeResultSet(rs);
        return arr;
    }

    @Override
    public String removeProduct(String proId) {

        Connection conn = DBUtil.provideConnection();
        PreparedStatement ps1 = null;
        PreparedStatement ps2=null;
        int count = 0;
        String status = "Product Not Found!";
        try {
            ps1 = conn.prepareStatement("update products set available='N' where pid=? and available='Y'");
            ps1.setString(1, proId);
            count = ps1.executeUpdate();
            if (count == 1) {
                status="Product removed successfully!";
                try {
                    ps2 = conn.prepareStatement("delete from usercart where pid=?");
                    ps2.setString(1, proId);
                    count = ps2.executeUpdate();
                    if (count == 1) {
                        status = "Product removed successfully!";
                    }
                } catch (SQLException ex) {
                    System.out.println("error in removeProduct from usercart" + ex.getMessage());
                }
            }
        } catch (SQLException ex) {
            status="Error:"+ex.getMessage();
            System.out.println("error in removeProduct from products" + ex.getMessage());
        }
       
        return status;
    }

}
