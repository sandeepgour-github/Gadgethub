/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package in.gadgethub1.dao.implement;

import in.gadgethub1.dao.OrderDao;
import in.gadgethub1.pojo.CartPojo;
import in.gadgethub1.pojo.OrderDetailsPojo;
import in.gadgethub1.pojo.OrderPojo;
import in.gadgethub1.pojo.TransactionPojo;
import in.gadgethub1.pojo.UserPojo;
import in.gadgethub1.utility.DBUtil;
import in.gadgethub1.utility.IDUtil;
import in.gadgethub1.utility.MailMessage;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 *
 * @author DELL
 */
public class OrderDaoImpl implements OrderDao {

    @Override
    public boolean addOrder(OrderPojo order) {

        boolean status = false;
        Connection conn = DBUtil.provideConnection();
        PreparedStatement ps = null;
        try {
            ps = conn.prepareStatement("insert into orders values(?,?,?,?,?)");
            ps.setString(1, order.getOrderid());
            ps.setString(2, order.getProid());
            ps.setInt(3, order.getQuantity());
            ps.setDouble(4, order.getAmount());
            ps.setInt(5, 0);
            int count = ps.executeUpdate();
            if (count > 0) {
                status = true;
            }
        } catch (SQLException ex) {
            System.out.println("errror in addOrder:" + ex);
        }
        DBUtil.closeStatement(ps);
        return status;
    }

    @Override
    public boolean addTransaction(TransactionPojo trans) {
        boolean status = false;
        Connection conn = DBUtil.provideConnection();
        PreparedStatement ps = null;
        try {
            ps = conn.prepareStatement("insert into transactions values(?,?,?,?)");
            ps.setString(1, trans.getTransId());
            ps.setString(2, trans.getUseremail());
            java.util.Date d1 = trans.getDate();
            java.sql.Date d2 = new java.sql.Date(d1.getTime());
            ps.setDate(3, d2);
            ps.setDouble(4, trans.getAmount());
            int count = ps.executeUpdate();
            if (count > 0) {
                status = true;
            }
        } catch (SQLException ex) {
            System.out.println("errror in addTransaction:" + ex.getMessage());
        }
        DBUtil.closeStatement(ps);
        return status;
    }

    @Override
    public List<OrderPojo> getAllOrders() {

        Connection conn = DBUtil.provideConnection();
        Statement st = null;
        ResultSet rs = null;
        List<OrderPojo> orders = new ArrayList<>();
        try {
            st = conn.createStatement();
            rs = st.executeQuery("select * from orders");
            while (rs.next()) {
                OrderPojo order = new OrderPojo();
                order.setOrderid(rs.getString(1));
                order.setProid(rs.getString(2));
                order.setQuantity(rs.getInt(3));
                order.setAmount(rs.getDouble(4));
                order.setShipped(rs.getInt(5));
                orders.add(order);
            }
        } catch (SQLException ex) {
            System.out.println("errror in getAllOrders:" + ex.getMessage());
        }
        DBUtil.closeStatement(st);
        DBUtil.closeResultSet(rs);
        return orders;
    }

    @Override
    public List<OrderDetailsPojo> getAllOrderDetails(String userEmail) {
        List<OrderDetailsPojo> orderList = new ArrayList<>();
        Connection conn = DBUtil.provideConnection();
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            ps = conn.prepareStatement("select p.pid as prodid,o.orderid as orderid,o.shipped as shipped,p.img as image,p.pname as pname,o.quantity as qty,o.amount as amount,t.transtime as time from orders o,products p,transactions t where o.orderid=t.transid and o.prodid=p.pid and t.useremail=?");
            ps.setString(1, userEmail);
            rs = ps.executeQuery();
            while (rs.next()) {
                OrderDetailsPojo orderDetails = new OrderDetailsPojo();
                orderDetails.setOrderId(rs.getString("orderid"));
//                orderDetails.setProImage(rs.getAsciiStream("image"));
                orderDetails.setProId(rs.getString("prodid"));
                orderDetails.setProName(rs.getString("pname"));
                orderDetails.setQuantity(rs.getInt("qty"));
                orderDetails.setAmount(rs.getDouble("amount"));
                orderDetails.setDate(rs.getTimestamp("time"));
                orderDetails.setShipped(rs.getInt("shipped"));
                orderList.add(orderDetails);
            }
        } catch (SQLException ex) {
            System.out.println("Error in getAllOrderDetails:" + ex.getMessage());
        }
        DBUtil.closeStatement(ps);
        DBUtil.closeResultSet(rs);
        return orderList;
    }

    @Override
    public String shipNow(String orderId, String prodId) {

        String status = "Failure";
        Connection conn = DBUtil.provideConnection();
        PreparedStatement ps = null;
        try {
            ps = conn.prepareStatement("Update orders set shipped=1 where orderid=? and prodid=?");
            ps.setString(1, orderId);
            ps.setString(2, prodId);
            int count = ps.executeUpdate();
            if (count == 1) {
                status = "order has been shipped successfully";

                TransactionDaoImpl transDao = new TransactionDaoImpl();
                String username = transDao.getUserId(orderId);
                UserDaoImpl userDao = new UserDaoImpl();
                UserPojo user = userDao.getUserDetails(username);
                ExecutorService executor = Executors.newSingleThreadExecutor();
                executor.submit(() -> {
                    try {
                        MailMessage.shpppedSuccess(user.getUseremail(),user.getUsername());
                    } catch (Exception ex) {
                        System.out.println("Error while sending email:" + ex);
                    }
                });
                executor.shutdown();
            }
        } catch (SQLException ex) {
            System.out.println("errror in shipNow:" + ex.getMessage());
        }

        DBUtil.closeStatement(ps);
        return status;
    }

    @Override
    public String paymentSuccess(String username, double paidAmount) {

        String status = "Order Placement failed!";
        CartDaoImpl CartDao = new CartDaoImpl();
        List<CartPojo> cartList = CartDao.getAllCartItems(username);
        if (cartList.isEmpty()) {
            return status;
        }
        String transactionId = IDUtil.generateTransId();
        TransactionPojo trPojo = new TransactionPojo();
        trPojo.setTransId(transactionId);
        trPojo.setUseremail(username);
        trPojo.setAmount(paidAmount);
        trPojo.setDate(new java.util.Date());
        boolean result = addTransaction(trPojo);
        if (result == false) {
            return status;
        }
        boolean ordered = true;
        ProductDaoImpl productDao = new ProductDaoImpl();
        CartDaoImpl cartDao = new CartDaoImpl();
        for (CartPojo cartPojo : cartList) {
            double amount = productDao.getProductPrice(cartPojo.getpId()) * cartPojo.getQuantity();
            OrderPojo order = new OrderPojo();
            order.setOrderid(transactionId);
            order.setProid(cartPojo.getpId());
            order.setQuantity(cartPojo.getQuantity());
            order.setAmount(amount);
            order.setShipped(0);
            ordered = addOrder(order);

            if (!ordered) {
                break;
            }
            ordered = cartDao.removeAProduct(cartPojo.getUserEmail(), cartPojo.getpId());

            if (!ordered) {
                break;
            }
            ordered = productDao.sellNProduct(cartPojo.getpId(), cartPojo.getQuantity());

            if (!ordered) {
                break;
            }
        }
        if (ordered) {
            status = "Transcation successful " + transactionId;
            UserDaoImpl userDao = new UserDaoImpl();
            UserPojo user = userDao.getUserDetails(username);
            ExecutorService executor = Executors.newSingleThreadExecutor();
            executor.submit(() -> {
                try {
                    MailMessage.transactionSuccess(user.getUseremail(), user.getUsername());
                } catch (Exception ex) {
                    System.out.println("Error while sending email:" + ex);
                }
            });
            executor.shutdown();
        }
        return status;
    }

    @Override
    public int getSoldQty(String proId
    ) {

        Connection conn = DBUtil.provideConnection();
        PreparedStatement ps = null;
        ResultSet rs = null;
        int count = 0;
        try {
            ps = conn.prepareStatement("select sum(quantity) as qty from orders where prodId=?");
            ps.setString(1, proId);
            rs = ps.executeQuery();
            if (rs.next()) {
                count = rs.getInt(1);
            }
        } catch (SQLException ex) {
            System.out.println("errror in shipNow:" + ex.getMessage());
        }

        DBUtil.closeStatement(ps);
        DBUtil.closeResultSet(rs);
        return count;
    }

    @Override
    public int orderCount() {
        Connection conn = DBUtil.provideConnection();
        PreparedStatement ps = null;
        ResultSet rs = null;
        int count = 0;
        try {
            ps = conn.prepareStatement("select count(quantity) as qty from orders where shipped=0");
            rs = ps.executeQuery();
            if (rs.next()) {
                count = rs.getInt(1);
            }
        } catch (SQLException ex) {
            System.out.println("errror in shipNow:" + ex.getMessage());
        }

        DBUtil.closeStatement(ps);
        DBUtil.closeResultSet(rs);
        return count;
    }
}
