/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package in.gadgethub1.pojo;

/**
 *
 * @author DELL
 */
public class OrderPojo {

    @Override
    public String toString() {
        return "OrderPojo{" + "orderid=" + orderid + ", proid=" + proid + ", quantity=" + quantity + ", amount=" + amount + ", shipped=" + shipped + '}';
    }

    public OrderPojo() {
    }

    public String getOrderid() {
        return orderid;
    }

    public void setOrderid(String orderid) {
        this.orderid = orderid;
    }

    public String getProid() {
        return proid;
    }

    public void setProid(String proid) {
        this.proid = proid;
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

    public int getShipped() {
        return shipped;
    }

    public void setShipped(int shipped) {
        this.shipped = shipped;
    }

    public OrderPojo(String orderid, String proid, int quantity, double amount, int shipped) {
        this.orderid = orderid;
        this.proid = proid;
        this.quantity = quantity;
        this.amount = amount;
        this.shipped = shipped;
    }
    private String orderid;
    private String proid;
    private int quantity;
    private double amount;
    private int shipped;
    
    
}
