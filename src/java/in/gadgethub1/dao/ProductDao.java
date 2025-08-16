/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package in.gadgethub1.dao;
import in.gadgethub1.pojo.ProductPojo;
import java.util.List;

/**
 *
 * @author DELL
 */
public interface ProductDao {
    
    public String addProduct(ProductPojo product);
    public String updateProduct(ProductPojo prevProduct,ProductPojo updateProduct);
    
    public String updateProductPrice(String prodid,double updatePrice);
    public List<ProductPojo> getAllProducts();
    
    public List<ProductPojo> getAllproductsByType(String type);
    public List<ProductPojo> searchAllProducts(String search);
    
    public ProductPojo getProductDetails(String prodId);
    public int getProductQuantity(String proId);
    
    public String updateProdcutWithoutimage(String prevProductId,ProductPojo UpdatedProduct);
    public double getProductPrice(String prodid);
    
    public Boolean sellNProduct(String prodId,int n);
    public List<String> getAllProductsType();
    
    public byte[] getImage(String prodId);
    public String removeProduct(String prodId);
    
}
