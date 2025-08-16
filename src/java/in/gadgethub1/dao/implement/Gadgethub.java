/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package in.gadgethub1.dao.implement;
import in.gadgethub1.pojo.ProductPojo;
import java.util.List;

/**
 *
 * @author DELL
 */
public class Gadgethub {
    public static void main(String []args){
        ProductDaoImpl productDao=new ProductDaoImpl();
        List<ProductPojo> pr=productDao.getAllProducts();
        for(ProductPojo p:pr){
            System.out.println(p);
        }
    }
}
