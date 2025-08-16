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
public class DemandPojo {
    private String userEmail;
    private String pId;
    private int quantity;

    public DemandPojo(){
        
    }
    public DemandPojo(String userEmail,String pId,int quantity){
        this.userEmail=userEmail;
        this.pId=pId;
        this.quantity=quantity;
    }
    public String getUserEmail() {
        return userEmail;
    }

    public void setUserEmail(String userEmail) {
        this.userEmail = userEmail;
    }

    public String getpId() {
        return pId;
    }

    public void setpId(String pId) {
        this.pId = pId;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
    
    
}
