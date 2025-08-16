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
public class TransactionPojo {
    
    private String transId;
    private String useremail;
    private Date date;
    private double amount;

    public TransactionPojo() {
    }

    public TransactionPojo(String transId, String useremail, Date date, double amount) {
        this.transId = transId;
        this.useremail = useremail;
        this.date = date;
        this.amount = amount;
    }

    public String getTransId() {
        return transId;
    }

    public void setTransId(String transId) {
        this.transId = transId;
    }

    public String getUseremail() {
        return useremail;
    }

    public void setUseremail(String useremail) {
        this.useremail = useremail;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    @Override
    public String toString() {
        return "TransactionPojo{" + "transId=" + transId + ", useremail=" + useremail + ", date=" + date + ", amount=" + amount + '}';
    }
    
    
    
    
    
}
