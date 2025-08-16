/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package in.gadgethub1.utility;

import java.text.SimpleDateFormat;
import java.util.Date;

/**
 *
 * @author DELL
 */
public class IDUtil {
    
    private static Date today;
    private static SimpleDateFormat sdf;
    public static String generateProId(){
        
        today=new Date();
        sdf=new SimpleDateFormat("yyyyMMddhhmmss");
        String proId=sdf.format(today);
        proId="P"+proId;
        return proId;
    }
    
    public static String generateTransId(){
        today=new Date();
        sdf=new SimpleDateFormat("yyyyMMddhhmmss");
        String transId=sdf.format(today);
        transId="T"+transId;
        return transId;
    }
}
