/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package in.gadgethub1.dao.implement;

import in.gadgethub1.utility.MailMessage;

/**
 *
 * @author DELL
 */
public class NewClass {
    public static void main(String[] args){
        try{
        MailMessage.registrationSuccess("sandeepgour597@gmail.com","sandeep");
        }catch(Exception ex){
            System.out.println("error");
        }
    }
}
