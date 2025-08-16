/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package in.gadgethub1.pojo;
import java.util.Date;

/**
 *
 * @author DELL
 */
public class OrderDetailsPojo {
    private String orderId;
    private String proId;
    private String proName;
    private int quantity;
    private double amount;
    private Date date;
    private int shipped;
    public OrderDetailsPojo(String orderId, String proId, String proName, int quantity, double amount, Date date,int shipped) {
        this.orderId = orderId;
        this.proId = proId;
        this.proName = proName;
        this.quantity = quantity;
        this.amount = amount;
        this.date = date;
        this.shipped=shipped;
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public int getShipped() {
        return shipped;
    }

    public void setShipped(int shipped) {
        this.shipped = shipped;
    }

    public String getProId() {
        return proId;
    }

    public void setProId(String proId) {
        this.proId = proId;
    }

    public String getProName() {
        return proName;
    }

    public void setProName(String proName) {
        this.proName = proName;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public OrderDetailsPojo() {
    }
    
    
}
