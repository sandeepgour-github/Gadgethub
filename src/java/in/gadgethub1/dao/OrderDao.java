/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package in.gadgethub1.dao;

import in.gadgethub1.pojo.OrderPojo;
import in.gadgethub1.pojo.TransactionPojo;
import in.gadgethub1.pojo.OrderDetailsPojo;
import java.util.List;

/**
 *
 * @author DELL
 */
public interface OrderDao {
    
    public boolean addOrder(OrderPojo order);
    
    public boolean addTransaction(TransactionPojo trans);
    
    public List<OrderPojo> getAllOrders();
    
    public List<OrderDetailsPojo> getAllOrderDetails(String userEmail);
    
    public String shipNow(String orderId,String prodId);
    
    public String paymentSuccess(String username,double paidAmount);
    
    public int getSoldQty(String proId);
    
    public int orderCount();
}
